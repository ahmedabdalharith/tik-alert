package apps.projectegy.tikalert.logging

import platform.Foundation.NSLog
import kotlin.printStackTrace

actual object Log {
    actual fun v(tag: String, message: String) {
        NSLog("V/$tag: $message")
    }

    actual fun d(tag: String, message: String) {
        NSLog("D/$tag: $message")
    }

    actual fun i(tag: String, message: String) {
        NSLog("I/$tag: $message")
    }

    actual fun w(tag: String, message: String) {
        NSLog("W/$tag: $message")
    }

    actual fun e(tag: String, message: String) {
        NSLog("E/$tag: $message")
    }

    actual fun e(tag: String, message: String, throwable: Throwable) {
        NSLog("E/$tag: $message - ${throwable.message}")
        throwable.printStackTrace()
    }
}