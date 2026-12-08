package io.github.by_koy.floater

import Floater.shared.BuildConfig.API_KEY
import fuel.Fuel;
import fuel.get;
import kotlinx.coroutines.runBlocking
import kotlinx.io.readString

class Main {
    companion object {
        fun getFlight(): String {
            return runBlocking {
                val response = Fuel.get(
                    url = "https://aerodatabox.p.rapidapi.com/flights/number/AS2223?withAircraftImage=true&withLocation=true&withFlightPlan=true",
                    headers = mapOf("X-RapidAPI-Host" to "aerodatabox.p.rapidapi.com", "x-rapidapi-key" to API_KEY)
                );
                return@runBlocking response.source.readString()
            }
        }
    }
}