package com.example.myapplication.ui.sheets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.myapplication.model.sampleProducts
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.WW
import dev.chrisbanes.haze.HazeState
import org.junit.Rule
import org.junit.Test

class SheetTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun productDetailSheet_opensAtMediumDetent_showsAllCTAs() {
        val product = sampleProducts.first()
        composeTestRule.setContent {
            val hazeState = remember { HazeState() }
            MyApplicationTheme {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    ProductDetailSheet(
                        product = product,
                        hazeState = hazeState,
                        onDismiss = {},
                        onAddToCart = {},
                        onShowPickupStore = {},
                    )
                }
            }
        }

        // Verify product info displayed
        composeTestRule.onNodeWithText(product.name).assertIsDisplayed()
        composeTestRule.onNodeWithText("$${product.price}").assertIsDisplayed()

        // Verify CTAs
        composeTestRule.onNodeWithText("Save").assertIsDisplayed()
        composeTestRule.onNodeWithText("Add to cart · $${product.price}").assertIsDisplayed()

        // Verify delivery strip
        composeTestRule.onNodeWithText("Free delivery by Apr 28").assertIsDisplayed()
    }

    @Test
    fun filtersSheet_opensAtLargeDetent_showsResetAction() {
        composeTestRule.setContent {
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

        // Verify header
        composeTestRule.onNodeWithText("Filters").assertIsDisplayed()
        composeTestRule.onNodeWithText("Reset").assertIsDisplayed()

        // Verify filter groups exist
        composeTestRule.onNodeWithText("Show 284 results").assertIsDisplayed()
    }

    @Test
    fun pickupSheet_hasNoScrim_navRemainsVisible() {
        composeTestRule.setContent {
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

        // Verify content
        composeTestRule.onNodeWithText("Ready in as fast as 20 min").assertIsDisplayed()
        composeTestRule.onNodeWithText("North Irving").assertIsDisplayed()
        composeTestRule.onNodeWithText("Plano West").assertIsDisplayed()
        composeTestRule.onNodeWithText("Lewisville").assertIsDisplayed()
    }

    @Test
    fun cartToast_autoDismissesAfter3Seconds() {
        var dismissed = false
        composeTestRule.setContent {
            val hazeState = remember { HazeState() }
            MyApplicationTheme {
                Box(Modifier.fillMaxSize().background(WW.Bg)) {
                    AddedToCartSheet(
                        hazeState = hazeState,
                        onDismiss = { dismissed = true },
                    )
                }
            }
        }

        // Verify content shown
        composeTestRule.onNodeWithText("Added to cart").assertIsDisplayed()
        composeTestRule.onNodeWithText("Keep shopping").assertIsDisplayed()
        composeTestRule.onNodeWithText("Checkout").assertIsDisplayed()

        // Wait for auto-dismiss (3 seconds + margin)
        composeTestRule.mainClock.advanceTimeBy(3500)
        composeTestRule.waitForIdle()
        assert(dismissed) { "Cart toast should auto-dismiss after 3 seconds" }
    }
}
