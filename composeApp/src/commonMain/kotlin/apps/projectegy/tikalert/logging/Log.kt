package apps.projectegy.tikalert.logging

expect object Log {
    /**
     * Verbose log
     */
    fun v(tag: String, message: String)

    /**
     * Debug log
     */
    fun d(tag: String, message: String)

    /**
     * Info log
     */
    fun i(tag: String, message: String)

    /**
     * Warning log
     */
    fun w(tag: String, message: String)

    /**
     * Error log
     */
    fun e(tag: String, message: String)

    /**
     * Error log with throwable
     */
    fun e(tag: String, message: String, throwable: Throwable)
}
