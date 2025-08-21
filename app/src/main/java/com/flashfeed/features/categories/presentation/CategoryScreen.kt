package com.flashfeed.features.categories.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flashfeed.core.presentation.components.AppToolbar

@Composable
fun CategoryScreen() {
    Scaffold(
        topBar = {
            AppToolbar(
                title = "Categories",
                showMenu = true,
                onMenuClick = {
                    // Handle category menu click
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Category",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
