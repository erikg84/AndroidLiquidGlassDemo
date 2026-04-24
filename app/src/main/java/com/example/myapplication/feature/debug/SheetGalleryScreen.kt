package com.example.myapplication.feature.debug

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Product
import com.example.myapplication.ui.sheets.AddedToCartSheet
import com.example.myapplication.ui.sheets.FiltersSheet
import com.example.myapplication.ui.sheets.PickupStoreSheet
import com.example.myapplication.ui.sheets.ProductDetailSheet
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.WW
import com.example.myapplication.ui.theme.WWMono
import com.example.myapplication.ui.theme.WWSans
import com.example.myapplication.ui.theme.WWSerif
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import kotlinx.coroutines.launch

private enum class SheetType { PRODUCT_DETAIL, FILTERS, PICKUP_STORE, ADDED_TO_CART }

private val debugProduct = Product(
    id = 1,
    name = "Walnut Lounge Chair",
    category = "Furniture",
    department = "Furniture",
    price = 489,
    originalPrice = 649,
    discountPercent = 25,
    rating = 4.5f,
    reviewCount = 312,
    emoji = "🪑",
    colorArgb = 0xFFE8DDD0L,
    description = "Hand-crafted from sustainably sourced walnut with premium cushioning.",
    isSaved = false,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SheetGalleryScreen(hazeState: HazeState) {
    var isDarkMode by remember { mutableStateOf(false) }
    var activeSheet by remember { mutableStateOf<SheetType?>(null) }

    MyApplicationTheme(darkTheme = isDarkMode) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .hazeSource(hazeState)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 60.dp),
        ) {
            // Header
            Text(
                text = "SHEET GALLERY · DEBUG",
                style = TextStyle(
                    fontFamily = WWMono,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                ),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Bottom Sheets",
                style = TextStyle(
                    fontFamily = WWSerif,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.3).sp,
                ),
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(Modifier.height(16.dp))

            // Dark mode toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = if (isDarkMode) "Dark mode" else "Light mode",
                    style = TextStyle(
                        fontFamily = WWSans,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = { isDarkMode = it },
                )
            }

            Spacer(Modifier.height(24.dp))

            // Sheet buttons
            SheetCard(
                title = "01 · Product Detail",
                subtitle = "Medium detent (~55%), 25% black scrim + blur",
                onClick = { activeSheet = SheetType.PRODUCT_DETAIL },
            )
            SheetCard(
                title = "02 · Filters",
                subtitle = "Large detent (~90%), 25% black scrim + blur",
                onClick = { activeSheet = SheetType.FILTERS },
            )
            SheetCard(
                title = "03 · Pickup Store",
                subtitle = "Small detent (~35%), no scrim, nav visible",
                onClick = { activeSheet = SheetType.PICKUP_STORE },
            )
            SheetCard(
                title = "04 · Added to Cart",
                subtitle = "Toast (~30%), no scrim, auto-dismiss 3s",
                onClick = { activeSheet = SheetType.ADDED_TO_CART },
            )

            Spacer(Modifier.height(80.dp)) // clear nav bar
        }

        // Active sheets
        when (activeSheet) {
            SheetType.PRODUCT_DETAIL -> ProductDetailSheet(
                product = debugProduct,
                hazeState = hazeState,
                onDismiss = { activeSheet = null },
                onAddToCart = { activeSheet = SheetType.ADDED_TO_CART },
                onShowPickupStore = { activeSheet = SheetType.PICKUP_STORE },
            )
            SheetType.FILTERS -> FiltersSheet(
                hazeState = hazeState,
                onDismiss = { activeSheet = null },
            )
            SheetType.PICKUP_STORE -> PickupStoreSheet(
                stores = emptyList(),
                hazeState = hazeState,
                onDismiss = { activeSheet = null },
            )
            SheetType.ADDED_TO_CART -> AddedToCartSheet(
                hazeState = hazeState,
                onDismiss = { activeSheet = null },
            )
            null -> {}
        }
    }
}

@Composable
private fun SheetCard(
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
        ) {
            Text(
                text = title,
                style = TextStyle(
                    fontFamily = WWSerif,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = TextStyle(
                    fontFamily = WWMono,
                    fontSize = 10.sp,
                    letterSpacing = 0.3.sp,
                ),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
            )
        }
    }
}
