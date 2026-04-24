package com.example.myapplication.feature.cart

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.myapplication.model.CartItem
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif

@Composable
fun CartScreen(viewModel: CartViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    if (uiState.items.isEmpty() && !uiState.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize().background(WW.Bg),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Outlined.ShoppingCart, contentDescription = null, tint = WW.Muted, modifier = Modifier.size(56.dp))
                Spacer(Modifier.height(12.dp))
                Text("Your cart is empty", style = TextStyle(fontFamily = WWSerif, fontSize = 22.sp, fontWeight = FontWeight.Bold), color = WW.Ink)
                Spacer(Modifier.height(6.dp))
                Text("Add items from the shop to get started.", style = TextStyle(fontFamily = WWSans, fontSize = 14.sp), color = WW.Muted)
            }
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().background(WW.Bg)) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 120.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(uiState.items, key = { it.id }) { item ->
                CartItemRow(
                    item = item,
                    onIncrement = { viewModel.increment(item) },
                    onDecrement = { viewModel.decrement(item) },
                    onRemove = { viewModel.remove(item) },
                )
            }
        }

        // Subtotal bar
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(WW.Paper)
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .padding(bottom = 96.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Subtotal", style = TextStyle(fontFamily = WWSans, fontSize = 14.sp), color = WW.Muted)
                Text(
                    "$${uiState.subtotal}",
                    style = TextStyle(fontFamily = WWSerif, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold),
                    color = WW.Ink,
                )
            }
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WW.Primary),
            ) {
                Text(
                    "Checkout · $${uiState.subtotal}",
                    style = TextStyle(fontFamily = WWSans, fontSize = 15.sp, fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(vertical = 4.dp),
                )
            }
        }
    }
}

@Composable
private fun CartItemRow(
    item: CartItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(WW.Paper)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(64.dp).clip(RoundedCornerShape(10.dp)).background(Color(item.product.colorArgb)),
            contentAlignment = Alignment.Center,
        ) {
            Text(item.product.emoji, fontSize = 28.sp)
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(item.product.name, style = TextStyle(fontFamily = WWSans, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, lineHeight = 16.sp), color = WW.Ink, maxLines = 2)
            Spacer(Modifier.height(4.dp))
            Text("$${item.product.price}", style = TextStyle(fontFamily = WWSerif, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold), color = WW.Primary)
        }

        Row(
            modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(Color(0x0D1E140F)).padding(horizontal = 4.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onDecrement, modifier = Modifier.size(32.dp)) {
                Text("−", fontWeight = FontWeight.Bold, color = WW.Ink, fontSize = 16.sp)
            }
            Text("${item.quantity}", style = TextStyle(fontFamily = WWMono, fontSize = 14.sp, fontWeight = FontWeight.Bold), color = WW.Ink, modifier = Modifier.width(24.dp).align(Alignment.CenterVertically).padding(horizontal = 2.dp))
            IconButton(onClick = onIncrement, modifier = Modifier.size(32.dp)) {
                Text("+", fontWeight = FontWeight.Bold, color = WW.Ink, fontSize = 16.sp)
            }
        }

        IconButton(onClick = onRemove) {
            Icon(Icons.Outlined.DeleteOutline, contentDescription = "Remove", tint = WW.Muted, modifier = Modifier.size(20.dp))
        }
    }
}
