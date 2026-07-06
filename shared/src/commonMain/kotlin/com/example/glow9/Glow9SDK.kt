package com.example.glow9

import com.example.glow9.api.Glow9Api
import com.example.glow9.db.DatabaseDriverFactory
import com.example.glow9.repository.Glow9Repository

class Glow9SDK(databaseDriverFactory: DatabaseDriverFactory) {
    val api = Glow9Api()
    val repository = Glow9Repository(databaseDriverFactory.createDriver())
}
