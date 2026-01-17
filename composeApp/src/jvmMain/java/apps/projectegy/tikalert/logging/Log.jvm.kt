package apps.projectegy.tikalert.logging

import kotlin.printStackTrace

actual object Log {
    private const val ANSI_RESET = "\u001B[0m"
    private const val ANSI_BLACK = "\u001B[30m"
    private const val ANSI_RED = "\u001B[31m"
    private const val ANSI_GREEN = "\u001B[32m"
    private const val ANSI_YELLOW = "\u001B[33m"
    private const val ANSI_BLUE = "\u001B[34m"
    private const val ANSI_PURPLE = "\u001B[35m"
    private const val ANSI_CYAN = "\u001B[36m"
    private const val ANSI_WHITE = "\u001B[37m"

    actual fun v(tag: String, message: String) {
        println("${ANSI_CYAN}V/$tag: $message$ANSI_RESET")
    }

    actual fun d(tag: String, message: String) {
        println("${ANSI_BLUE}D/$tag: $message$ANSI_RESET")
    }

    actual fun i(tag: String, message: String) {
        println("${ANSI_GREEN}I/$tag: $message$ANSI_RESET")
    }

    actual fun w(tag: String, message: String) {
        println("${ANSI_YELLOW}W/$tag: $message$ANSI_RESET")
    }

    actual fun e(tag: String, message: String) {
        println("${ANSI_RED}E/$tag: $message$ANSI_RESET")
    }

    actual fun e(tag: String, message: String, throwable: Throwable) {
        println("${ANSI_RED}E/$tag: $message$ANSI_RESET")
        throwable.printStackTrace()
    }
}