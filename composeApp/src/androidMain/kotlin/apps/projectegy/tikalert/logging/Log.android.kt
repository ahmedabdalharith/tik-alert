package apps.projectegy.tikalert.logging

import android.util.Log as AndroidLog

actual object Log {
    actual fun v(tag: String, message: String) {
        AndroidLog.v(tag, message)
    }

    actual fun d(tag: String, message: String) {
        AndroidLog.d(tag, message)
    }

    actual fun i(tag: String, message: String) {
        AndroidLog.i(tag, message)
    }

    actual fun w(tag: String, message: String) {
        AndroidLog.w(tag, message)
    }

    actual fun e(tag: String, message: String) {
        AndroidLog.e(tag, message)
    }

    actual fun e(tag: String, message: String, throwable: Throwable) {
        AndroidLog.e(tag, message, throwable)
    }
}
