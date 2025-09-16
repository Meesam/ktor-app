package com.meesam

import com.meesam.data.db.DatabaseFactory
import com.meesam.plugins.configureMonitoring
import com.meesam.plugins.configureRouting
import com.meesam.plugins.configureSerialization
import io.ktor.server.application.*



fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    DatabaseFactory.init(environment)
    configureSerialization()
    configureMonitoring()
    configureRouting()
}
