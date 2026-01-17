package apps.projectegy.tikalert

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform