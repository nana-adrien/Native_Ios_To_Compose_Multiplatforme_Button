package empire.digiprem.nativeiostocompose

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform