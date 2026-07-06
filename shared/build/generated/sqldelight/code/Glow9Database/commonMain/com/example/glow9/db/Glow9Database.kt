package com.example.glow9.db

import app.cash.sqldelight.Transacter
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.db.SqlSchema
import com.example.glow9.db.shared.newInstance
import com.example.glow9.db.shared.schema
import kotlin.Unit

public interface Glow9Database : Transacter {
  public val glow9Queries: Glow9Queries

  public companion object {
    public val Schema: SqlSchema<QueryResult.Value<Unit>>
      get() = Glow9Database::class.schema

    public operator fun invoke(driver: SqlDriver): Glow9Database =
        Glow9Database::class.newInstance(driver)
  }
}
