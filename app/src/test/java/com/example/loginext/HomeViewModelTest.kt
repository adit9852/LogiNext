package com.example.loginext

import com.example.loginext.data.model.*
import com.example.loginext.data.repository.HomeRepository
import com.example.loginext.ui.home.HomeUiState
import com.example.loginext.ui.home.HomeViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // ---- Model Tests -------------------------------------------------------

    @Test
    fun `HomeData contains banners, categories, and restaurant collections`() {
        val banner = Banner("b1", "Test", "Sub", "Click", "http://img.com", "#FF0000")
        val category = FoodCategory("c1", "Pizza", "http://icon.com")
        val restaurant = Restaurant("r1", "Test Resto", "http://img.com", 20, 4.5, listOf("Freeship"), 0)
        val collection = RestaurantCollection("rc1", "Recommended", listOf(restaurant))
        val offer = OfferCollection("o1", "FREESHIP", "http://img.com")

        val homeData = HomeData(
            banners = listOf(banner),
            foodCategories = listOf(category),
            numberOfActiveVouchers = 3,
            offerCollections = listOf(offer),
            restaurantCollections = listOf(collection)
        )

        assertEquals(1, homeData.banners.size)
        assertEquals("Test", homeData.banners[0].title)
        assertEquals(1, homeData.foodCategories.size)
        assertEquals("Pizza", homeData.foodCategories[0].name)
        assertEquals(3, homeData.numberOfActiveVouchers)
        assertEquals("FREESHIP", homeData.offerCollections[0].title)
        assertEquals("Recommended", homeData.restaurantCollections[0].title)
        assertEquals(4.5, homeData.restaurantCollections[0].restaurants[0].rating, 0.001)
    }

    @Test
    fun `Restaurant discount percent is stored correctly`() {
        val restaurant = Restaurant("r1", "Sale Resto", "http://img.com", 15, 4.2, emptyList(), 25)
        assertEquals(25, restaurant.discountPercent)
    }

    @Test
    fun `Banner serialization fields are correct`() {
        val banner = Banner("b1", "Join Party", "Starting from $1", "SEE MORE", "http://img.com", "#F4A31B")
        assertEquals("b1", banner.id)
        assertEquals("Join Party", banner.title)
        assertEquals("Starting from $1", banner.subtitle)
        assertEquals("SEE MORE", banner.actionLabel)
    }

    @Test
    fun `FoodCategory fields are stored correctly`() {
        val category = FoodCategory("c2", "Healthy", "http://healthy.png")
        assertEquals("c2", category.id)
        assertEquals("Healthy", category.name)
        assertEquals("http://healthy.png", category.iconUrl)
    }

    @Test
    fun `Restaurant with no tags has empty tag list`() {
        val restaurant = Restaurant("r2", "Plain Resto", "http://img.com", 30, 3.9, emptyList(), 0)
        assertTrue(restaurant.tags.isEmpty())
    }

    @Test
    fun `RestaurantCollection groups restaurants correctly`() {
        val restaurants = listOf(
            Restaurant("r1", "A", "http://img.com", 10, 4.0, emptyList(), 0),
            Restaurant("r2", "B", "http://img.com", 20, 4.5, listOf("Freeship"), 10)
        )
        val collection = RestaurantCollection("rc1", "Top Picks", restaurants)
        assertEquals(2, collection.restaurants.size)
        assertEquals("Top Picks", collection.title)
    }
}
