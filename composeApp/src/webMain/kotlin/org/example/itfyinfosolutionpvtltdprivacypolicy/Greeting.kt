package org.example.itfyinfosolutionpvtltdprivacypolicy

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}