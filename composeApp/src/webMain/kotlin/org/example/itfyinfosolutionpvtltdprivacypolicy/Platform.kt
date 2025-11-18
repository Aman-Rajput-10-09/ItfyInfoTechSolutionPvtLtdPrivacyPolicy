package org.example.itfyinfosolutionpvtltdprivacypolicy

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform