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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.components.LiquidGlassDragHandle
import com.example.myapplication.ui.components.LiquidGlassSurface
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif
import dev.chrisbanes.haze.HazeState
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddedToCartSheet(
    hazeState: HazeState,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)

    // Auto-dismiss after 3 seconds
    LaunchedEffect(Unit) {
        delay(3000)
        onDismiss()
    }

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

                // Header with check icon
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(bottom = 14.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(WW.Sale),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            Icons.Outlined.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Added to cart",
                            style = TextStyle(
                                fontFamily = WWSerif,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 17.sp,
                            ),
                            color = WW.Ink,
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "3 ITEMS · \$1,517 SUBTOTAL",
                            style = TextStyle(
                                fontFamily = WWMono,
                                fontSize = 10.sp,
                                letterSpacing = 0.3.sp,
                            ),
                            color = WW.Muted,
                        )
                    }
                }

                // Item row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White.copy(alpha = 0.5f))
                        .border(1.dp, Color(0x0F1E140F), RoundedCornerShape(12.dp))
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // Product image
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFD4DDE8)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("\uD83D\uDD29", fontSize = 28.sp)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "20V Cordless Drill Kit",
                            style = TextStyle(
                                fontFamily = WWSans,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 16.sp,
                            ),
                            color = WW.Ink,
                        )
                        Spacer(Modifier.height(4.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "\$129",
                                style = TextStyle(
                                    fontFamily = WWSerif,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                ),
                                color = WW.Primary,
                            )
                            Text(
                                text = "\$189",
                                style = TextStyle(
                                    fontFamily = WWSans,
                                    fontSize = 11.sp,
                                    textDecoration = TextDecoration.LineThrough,
                                ),
                                color = WW.Muted,
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        // Pickup badge
                        Row(
                            modifier = Modifier
                                .background(Color(0x1F3D6B3F), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                Icons.Outlined.Inventory2,
                                contentDescription = null,
                                tint = WW.Sale,
                                modifier = Modifier.size(11.dp),
                            )
                            Text(
                                text = "PICKUP IN 20 MIN",
                                style = TextStyle(
                                    fontFamily = WWMono,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp,
                                ),
                                color = WW.Sale,
                            )
                        }
                    }

                    // Qty stepper
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0x0D1E140F))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .align(Alignment.CenterVertically),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text("−", fontWeight = FontWeight.Bold, color = WW.Ink, fontSize = 13.sp)
                        Text("1", fontWeight = FontWeight.Bold, color = WW.Ink, fontSize = 13.sp)
                        Text("+", fontWeight = FontWeight.Bold, color = WW.Ink, fontSize = 13.sp)
                    }
                }

                Spacer(Modifier.height(14.dp))

                // CTAs
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                    ) {
                        Text(
                            "Keep shopping",
                            style = TextStyle(
                                fontFamily = WWSans,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = WW.Ink,
                        )
                    }
                    Button(
                        onClick = { },
                        modifier = Modifier.weight(1.2f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = WW.Primary),
                    ) {
                        Text(
                            "Checkout",
                            style = TextStyle(
                                fontFamily = WWSans,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                        )
                    }
                }
            }
        }
    }
}
