package com.mansao.sparepartallert.di

import android.content.Context
import androidx.room.Room
import com.mansao.sparepartallert.data.SparepartAllertRepository
import com.mansao.sparepartallert.data.SparepartAllertRepositoryImpl
import com.mansao.sparepartallert.data.local.RoomDatabase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindSparepartAllertRepository(
        sparepartAllertRepositoryImpl: SparepartAllertRepositoryImpl
    ): SparepartAllertRepository

    companion object {
        @Singleton
        @Provides
        fun provideDatabase(@ApplicationContext context: Context): RoomDatabase {
            return Room.databaseBuilder(
                context,
                RoomDatabase::class.java,
                "sparepart_allert_db"
            )
                .fallbackToDestructiveMigration(false)
                .build()
        }

        @Singleton
        @Provides
        fun provideDao(database: RoomDatabase) = database.dao()
    }
}