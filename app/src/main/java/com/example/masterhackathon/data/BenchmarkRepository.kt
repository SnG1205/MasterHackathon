package com.example.masterhackathon.data

class BenchmarkRepository(
    private val dao: BenchmarkDAO
) {
    suspend fun insertAllItems(items: List<Item>){
        dao.insertAll(items)
    }

    suspend fun readAllItems(): List<Item>{
        return dao.readAll()
    }

    suspend fun getAllCount(): Int {
        return dao.countAll()
    }

    suspend fun deleteAllItems(){
        dao.deleteAll()
    }
}