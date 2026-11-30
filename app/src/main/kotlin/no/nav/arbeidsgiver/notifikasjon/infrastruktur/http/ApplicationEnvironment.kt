package no.nav.arbeidsgiver.notifikasjon.infrastruktur.http

import io.ktor.server.application.*
import io.ktor.server.config.*
import io.ktor.server.engine.*
import kotlin.time.Duration.Companion.minutes

/**
 * Ktor (>= 3.2) avbryter lasting av moduler etter `startupTimeout`, som er 10 sekunder som standard.
 * Modulene våre kobler til databasen (venter opptil ett minutt på cloudsql-proxy) og kjører Flyway
 * før de returnerer, og under deploy tar det ofte mer enn 10 sekunder. Da avslutter Main prosessen
 * med exit 1, og poden havner i en restart-loop.
 */
val MODULE_STARTUP_TIMEOUT = 2.minutes

fun naisApplicationEnvironment() = applicationEnvironment {
    config = MapApplicationConfig(
        "ktor.application.startupTimeoutMillis" to MODULE_STARTUP_TIMEOUT.inWholeMilliseconds.toString()
    )
}
