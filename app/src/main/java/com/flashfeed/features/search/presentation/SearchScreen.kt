package com.flashfeed.features.search.presentation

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
fun SearchScreen() {
    Scaffold(
        topBar = {
            AppToolbar(
                title = "Search",
                showMenu = true,
                onMenuClick = {
                    // Handle search menu click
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
                text = "Search",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
