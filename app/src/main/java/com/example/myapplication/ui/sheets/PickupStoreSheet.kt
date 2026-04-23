package com.example.myapplication.ui.sheets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.PickupStore
import com.example.myapplication.model.sampleStores
import com.example.myapplication.ui.components.LiquidGlassDragHandle
import com.example.myapplication.ui.components.LiquidGlassSurface
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif
import dev.chrisbanes.haze.HazeState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PickupStoreSheet(
    hazeState: HazeState,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(28.dp),
        containerColor = Color.Transparent,
        dragHandle = null,
        scrimColor = Color.Transparent,
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
    ) {
        LiquidGlassSurface(
            hazeState = hazeState,
            shape = RoundedCornerShape(28.dp),
        ) {
            Column(
                modifier = Modifier.padding(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 18.dp),
            ) {
                LiquidGlassDragHandle()

                Text(
                    text = "PICKUP · 3 STORES NEARBY",
                    style = TextStyle(
                        fontFamily = WWMono,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                    ),
                    color = WW.Muted,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Ready in as fast as 20 min",
                    style = TextStyle(
                        fontFamily = WWSerif,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.2).sp,
                    ),
                    color = WW.Ink,
                )
                Spacer(Modifier.height(14.dp))

                sampleStores.forEach { store ->
                    StoreRow(store)
                    Spacer(Modifier.height(6.dp))
                }
            }
        }
    }
}

@Composable
private fun StoreRow(store: PickupStore) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (store.isActive) Color(0x14B8371F) else Color(0x081E140F),
            )
            .then(
                if (store.isActive) {
                    Modifier.border(1.5.dp, WW.Primary, RoundedCornerShape(14.dp))
                } else {
                    Modifier.border(1.dp, Color(0x0F1E140F), RoundedCornerShape(14.dp))
                }
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Store icon
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(if (store.isActive) WW.Primary else Color(0x141E140F)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                Icons.Outlined.Storefront,
                contentDescription = null,
                tint = if (store.isActive) Color.White else WW.InkSoft,
                modifier = Modifier.size(18.dp),
            )
        }

        // Store info
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = store.name,
                style = TextStyle(
                    fontFamily = WWSans,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 14.sp,
                ),
                color = WW.Ink,
            )
            Spacer(Modifier.height(3.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = store.distance,
                    style = TextStyle(
                        fontFamily = WWMono,
                        fontSize = 10.sp,
                        letterSpacing = 0.3.sp,
                    ),
                    color = WW.Muted,
                )
                Text("·", color = WW.Muted, fontSize = 10.sp)
                Text(
                    text = store.stock,
                    style = TextStyle(
                        fontFamily = WWMono,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.3.sp,
                    ),
                    color = if (store.isLowStock) WW.Primary else WW.Sale,
                )
            }
        }

        // Ready time
        Text(
            text = store.readyTime,
            style = TextStyle(
                fontFamily = WWSans,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
            ),
            color = if (store.isActive) WW.Primary else WW.InkSoft,
        )
    }
}
