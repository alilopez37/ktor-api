package com.alilopez.common.infrastructure

import com.alilopez.modules.products.infrastructure.persistence.ProductTable
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {
    fun init() {
        val config = HikariConfig().apply {
            driverClassName = "org.postgresql.Driver"
            jdbcUrl = "jdbc:postgresql://localhost:5432/database"
            username = "username"
            password = "password"
            maximumPoolSize = 10
        }
        val dataSource = HikariDataSource(config)
        Database.Companion.connect(dataSource)

        // Crea las tablas automáticamente si no existen
        transaction {
            SchemaUtils.create(ProductTable)
        }
    }
}