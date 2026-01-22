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
            "bank_db"
        )
            .build()
    }

    @Provides
    @Singleton
    fun provideBankRepository(db: BenchmarkDatabase): BenchmarkRepository{
        return BenchmarkRepository(db.dao)
    }

    /*object MIGRATION: Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL("DROP TABLE stocks")
            db.execSQL("CREATE TABLE stocks (id INTEGER PRIMARY KEY, clientId INTEGER NOT NULL, symbols TEXT NOT NULL, price REAL NOT NULL, amount INTEGER NOT NULL);")
        }
    }*/
}