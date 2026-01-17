package apps.projectegy.tikalert

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.ui.platform.ComposeView
import androidx.core.app.NotificationCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.SavedStateRegistry
import androidx.savedstate.SavedStateRegistryController
import androidx.savedstate.SavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner

class VideoOverlayService : Service(), LifecycleOwner, SavedStateRegistryOwner {

    private lateinit var windowManager: WindowManager
    private var composeView: ComposeView? = null
    private val handler = Handler(Looper.getMainLooper())
    private var videoRunnable: Runnable? = null
    private var intervalMs: Long = 120000L
    private var isFullscreen: Boolean = true

    private val lifecycleRegistry = LifecycleRegistry(this)
    private val savedStateRegistryController = SavedStateRegistryController.create(this)

    override val lifecycle: Lifecycle
        get() = lifecycleRegistry

    override val savedStateRegistry: SavedStateRegistry
        get() = savedStateRegistryController.savedStateRegistry

    companion object {
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "tak_alert_channel"
        private const val TAG = "VideoOverlayService"
    }

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Service created")

        savedStateRegistryController.performRestore(null)
        lifecycleRegistry.currentState = Lifecycle.State.CREATED
        lifecycleRegistry.currentState = Lifecycle.State.STARTED

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        createNotificationChannel()
        startForeground(NOTIFICATION_ID, createNotification())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "Service onStartCommand")

        // Handle stop action from notification
        if (intent?.action == "STOP_SERVICE") {
            Log.d(TAG, "Stop action received from notification")
            stopSelf()
            return START_NOT_STICKY
        }

        intent?.let {
            intervalMs = it.getLongExtra("INTERVAL", 120000L)
            isFullscreen = it.getBooleanExtra("IS_FULLSCREEN", true)
            Log.d(TAG, "Settings - Interval: $intervalMs ms, Fullscreen: $isFullscreen")
        }

        scheduleVideoDisplay()

        // Update notification with current interval
        val notification = createNotification()
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.notify(NOTIFICATION_ID, notification)

        // START_STICKY ensures service restarts if killed by system
        return START_STICKY
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)
        Log.d(TAG, "Task removed - Service continues running")

        // Restart service if app is removed from recent apps
        val restartServiceIntent = Intent(applicationContext, VideoOverlayService::class.java).apply {
            putExtra("INTERVAL", intervalMs)
            putExtra("IS_FULLSCREEN", isFullscreen)
        }

        val pendingIntent = PendingIntent.getService(
            this,
            2,
            restartServiceIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_ONE_SHOT
        )

        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.set(
            AlarmManager.ELAPSED_REALTIME,
            android.os.SystemClock.elapsedRealtime() + 1000,
            pendingIntent
        )
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "TAK ALERT Active Service",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Shows when video overlay service is running"
                setShowBadge(true)
                enableLights(true)
                lightColor = android.graphics.Color.RED
                enableVibration(false)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
            Log.d(TAG, "Notification channel created")
        }
    }

    private fun createNotification(): Notification {
        // Create intent that opens MainActivity when notification is tapped
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        // Create stop service action
        val stopIntent = Intent(this, VideoOverlayService::class.java).apply {
            action = "STOP_SERVICE"
        }
        val stopPendingIntent = PendingIntent.getService(
            this,
            1,
            stopIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("🔴 TAK ALERT - Service Active")
            .setContentText("Tap to open app and stop service")
            .setSubText("Video displays every ${intervalMs / 60000} minute(s)")
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentIntent(pendingIntent)
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                "Stop",
                stopPendingIntent
            )
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setShowWhen(true)
            .setUsesChronometer(true)
            .setColorized(true)
            .setColor(0xFFFF0000.toInt()) // Red color for visibility
            .build()
    }

    private fun scheduleVideoDisplay() {
        // Cancel any existing scheduled task
        videoRunnable?.let { handler.removeCallbacks(it) }

        videoRunnable = object : Runnable {
            override fun run() {
                Log.d(TAG, "Scheduled video display triggered")
                showVideoOverlay()
                handler.postDelayed(this, intervalMs)
            }
        }
        handler.post(videoRunnable!!)
        Log.d(TAG, "Video display scheduled every $intervalMs ms")
    }

    private fun showVideoOverlay() {
        if (composeView != null) {
            Log.d(TAG, "Overlay already showing, skipping")
            return
        }

        Log.d(TAG, "Showing video overlay")

        composeView = ComposeView(this).apply {
            setViewTreeLifecycleOwner(this@VideoOverlayService)
            setViewTreeSavedStateRegistryOwner(this@VideoOverlayService)

            setContent {
                VideoOverlayContent(
                    onClose = {
                        Log.d(TAG, "Close button pressed")
                        removeOverlay()
                    },
                    onVideoEnd = {
                        Log.d(TAG, "Video ended")
                        removeOverlay()
                    },
                    videoResourceId = "sample_video",
                    isFullscreen = isFullscreen
                )
            }
        }

        val layoutFlags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else
                WindowManager.LayoutParams.TYPE_PHONE,
            layoutFlags,
            PixelFormat.TRANSLUCENT  // CRITICAL: Support transparency
        ).apply {
            gravity = Gravity.CENTER
        }

        try {
            windowManager.addView(composeView, params)
            Log.d(TAG, "Overlay view added to window manager")
        } catch (e: Exception) {
            Log.e(TAG, "Error adding overlay view", e)
        }

        // Auto close after 30 seconds
        handler.postDelayed({
            Log.d(TAG, "Auto-closing overlay after 30 seconds")
            removeOverlay()
        }, 30000)
    }

    private fun removeOverlay() {
        try {
            composeView?.let {
                windowManager.removeView(it)
                composeView = null
                Log.d(TAG, "Overlay removed")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error removing overlay", e)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Service destroyed")

        lifecycleRegistry.currentState = Lifecycle.State.DESTROYED
        videoRunnable?.let { handler.removeCallbacks(it) }
        removeOverlay()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}