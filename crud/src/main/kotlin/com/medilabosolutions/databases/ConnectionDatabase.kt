package com.medilabosolutions.databases

/** Stores connection option to connect to a generic database-like `T` */
data class ConnectionDatabase(
    val db: String,
    val dbName: String,
    val hostname: String?,
    val port: UInt?,
    val username: String?,
    val password: String?,
    val options: String? = null,
) {
    /**
     * Takes a lambda where `this` is the current instance of [ConnectionDatabase].
     *
     * This allows creating any database-like `T` from the shared connection data.
     */
    fun <T> connect(fnConnect: ConnectionDatabase.() -> T): T = fnConnect()

    override fun toString(): String {
        val auth =
            if (username != null && password != null) {
                "$username:$password@"
            } else {
                ""
            }
        val host =
            if (hostname != null && port != null) {
                "$hostname:$port"
            } else {
                ""
            }

        return """
            $db://
            $auth
            $host
            /$dbName
            $options
            """.trimIndent()
            .replace("\n", "")
    }

    companion object
}
