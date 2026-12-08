package io.github.by_koy.floater

import fuel.Fuel;
import fuel.get;

class Main {

    fun main() {

    }

    suspend fun greet(): String {
        return Fuel.get("https://publicobject.com/helloworld.txt").toString();
    }
}