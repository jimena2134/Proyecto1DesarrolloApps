package proyecto.utn.qhambron.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import proyecto.utn.qhambron.data.local.IRestaurantDao
import proyecto.utn.qhambron.data.local.toDomain
import proyecto.utn.qhambron.data.local.toEntity
import proyecto.utn.qhambron.domain.model.Restaurant
import proyecto.utn.qhambron.domain.repository.IRestaurantRepository

class RestaurantRepositoryImpl(
    private val restaurantDao: IRestaurantDao
) : IRestaurantRepository {

    override fun observeRestaurants(): Flow<List<Restaurant>> =
        restaurantDao.observeRestaurants().map { restaurants ->
            restaurants.map { it.toDomain() }
        }

    override suspend fun getById(id: String): Restaurant? =
        restaurantDao.getRestaurantById(id)?.toDomain()

    override suspend fun addRestaurant(restaurant: Restaurant) {
        restaurantDao.insert(restaurant.toEntity())
    }

    override suspend fun updateRestaurant(restaurant: Restaurant) {
        restaurantDao.update(restaurant.toEntity())
    }

    override suspend fun deleteRestaurant(id: String) {
        val entity = restaurantDao.getRestaurantById(id)

        if (entity != null) {
            restaurantDao.delete(entity)
        }
    }
}