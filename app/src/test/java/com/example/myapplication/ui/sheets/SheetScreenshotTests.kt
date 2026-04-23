package com.example.myapplication.ui.sheets

import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.myapplication.model.sampleProducts
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.WW
import dev.chrisbanes.haze.HazeState
import org.junit.Rule
import org.junit.Test

class SheetScreenshotTests {

    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_6.copy(softButtons = false),
    )

    // ── Light theme ──────────────────────────────────────────

    @Test
    fun productDetailSheet_light() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    ProductDetailSheet(
                        product = sampleProducts.first(),
                        hazeState = hazeState,
                        onDismiss = {},
                        onAddToCart = {},
                        onShowPickupStore = {},
                    )
                }
            }
        }
    }

    @Test
    fun filtersSheet_light() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    FiltersSheet(
                        hazeState = hazeState,
                        onDismiss = {},
                    )
                }
            }
        }
    }

    @Test
    fun pickupStoreSheet_light() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    PickupStoreSheet(
                        hazeState = hazeState,
                        onDismiss = {},
                    )
                }
            }
        }
    }

    @Test
    fun addedToCartSheet_light() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    AddedToCartSheet(
                        hazeState = hazeState,
                        onDismiss = {},
                    )
                }
            }
        }
    }

    // ── Dark theme ───────────────────────────────────────────

    @Test
    fun productDetailSheet_dark() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme(darkTheme = true) {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    ProductDetailSheet(
                        product = sampleProducts.first(),
                        hazeState = hazeState,
                        onDismiss = {},
                        onAddToCart = {},
                        onShowPickupStore = {},
                    )
                }
            }
        }
    }

    @Test
    fun filtersSheet_dark() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme(darkTheme = true) {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    FiltersSheet(
                        hazeState = hazeState,
                        onDismiss = {},
                    )
                }
            }
        }
    }

    @Test
    fun pickupStoreSheet_dark() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme(darkTheme = true) {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    PickupStoreSheet(
                        hazeState = hazeState,
                        onDismiss = {},
                    )
                }
            }
        }
    }

    @Test
    fun addedToCartSheet_dark() {
        paparazzi.snapshot {
            val hazeState = remember { HazeState() }
            MyApplicationTheme(darkTheme = true) {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    AddedToCartSheet(
                        hazeState = hazeState,
                        onDismiss = {},
                    )
                }
            }
        }
    }
}
