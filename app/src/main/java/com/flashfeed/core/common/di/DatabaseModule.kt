package com.flashfeed.core.common.di

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.flashfeed.core.news.data.local.dao.ArticleDao
import com.flashfeed.core.news.data.local.entity.ArticleEntity
import com.flashfeed.features.bookmarks.data.local.dao.BookmarkDao
import com.flashfeed.features.bookmarks.data.local.entity.BookmarkEntity
import com.flashfeed.core.news.data.local.converter.Converters
import com.flashfeed.core.common.util.DatabaseDebugHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val TAG = "DatabaseModule"

    @Provides
    @Singleton
    fun provideNewsDatabase(
        @ApplicationContext context: Context
    ): NewsDatabase {
        Log.d(TAG, "🏗️ Building NewsDatabase...")
        
        return try {
            val database = Room.databaseBuilder(
                context.applicationContext,
                NewsDatabase::class.java,
                "news_database"
            )
            .addMigrations(DatabaseMigrations.MIGRATION_1_2)
            .fallbackToDestructiveMigration()
            .build()
            
            Log.i(TAG, "✅ NewsDatabase built successfully")
            
            // Debug database state after creation
            try {
                val readableDb = database.openHelper.readableDatabase
                DatabaseDebugHelper.logDatabaseInfo(readableDb, "After database creation")
                DatabaseDebugHelper.testDatabaseConnectivity(readableDb)
                readableDb.close()
            } catch (debugException: Exception) {
                Log.e(TAG, "❌ Error during database debugging: ${debugException.message}", debugException)
            }
            
            database
        } catch (e: Exception) {
            Log.e(TAG, "💥 Failed to build NewsDatabase: ${e.message}", e)
            throw e
        }
    }

    @Provides
    @Singleton
    fun provideArticleDao(database: NewsDatabase): ArticleDao {
        Log.d(TAG, "📰 Providing ArticleDao")
        return database.articleDao()
    }

    @Provides
    @Singleton
    fun provideBookmarkDao(database: NewsDatabase): BookmarkDao {
        Log.d(TAG, "🔖 Providing BookmarkDao")
        return database.bookmarkDao()
    }
}

@Database(
    entities = [ArticleEntity::class, BookmarkEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun articleDao(): ArticleDao
    abstract fun bookmarkDao(): BookmarkDao
}