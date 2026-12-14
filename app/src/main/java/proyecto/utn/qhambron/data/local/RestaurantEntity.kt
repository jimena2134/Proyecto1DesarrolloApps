package proyecto.utn.qhambron.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import proyecto.utn.qhambron.domain.model.PriceRange
import proyecto.utn.qhambron.domain.model.Province
import proyecto.utn.qhambron.domain.model.Restaurant
import proyecto.utn.qhambron.domain.model.RestaurantLocation
import proyecto.utn.qhambron.domain.model.RestaurantStatus

@Entity(tableName = "restaurants")
data class RestaurantEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val foodType: String,
    val province: String,
    val description: String,
    val minimumPrice: Double?,
    val maximumPrice: Double?,
    val rating: Float,
    val status: String,
    val photoUris: String,
    val locationName: String?,
    val latitude: Double?,
    val longitude: Double?
)

fun RestaurantEntity.toDomain(): Restaurant {

    val priceRange = if (minimumPrice != null && maximumPrice != null) {
        PriceRange(minimumPrice, maximumPrice)
    } else null

    val location = if (latitude != null && longitude != null) {
        RestaurantLocation(locationName ?: "", latitude, longitude)
    } else null

    val photos = if (photoUris.isBlank()) {
        emptyList()
    } else {
        photoUris.split(",")
    }

    return Restaurant(
        id = id,
        name = name,
        foodType = foodType,
        province = Province.valueOf(province),
        description = description,
        priceRange = priceRange,
        rating = rating,
        status = RestaurantStatus.valueOf(status),
        photoUris = photos,
        location = location
    )
}

fun Restaurant.toEntity(): RestaurantEntity {

    return RestaurantEntity(
        id = id,
        name = name,
        foodType = foodType,
        province = province.name,
        description = description,
        minimumPrice = priceRange?.minimumPrice,
        maximumPrice = priceRange?.maximumPrice,
        rating = rating,
        status = status.name,
        photoUris = photoUris.joinToString(","),
        locationName = location?.name,
        latitude = location?.latitude,
        longitude = location?.longitude
    )
}