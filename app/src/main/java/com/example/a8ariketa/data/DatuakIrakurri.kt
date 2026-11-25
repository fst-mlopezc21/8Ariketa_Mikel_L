package com.example.a8ariketa.data

import android.content.Context
import android.util.Log
import kotlinx.serialization.json.Json

class DatuakIrakurri(){
    fun datuakKargatu(context: Context): List<Txakurra> {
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