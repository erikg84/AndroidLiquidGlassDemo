package com.example.myapplication.ui.sheets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.components.LiquidGlassDragHandle
import com.example.myapplication.ui.components.LiquidGlassSurface
import com.example.myapplication.ui.components.WWChip
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif
import dev.chrisbanes.haze.HazeState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FiltersSheet(
    hazeState: HazeState,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var priceRange by remember { mutableStateOf(120f..890f) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(32.dp),
        containerColor = Color.Transparent,
        dragHandle = null,
        scrimColor = Color.Black.copy(alpha = 0.25f),
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
    ) {
        LiquidGlassSurface(hazeState = hazeState) {
            Column(
                modifier = Modifier
                    .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 22.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                LiquidGlassDragHandle()

                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column {
                        Text(
                            text = "REFINE · 1,284 RESULTS",
                            style = TextStyle(
                                fontFamily = WWMono,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp,
                            ),
                            color = WW.Muted,
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "Filters",
                            style = TextStyle(
                                fontFamily = WWSerif,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = (-0.3).sp,
                            ),
                            color = WW.Ink,
                        )
                    }
                    Text(
                        text = "Reset",
                        style = TextStyle(
                            fontFamily = WWSans,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = WW.Primary,
                    )
                }

                Spacer(Modifier.height(18.dp))

                // Category
                FilterGroup(label = "Category") {
                    val cats = listOf("All", "Power tools", "Hand tools", "Furniture", "Paint", "Lighting")
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        cats.forEachIndexed { i, cat ->
                            WWChip(label = cat, active = i == 3, onClick = { })
                        }
                    }
                }

                // Price range
                FilterGroup(label = "Price · \$${priceRange.start.toInt()} – \$${priceRange.endInclusive.toInt()}") {
                    RangeSlider(
                        value = priceRange,
                        onValueChange = { priceRange = it },
                        valueRange = 0f..1200f,
                        colors = SliderDefaults.colors(
                            thumbColor = WW.Paper,
                            activeTrackColor = WW.Primary,
                            inactiveTrackColor = Color(0x1A1E140F),
                        ),
                    )
                }

                // Brand
                FilterGroup(label = "Brand") {
                    val brands = listOf("RigidWorks", "Nordlund", "OakRow", "Meridian", "Forgecraft")
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        brands.forEachIndexed { i, brand ->
                            WWChip(label = brand, active = i == 1 || i == 2, onClick = { })
                        }
                    }
                }

                // Get it
                FilterGroup(label = "Get it") {
                    val opts = listOf("Any", "Ship free", "Pickup today", "In stock near me")
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        opts.forEachIndexed { i, opt ->
                            WWChip(
                                label = opt,
                                active = i == 2,
                                onClick = { },
                                icon = if (i == 2) Icons.Outlined.LocalShipping else null,
                            )
                        }
                    }
                }

                // Rating
                FilterGroup(label = "Rating") {
                    val ratings = listOf("4.5\u2605 & up", "4.0\u2605 & up", "3.5\u2605 & up")
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ratings.forEachIndexed { i, rating ->
                            WWChip(label = rating, active = i == 0, onClick = { })
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Apply button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WW.Primary),
                ) {
                    Text(
                        "Show 284 results",
                        style = TextStyle(
                            fontFamily = WWSans,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        modifier = Modifier.padding(vertical = 4.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun FilterGroup(
    label: String,
    content: @Composable () -> Unit,
) {
    Column(modifier = Modifier.padding(bottom = 18.dp)) {
        Text(
            text = label.uppercase(),
            style = TextStyle(
                fontFamily = WWMono,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
            ),
            color = WW.Muted,
        )
        Spacer(Modifier.height(10.dp))
        content()
    }
}
