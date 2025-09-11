package com.flashfeed.core.common.di

import android.util.Log
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object DatabaseMigrations {
    
    private const val TAG = "DatabaseMigration"
    
    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            try {
                Log.d(TAG, "🚀 Starting migration from version 1 to 2")
                
                // Check current database version before migration
                val currentVersion = database.version
                Log.d(TAG, "📊 Current database version: $currentVersion")
                
                // Create bookmarks table - EXACTLY matching Room's expectations
                Log.d(TAG, "📝 Creating bookmarks table...")
                try {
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
                            bookmarkedAt INTEGER NOT NULL
                        )
                    """)
                    Log.i(TAG, "✅ Bookmarks table created successfully")
                } catch (e: Exception) {
                    Log.e(TAG, "❌ Failed to create bookmarks table: ${e.message}", e)
                    throw e
                }
                
                // Create indices for bookmarks table - EXACTLY matching Room's expectations
                Log.d(TAG, "🔍 Creating indices...")
                try {
                    // Create UNIQUE index for articleId (Room expects unique=true)
                    database.execSQL("""
                        CREATE UNIQUE INDEX IF NOT EXISTS index_bookmarks_articleId ON bookmarks (articleId)
                    """)
                    Log.d(TAG, "✅ articleId UNIQUE index created successfully")
                } catch (e: Exception) {
                    Log.e(TAG, "❌ Failed to create articleId index: ${e.message}", e)
                    throw e
                }
                
                try {
                    database.execSQL("""
                        CREATE INDEX IF NOT EXISTS index_bookmarks_bookmarkedAt ON bookmarks (bookmarkedAt)
                    """)
                    Log.d(TAG, "✅ bookmarkedAt index created successfully")
                } catch (e: Exception) {
                    Log.e(TAG, "❌ Failed to create bookmarkedAt index: ${e.message}", e)
                    throw e
                }
                
                // Verify migration success
                Log.d(TAG, "🔍 Verifying migration success...")
                try {
                    val cursor = database.query("SELECT name FROM sqlite_master WHERE type='table' AND name='bookmarks'")
                    val tableExists = cursor.moveToFirst()
                    cursor.close()
                    
                    if (tableExists) {
                        Log.i(TAG, "🎉 Migration 1 to 2 completed successfully - bookmarks table verified")
                        
                        // Additional verification - check table structure
                        val structureCursor = database.query("PRAGMA table_info(bookmarks)")
                        val columnCount = structureCursor.count
                        structureCursor.close()
                        Log.d(TAG, "📋 Bookmarks table has $columnCount columns")
                        
                        // Verify indices
                        val indicesCursor = database.query("PRAGMA index_list(bookmarks)")
                        val indices = mutableListOf<String>()
                        while (indicesCursor.moveToNext()) {
                            val indexName = indicesCursor.getString(1)
                            val isUnique = indicesCursor.getInt(2) == 1
                            indices.add("$indexName${if (isUnique) " (UNIQUE)" else ""}")
                        }
                        indicesCursor.close()
                        Log.d(TAG, "🔍 Created indices: $indices")
                        
                    } else {
                        Log.e(TAG, "💥 Migration 1 to 2 failed - bookmarks table not found after creation")
                        throw RuntimeException("Bookmarks table creation failed - table not found")
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "❌ Failed to verify migration: ${e.message}", e)
                    throw e
                }
                
                // Log final database state
                val finalVersion = database.version
                Log.i(TAG, "🏁 Migration completed. Database version: $finalVersion")
                
            } catch (e: Exception) {
                Log.e(TAG, "💥 Migration 1 to 2 failed with exception: ${e.message}", e)
                Log.e(TAG, "📊 Exception type: ${e.javaClass.simpleName}")
                Log.e(TAG, "📝 Stack trace:", e)
                
                // Log additional debugging info
                try {
                    val cursor = database.query("SELECT name FROM sqlite_master WHERE type='table'")
                    val tables = mutableListOf<String>()
                    while (cursor.moveToNext()) {
                        tables.add(cursor.getString(0))
                    }
                    cursor.close()
                    Log.e(TAG, "📋 Available tables after failed migration: $tables")
                } catch (debugException: Exception) {
                    Log.e(TAG, "❌ Could not retrieve table list for debugging: ${debugException.message}")
                }
                
                throw e // Re-throw to let Room handle it
            }
        }
    }
}