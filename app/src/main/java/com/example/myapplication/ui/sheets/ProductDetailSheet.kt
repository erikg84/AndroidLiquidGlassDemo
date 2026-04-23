package com.example.myapplication.ui.sheets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Product
import com.example.myapplication.ui.components.LiquidGlassDragHandle
import com.example.myapplication.ui.components.LiquidGlassSurface
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif
import dev.chrisbanes.haze.HazeState

private data class Swatch(val color: Color, val label: String, val active: Boolean = false)

private val swatches = listOf(
    Swatch(Color(0xFF5A3D20), "Walnut", active = true),
    Swatch(Color(0xFF2A1A0E), "Ebony"),
    Swatch(Color(0xFFC9A878), "Oak"),
    Swatch(Color(0xFFE8E0D4), "Ash"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailSheet(
    product: Product,
    hazeState: HazeState,
    onDismiss: () -> Unit,
    onAddToCart: () -> Unit,
    onShowPickupStore: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)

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
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 22.dp),
            ) {
                LiquidGlassDragHandle()

                // Product header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    // Product image
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(product.placeholderColor),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(product.emoji, fontSize = 36.sp)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        // Category
                        Text(
                            text = product.category.uppercase(),
                            style = TextStyle(
                                fontFamily = WWMono,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp,
                            ),
                            color = WW.Primary,
                        )
                        Spacer(Modifier.height(4.dp))

                        // Name
                        Text(
                            text = product.name,
                            style = TextStyle(
                                fontFamily = WWSerif,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = (-0.2).sp,
                                lineHeight = 22.sp,
                            ),
                            color = WW.Ink,
                        )
                        Spacer(Modifier.height(8.dp))

                        // Price
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "$${product.price}",
                                style = TextStyle(
                                    fontFamily = WWSerif,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    lineHeight = 22.sp,
                                ),
                                color = WW.Primary,
                            )
                            if (product.originalPrice != null) {
                                Text(
                                    text = "$${product.originalPrice}",
                                    style = TextStyle(
                                        fontFamily = WWSans,
                                        fontSize = 13.sp,
                                        textDecoration = TextDecoration.LineThrough,
                                    ),
                                    color = WW.Muted,
                                )
                            }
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
                                        .background(WW.Primary, RoundedCornerShape(4.dp))
                                        .padding(horizontal = 7.dp, vertical = 2.dp),
                                )
                            }
                        }
                        Spacer(Modifier.height(8.dp))

                        // Rating
                        if (product.rating != null) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    Icons.Outlined.Star,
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
                                    text = "(${product.reviewCount} reviews)",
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

                Spacer(Modifier.height(14.dp))

                // Color swatches
                Text(
                    text = "FINISH · WALNUT",
                    style = TextStyle(
                        fontFamily = WWMono,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp,
                    ),
                    color = WW.Muted,
                )
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    swatches.forEach { swatch ->
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(swatch.color)
                                .then(
                                    if (swatch.active) {
                                        Modifier.border(2.dp, WW.Primary, CircleShape)
                                    } else {
                                        Modifier.border(2.dp, Color.Transparent, CircleShape)
                                    }
                                ),
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Delivery strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color(0x1A3D6B3F),
                            RoundedCornerShape(12.dp),
                        )
                        .border(1.dp, Color(0x333D6B3F), RoundedCornerShape(12.dp))
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        Icons.Outlined.LocalShipping,
                        contentDescription = null,
                        tint = WW.Sale,
                        modifier = Modifier.size(20.dp),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Free delivery by Apr 28",
                            style = TextStyle(
                                fontFamily = WWSans,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = WW.Ink,
                        )
                        Text(
                            text = "Or pick up today · North Irving",
                            style = TextStyle(
                                fontFamily = WWMono,
                                fontSize = 10.sp,
                            ),
                            color = WW.Muted,
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                // CTAs
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        border = ButtonDefaults.outlinedButtonBorder(enabled = true),
                    ) {
                        Text(
                            "Save",
                            style = TextStyle(
                                fontFamily = WWSans,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                            color = WW.Ink,
                        )
                    }
                    Button(
                        onClick = onAddToCart,
                        modifier = Modifier.weight(2f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = WW.Primary),
                    ) {
                        Text(
                            "Add to cart · $${product.price}",
                            style = TextStyle(
                                fontFamily = WWSans,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                        )
                    }
                }
            }
        }
    }
}
