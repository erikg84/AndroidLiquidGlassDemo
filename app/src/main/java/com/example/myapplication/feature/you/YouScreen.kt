package com.example.myapplication.feature.you

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.model.Product
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif

private data class OrderSummary(val number: String, val date: String, val total: Int, val itemCount: Int, val status: String)

private val sampleOrders = listOf(
    OrderSummary("#WW-48291", "Apr 15, 2026", 618, 2, "Delivered"),
    OrderSummary("#WW-47103", "Mar 29, 2026", 249, 1, "Delivered"),
    OrderSummary("#WW-45987", "Mar 8, 2026", 1428, 3, "Delivered"),
)

@Composable
fun YouScreen(viewModel: YouViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(WW.Bg),
        contentPadding = PaddingValues(top = 120.dp, bottom = 100.dp),
    ) {
        item { ProfileHeader() }

        if (uiState.savedItems.isNotEmpty()) {
            item {
                SectionHeader("Saved Items", "${uiState.savedItems.size} items")
            }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    items(uiState.savedItems, key = { it.id }) { product ->
                        SavedProductCard(product = product, onUnsave = { viewModel.toggleSaved(product) })
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
        }

        item { SectionHeader("Recent Orders", "${sampleOrders.size} orders") }

        items(sampleOrders, key = { it.number }) { order ->
            OrderRow(order = order, modifier = Modifier.padding(horizontal = 14.dp))
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun ProfileHeader() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            modifier = Modifier.size(64.dp).clip(CircleShape).background(WW.Primary),
            contentAlignment = Alignment.Center,
        ) {
            Text("E", style = TextStyle(fontFamily = WWSerif, fontSize = 28.sp, fontWeight = FontWeight.Bold), color = Color.White)
        }
        Column(modifier = Modifier.weight(1f)) {
            Text("Erik G.", style = TextStyle(fontFamily = WWSerif, fontSize = 22.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.2).sp), color = WW.Ink)
            Text("Member since 2022", style = TextStyle(fontFamily = WWSans, fontSize = 13.sp), color = WW.Muted)
        }
        Column(
            modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(WW.Primary).padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("1,240", style = TextStyle(fontFamily = WWSerif, fontSize = 20.sp, fontWeight = FontWeight.Bold), color = Color.White)
            Text("PTS", style = TextStyle(fontFamily = WWMono, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp), color = Color.White.copy(alpha = 0.7f))
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom,
    ) {
        Text(title, style = TextStyle(fontFamily = WWSerif, fontSize = 18.sp, fontWeight = FontWeight.Bold), color = WW.Ink)
        Text(subtitle, style = TextStyle(fontFamily = WWMono, fontSize = 10.sp, fontWeight = FontWeight.Bold), color = WW.Muted)
    }
}

@Composable
private fun SavedProductCard(product: Product, onUnsave: () -> Unit) {
    Column(
        modifier = Modifier.width(120.dp).clip(RoundedCornerShape(12.dp)).background(WW.Paper).padding(8.dp),
    ) {
        Box(
            modifier = Modifier.size(104.dp).clip(RoundedCornerShape(8.dp)).background(Color(product.colorArgb)),
            contentAlignment = Alignment.Center,
        ) {
            Text(product.emoji, fontSize = 36.sp)
        }
        Spacer(Modifier.height(6.dp))
        Text(product.name, style = TextStyle(fontFamily = WWSans, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, lineHeight = 14.sp), color = WW.Ink, maxLines = 2)
        Text("$${product.price}", style = TextStyle(fontFamily = WWSerif, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold), color = WW.Primary)
    }
}

@Composable
private fun OrderRow(order: OrderSummary, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(WW.Paper)
            .border(1.dp, Color(0x0A1E140F), RoundedCornerShape(14.dp)).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(Color(0x0DB8371F)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Outlined.Inventory2, contentDescription = null, tint = WW.Primary, modifier = Modifier.size(20.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(order.number, style = TextStyle(fontFamily = WWMono, fontSize = 12.sp, fontWeight = FontWeight.Bold), color = WW.Ink)
            Text("${order.date} · ${order.itemCount} item${if (order.itemCount > 1) "s" else ""}", style = TextStyle(fontFamily = WWSans, fontSize = 12.sp), color = WW.Muted)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("$${order.total}", style = TextStyle(fontFamily = WWSerif, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold), color = WW.Ink)
            Text(
                order.status,
                style = TextStyle(fontFamily = WWMono, fontSize = 10.sp, fontWeight = FontWeight.Bold),
                color = WW.Sale,
            )
        }
        Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = WW.Muted, modifier = Modifier.size(16.dp))
    }
}
