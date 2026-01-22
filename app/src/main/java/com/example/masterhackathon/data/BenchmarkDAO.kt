package com.example.masterhackathon.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface BenchmarkDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<Item>)

    @Query("SELECT * FROM items ORDER BY id")
    suspend fun readAll(): List<Item>

    @Query("SELECT COUNT(*) FROM items")
    suspend fun countAll(): Int

    @Query("DELETE FROM items")
    suspend fun deleteAll()
}