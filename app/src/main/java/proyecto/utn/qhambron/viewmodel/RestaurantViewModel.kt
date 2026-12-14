package proyecto.utn.qhambron.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import proyecto.utn.qhambron.domain.model.Restaurant
import proyecto.utn.qhambron.domain.model.RestaurantFilter
import proyecto.utn.qhambron.domain.repository.IRestaurantRepository

class RestaurantViewModel(
    private val repository: IRestaurantRepository
) : ViewModel() {

    fun observeRestaurants(): Flow<List<Restaurant>> =
        repository.observeRestaurants()

    suspend fun getRestaurantById(id: String): Restaurant? =
        repository.getById(id)

    suspend fun saveRestaurant(restaurant: Restaurant) {
        repository.addRestaurant(restaurant)
    }

    suspend fun updateRestaurant(restaurant: Restaurant) {
        repository.updateRestaurant(restaurant)
    }

    suspend fun removeRestaurant(id: String) {
        repository.deleteRestaurant(id)
    }

    fun filterRestaurants(
        restaurants: List<Restaurant>,
        filter: RestaurantFilter
    ): List<Restaurant> {

        return restaurants.filter { restaurant ->

            val matchesFoodType =
                filter.foodType.isNullOrBlank() ||
                        restaurant.foodType.equals(
                            filter.foodType.trim(),
                            ignoreCase = true
                        )

            val matchesProvince =
                filter.province == null ||
                        restaurant.province == filter.province

            val matchesStatus =
                filter.status == null ||
                        restaurant.status == filter.status

            matchesFoodType &&
                    matchesProvince &&
                    matchesStatus
        }
    }
}