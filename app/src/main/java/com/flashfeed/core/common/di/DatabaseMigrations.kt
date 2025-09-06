package com.flashfeed.core.common.di

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object DatabaseMigrations {
    
    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            // Create bookmarks table
            database.execSQL("""
                CREATE TABLE IF NOT EXISTS bookmarks (
                    articleId TEXT PRIMARY KEY NOT NULL,
                    title TEXT NOT NULL,
                    description TEXT,
                    content TEXT,
                    author TEXT,
                    sourceName TEXT NOT NULL,
                    url TEXT NOT NULL,
                    imageUrl TEXT,
                    publishedAt TEXT NOT NULL,
                    formattedDate TEXT NOT NULL,
                    bookmarkedAt INTEGER NOT NULL DEFAULT 0
                )
            """)
            
            // Create indices for bookmarks table
            database.execSQL("""
                CREATE INDEX IF NOT EXISTS index_bookmarks_articleId ON bookmarks (articleId)
            """)
            
            database.execSQL("""
                CREATE INDEX IF NOT EXISTS index_bookmarks_bookmarkedAt ON bookmarks (bookmarkedAt)
            """)
        }
    }
}
