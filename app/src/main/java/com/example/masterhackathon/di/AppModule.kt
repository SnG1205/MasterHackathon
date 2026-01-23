package com.example.masterhackathon.di

import android.app.Application
import androidx.room.Room
import com.example.masterhackathon.data.BenchmarkDatabase
import com.example.masterhackathon.data.BenchmarkRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideBankDatabase(app: Application): BenchmarkDatabase{
        return Room.databaseBuilder(
            app,
            BenchmarkDatabase::class.java,
            "benchmark_db"
        )
            .build()
    }

    @Provides
    @Singleton
    fun provideBankRepository(db: BenchmarkDatabase): BenchmarkRepository{
        return BenchmarkRepository(db.dao)
    }
}