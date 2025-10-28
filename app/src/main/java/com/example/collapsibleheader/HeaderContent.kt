package com.example.collapsibleheader

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HeaderContent() {
    Text(
        "Title",
        fontSize = 25.sp,
        color = Color.Black,
        modifier = Modifier.padding(horizontal = 16.dp)
    )

    Text(
        "Metadata",
        fontSize = 15.sp,
        color = Color.DarkGray,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}