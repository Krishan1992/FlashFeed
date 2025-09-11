package com.flashfeed

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.flashfeed.core.common.presentation.theme.FlashFeedTheme
import com.flashfeed.core.common.presentation.MainScreen
import com.flashfeed.core.common.util.DatabaseTestUtils
import com.flashfeed.core.common.di.NewsDatabase
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    @Inject
    lateinit var database: NewsDatabase
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Debug database migration
        Log.d("MainActivity", "🚀 Starting MainActivity with database debugging...")
        
        setContent {
            FlashFeedTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen()
                    
                    // Test database migration in a LaunchedEffect
                    LaunchedEffect(Unit) {
                        try {
                            Log.d("MainActivity", "🧪 Testing database migration...")
                            DatabaseTestUtils.testDatabaseMigration(database)
                        } catch (e: Exception) {
                            Log.e("MainActivity", "💥 Database test failed: ${e.message}", e)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    FlashFeedTheme {
        MainScreen()
    }
}