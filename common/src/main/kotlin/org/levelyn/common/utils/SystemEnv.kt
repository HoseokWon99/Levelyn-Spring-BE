package org.levelyn.common.utils

object SystemEnv {
    val serverId: Int = System.getenv("SERVER_ID").toInt()
}
