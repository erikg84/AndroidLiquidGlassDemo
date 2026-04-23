package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWSans
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import dev.chrisbanes.haze.HazeState

@Composable
fun FloatingSearchBar(
    hazeState: HazeState,
    modifier: Modifier = Modifier,
    blurRadius: Dp = 24.dp,
) {
    LiquidGlassSurface(
        hazeState = hazeState,
        shape = RoundedCornerShape(20.dp),
        blurRadius = blurRadius,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = "Search",
                tint = WW.Muted,
                modifier = Modifier.padding(end = 10.dp),
            )
            Text(
                text = "Search tools, furniture, paint…",
                style = TextStyle(
                    fontFamily = WWSans,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                ),
                color = WW.Muted,
            )
        }
    }
}
