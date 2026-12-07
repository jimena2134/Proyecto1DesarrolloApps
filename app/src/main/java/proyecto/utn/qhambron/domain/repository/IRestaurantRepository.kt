package proyecto.utn.qhambron.domain.repository

import kotlinx.coroutines.flow.Flow
import proyecto.utn.qhambron.domain.model.Restaurant

interface IRestaurantRepository {

    fun observeRestaurants(): Flow<List<Restaurant>>

    suspend fun getById(id: String): Restaurant?

    suspend fun addRestaurant(restaurant: Restaurant)

    suspend fun updateRestaurant(restaurant: Restaurant)

    suspend fun deleteRestaurant(id: String)
}