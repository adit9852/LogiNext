package com.example.loginext.data.model

import com.google.gson.annotations.SerializedName

data class HomeResponse(
    @SerializedName("status") val status: Int,
    @SerializedName("data") val data: HomeData
)

data class HomeData(
    @SerializedName("banners") val banners: List<Banner>,
    @SerializedName("food_categories") val foodCategories: List<FoodCategory>,
    @SerializedName("number_of_active_vouchers") val numberOfActiveVouchers: Int,
    @SerializedName("offer_collections") val offerCollections: List<OfferCollection>,
    @SerializedName("restaurant_collections") val restaurantCollections: List<RestaurantCollection>
)

data class Banner(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("subtitle") val subtitle: String,
    @SerializedName("action_label") val actionLabel: String,
    @SerializedName("image_url") val imageUrl: String,
    @SerializedName("background_color") val backgroundColor: String
)

data class FoodCategory(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("icon_url") val iconUrl: String
)

data class OfferCollection(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("image_url") val imageUrl: String
)

data class RestaurantCollection(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("restaurants") val restaurants: List<Restaurant>
)

data class Restaurant(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("image_url") val imageUrl: String,
    @SerializedName("delivery_time_mins") val deliveryTimeMins: Int,
    @SerializedName("rating") val rating: Double,
    @SerializedName("tags") val tags: List<String>,
    @SerializedName("discount_percent") val discountPercent: Int
)
