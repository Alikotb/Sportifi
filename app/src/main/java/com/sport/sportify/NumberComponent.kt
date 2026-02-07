package com.sport.sportify

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NumberComponent(modifier: Modifier = Modifier, isNumber: Boolean, number: String) {
    Box(
        modifier = modifier
            .height(if(isNumber) 20.dp else 14.dp)
            .width(if(isNumber)20.dp else 26.dp)
            .clip(
                if(isNumber) CircleShape else RoundedCornerShape(10.dp)
            )
            .background(if(isNumber) Color.Black else Color(0xffe3b31f)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            number,
            style = TextStyle(
                color = Color.White,
                fontSize = if(isNumber) 12.sp else 10.sp,
                fontWeight = FontWeight.Bold
            )
        )
    }
}