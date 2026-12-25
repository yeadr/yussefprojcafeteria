package com.example.yussefprojectecafeteria

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "comandas")
data class Comanda(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val user: String,
    val total: Double
)