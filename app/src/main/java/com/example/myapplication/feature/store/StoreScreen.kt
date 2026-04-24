package com.example.myapplication.feature.store

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Storefront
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
import com.example.myapplication.model.PickupStore
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif

@Composable
fun StoreScreen(viewModel: StoreViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(WW.Bg),
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 120.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Text(
                text = "${uiState.stores.size} stores near you",
                style = TextStyle(fontFamily = WWSerif, fontSize = 22.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.2).sp),
                color = WW.Ink,
                modifier = Modifier.padding(bottom = 4.dp),
            )
        }
        items(uiState.stores, key = { it.id }) { store ->
            StoreCard(store = store, onSelect = { viewModel.setActive(store) })
        }
    }
}

@Composable
private fun StoreCard(store: PickupStore, onSelect: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(WW.Paper)
            .then(
                if (store.isActive) Modifier.border(1.5.dp, WW.Primary, RoundedCornerShape(16.dp))
                else Modifier.border(1.dp, Color(0x0F1E140F), RoundedCornerShape(16.dp))
            )
            .clickable(onClick = onSelect)
            .padding(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(
                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp))
                    .background(if (store.isActive) WW.Primary else Color(0x141E140F)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Outlined.Storefront,
                    contentDescription = null,
                    tint = if (store.isActive) Color.White else WW.InkSoft,
                    modifier = Modifier.size(20.dp),
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(store.name, style = TextStyle(fontFamily = WWSans, fontSize = 16.sp, fontWeight = FontWeight.Bold), color = WW.Ink)
                Text(store.address, style = TextStyle(fontFamily = WWSans, fontSize = 12.sp), color = WW.Muted)
                Text(store.city, style = TextStyle(fontFamily = WWSans, fontSize = 12.sp), color = WW.Muted)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(store.distance, style = TextStyle(fontFamily = WWMono, fontSize = 11.sp, fontWeight = FontWeight.Bold), color = WW.Ink)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (store.stockCount > 0) "${store.stock} · ${store.stockCount}" else "Out of stock",
                    style = TextStyle(fontFamily = WWMono, fontSize = 10.sp, fontWeight = FontWeight.Bold),
                    color = if (store.isLowStock) WW.Primary else WW.Sale,
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.Schedule, contentDescription = null, tint = WW.Muted, modifier = Modifier.size(12.dp))
            Text(store.hours, style = TextStyle(fontFamily = WWSans, fontSize = 11.sp), color = WW.Muted)
        }
        Spacer(Modifier.height(4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.Phone, contentDescription = null, tint = WW.Muted, modifier = Modifier.size(12.dp))
            Text(store.phone, style = TextStyle(fontFamily = WWSans, fontSize = 11.sp), color = WW.Muted)
        }

        if (store.isActive) {
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth().background(Color(0x0FB8371F), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = WW.Primary, modifier = Modifier.size(14.dp))
                Text("My store · ${store.readyTime}", style = TextStyle(fontFamily = WWMono, fontSize = 10.sp, fontWeight = FontWeight.Bold), color = WW.Primary)
            }
        }
    }
}
