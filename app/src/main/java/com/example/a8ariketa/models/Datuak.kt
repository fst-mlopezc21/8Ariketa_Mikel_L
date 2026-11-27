package com.example.a8ariketa.models

import android.content.Context
import android.util.Log
import kotlinx.serialization.json.Json

class Datuak {
    fun datuakLortu (context: Context): List<Txakurra>{
        return try {
            val jsonString = context.assets.open("txakurrak.json")
                .bufferedReader()
                .use { it.readText() }

            Log.d ("EL string: ",jsonString)

            Json { ignoreUnknownKeys = true }
                .decodeFromString<List<Txakurra>>(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }

    }
}