package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Product
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif

@Composable
fun ProductCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(WW.Paper)
            .clickable(onClick = onClick)
            .padding(8.dp),
    ) {
        // Image placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(product.colorArgb)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = product.emoji,
                fontSize = 40.sp,
            )
            if (product.discountPercent != null) {
                Text(
                    text = "–${product.discountPercent}%",
                    style = TextStyle(
                        fontFamily = WWMono,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp,
                    ),
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .background(WW.Primary, RoundedCornerShape(4.dp))
                        .padding(horizontal = 7.dp, vertical = 2.dp),
                )
            }
        }

        // Category
        Text(
            text = product.category.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = WW.Primary,
            modifier = Modifier.padding(top = 8.dp),
        )

        // Name
        Text(
            text = product.name,
            style = TextStyle(
                fontFamily = WWSerif,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.2).sp,
            ),
            color = WW.Ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 2.dp),
        )

        // Price row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(top = 4.dp),
        ) {
            Text(
                text = "$${product.price}",
                style = TextStyle(
                    fontFamily = WWSerif,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                ),
                color = WW.Primary,
            )
            if (product.originalPrice != null) {
                Text(
                    text = "$${product.originalPrice}",
                    style = TextStyle(
                        fontFamily = WWSans,
                        fontSize = 12.sp,
                        textDecoration = TextDecoration.LineThrough,
                    ),
                    color = WW.Muted,
                )
            }
        }

        // Rating
        if (product.rating != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                modifier = Modifier.padding(top = 4.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Star,
                    contentDescription = null,
                    tint = WW.Gold,
                    modifier = Modifier.size(12.dp),
                )
                Text(
                    text = "${product.rating}",
                    style = TextStyle(
                        fontFamily = WWMono,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    color = WW.Ink,
                )
                Text(
                    text = "(${product.reviewCount})",
                    style = TextStyle(
                        fontFamily = WWMono,
                        fontSize = 11.sp,
                    ),
                    color = WW.Muted,
                )
            }
        }
    }
}
