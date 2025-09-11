package com.flashfeed.core.common.util

import android.util.Log
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.flashfeed.core.common.di.NewsDatabase

object DatabaseTestUtils {
    
    private const val TAG = "DatabaseTest"
    
    /**
     * Test database migration and log detailed information
     * Call this method from your MainActivity or Application class for debugging
     */
    fun testDatabaseMigration(database: NewsDatabase) {
        Log.d(TAG, "🧪 Starting database migration test...")
        
        try {
            val readableDb = database.openHelper.readableDatabase
            
            // Log comprehensive database info
            DatabaseDebugHelper.logDatabaseInfo(readableDb, "Migration Test")
            
            // Test connectivity
            val isConnected = DatabaseDebugHelper.testDatabaseConnectivity(readableDb)
            Log.d(TAG, "🔗 Database connectivity: ${if (isConnected) "✅ PASSED" else "❌ FAILED"}")
            
            // Check migration status
            val needsMigration = DatabaseDebugHelper.checkMigrationStatus(readableDb, 2)
            Log.d(TAG, "🔄 Migration needed: $needsMigration")
            
            // Test bookmark table operations
            testBookmarkTable(readableDb)
            
            readableDb.close()
            Log.i(TAG, "✅ Database migration test completed")
            
        } catch (e: Exception) {
            Log.e(TAG, "💥 Database migration test failed: ${e.message}", e)
        }
    }
    
    /**
     * Test bookmark table specific operations
     */
    private fun testBookmarkTable(database: SupportSQLiteDatabase) {
        try {
            Log.d(TAG, "🔖 Testing bookmark table operations...")
            
            // Check if table exists
            val cursor = database.query("SELECT name FROM sqlite_master WHERE type='table' AND name='bookmarks'")
            val tableExists = cursor.moveToFirst()
            cursor.close()
            
            Log.d(TAG, "📋 Bookmarks table exists: $tableExists")
            
            if (tableExists) {
                // Test table structure
                val structureCursor = database.query("PRAGMA table_info(bookmarks)")
                val columns = mutableListOf<String>()
                while (structureCursor.moveToNext()) {
                    val columnName = structureCursor.getString(1)
                    val columnType = structureCursor.getString(2)
                    val isNotNull = structureCursor.getInt(3) == 1
                    val defaultValue = structureCursor.getString(4)
                    val isPrimaryKey = structureCursor.getInt(5) == 1
                    
                    columns.add("$columnName($columnType${if (isNotNull) " NOT NULL" else ""}${if (isPrimaryKey) " PRIMARY KEY" else ""}${if (defaultValue != null) " DEFAULT $defaultValue" else ""})")
                }
                structureCursor.close()
                Log.d(TAG, "📝 Bookmarks table structure: $columns")
                
                // Test indices
                val indicesCursor = database.query("PRAGMA index_list(bookmarks)")
                val indices = mutableListOf<String>()
                while (indicesCursor.moveToNext()) {
                    val indexName = indicesCursor.getString(1)
                    val isUnique = indicesCursor.getInt(2) == 1
                    indices.add("$indexName${if (isUnique) " (UNIQUE)" else ""}")
                }
                indicesCursor.close()
                Log.d(TAG, "🔍 Bookmarks table indices: $indices")
                
                // Test basic operations
                val countCursor = database.query("SELECT COUNT(*) FROM bookmarks")
                val count = if (countCursor.moveToFirst()) countCursor.getInt(0) else 0
                countCursor.close()
                Log.d(TAG, "📊 Bookmarks count: $count")
                
                Log.i(TAG, "✅ Bookmark table operations test passed")
            } else {
                Log.e(TAG, "❌ Bookmarks table does not exist - migration may have failed")
            }
            
        } catch (e: Exception) {
            Log.e(TAG, "❌ Bookmark table test failed: ${e.message}", e)
        }
    }
}