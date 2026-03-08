package com.adbcommand.todoapp.di

import android.app.Application
import androidx.room.Room
import com.adbcommand.todoapp.data.local.UserDatabase
import com.adbcommand.todoapp.repository.UserRepository
import com.adbcommand.todoapp.repository.UserRepositoryImpl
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
    fun provideUserDatabase(app: Application): UserDatabase{
        return Room.databaseBuilder(
            app,
            UserDatabase::class.java,
            "user_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideUserRepository(db: UserDatabase): UserRepository{
        return UserRepositoryImpl(db.userDao())
    }
}