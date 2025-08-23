package com.flashfeed.features.bookmarks.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.flashfeed.core.common.presentation.components.AppToolbar
import com.flashfeed.core.common.presentation.theme.HeadlineSmallText

@Composable
fun BookmarkScreen() {
    Scaffold(
        topBar = {
            AppToolbar(
                title = "Bookmarks",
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
            HeadlineSmallText(
                text = "Bookmark"
            )
        }
    }
}
