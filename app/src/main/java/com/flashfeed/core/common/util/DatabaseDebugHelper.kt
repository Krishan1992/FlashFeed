package com.flashfeed.core.common.util

import android.util.Log
import androidx.sqlite.db.SupportSQLiteDatabase

object DatabaseDebugHelper {
    
    private const val TAG = "DatabaseDebug"
    
    /**
     * Log comprehensive database information for debugging
     */
    fun logDatabaseInfo(database: SupportSQLiteDatabase, context: String = "") {
        try {
            Log.d(TAG, "🔍 Database Debug Info - $context")
            
            // Database version
            val version = database.version
            Log.d(TAG, "📊 Database version: $version")
            
            // User version (Room uses this)
            val userVersion = database.query("PRAGMA user_version")
            if (userVersion.moveToFirst()) {
                val userVer = userVersion.getInt(0)
                Log.d(TAG, "👤 User version: $userVer")
            }
            userVersion.close()
            
            // List all tables
            val tablesCursor = database.query("SELECT name FROM sqlite_master WHERE type='table'")
            val tables = mutableListOf<String>()
            while (tablesCursor.moveToNext()) {
                tables.add(tablesCursor.getString(0))
            }
            tablesCursor.close()
            Log.d(TAG, "📋 Available tables: $tables")
            
            // Check if bookmarks table exists
            val bookmarksExists = tables.contains("bookmarks")
            Log.d(TAG, "🔖 Bookmarks table exists: $bookmarksExists")
            
            // If bookmarks table exists, check its structure
            if (bookmarksExists) {
                val structureCursor = database.query("PRAGMA table_info(bookmarks)")
                val columns = mutableListOf<String>()
                while (structureCursor.moveToNext()) {
                    val columnName = structureCursor.getString(1)
                    val columnType = structureCursor.getString(2)
                    columns.add("$columnName($columnType)")
                }
                structureCursor.close()
                Log.d(TAG, "📝 Bookmarks table structure: $columns")
                
                // Check indices
                val indicesCursor = database.query("PRAGMA index_list(bookmarks)")
                val indices = mutableListOf<String>()
                while (indicesCursor.moveToNext()) {
                    indices.add(indicesCursor.getString(1))
                }
                indicesCursor.close()
                Log.d(TAG, "🔍 Bookmarks table indices: $indices")
            }
            
            // Check articles table (should exist)
            val articlesExists = tables.contains("articles")
            Log.d(TAG, "📰 Articles table exists: $articlesExists")
            
            if (articlesExists) {
                val countCursor = database.query("SELECT COUNT(*) FROM articles")
                if (countCursor.moveToFirst()) {
                    val articleCount = countCursor.getInt(0)
                    Log.d(TAG, "📊 Articles count: $articleCount")
                }
                countCursor.close()
            }
            
        } catch (e: Exception) {
            Log.e(TAG, "❌ Error during database debugging: ${e.message}", e)
        }
    }
    
    /**
     * Test database connectivity and basic operations
     */
    fun testDatabaseConnectivity(database: SupportSQLiteDatabase): Boolean {
        return try {
            Log.d(TAG, "🧪 Testing database connectivity...")
            
            // Test basic query
            val cursor = database.query("SELECT 1")
            val result = cursor.moveToFirst()
            cursor.close()
            
            if (result) {
                Log.d(TAG, "✅ Database connectivity test passed")
                true
            } else {
                Log.e(TAG, "❌ Database connectivity test failed")
                false
            }
        } catch (e: Exception) {
            Log.e(TAG, "❌ Database connectivity test failed with exception: ${e.message}", e)
            false
        }
    }
    
    /**
     * Check if migration is needed
     */
    fun checkMigrationStatus(database: SupportSQLiteDatabase, expectedVersion: Int): Boolean {
        return try {
            val currentVersion = database.version
            val needsMigration = currentVersion < expectedVersion
            
            Log.d(TAG, "🔄 Migration check:")
            Log.d(TAG, "   Current version: $currentVersion")
            Log.d(TAG, "   Expected version: $expectedVersion")
            Log.d(TAG, "   Migration needed: $needsMigration")
            
            needsMigration
        } catch (e: Exception) {
            Log.e(TAG, "❌ Error checking migration status: ${e.message}", e)
            false
        }
    }
}
