package pe.isil.testdemo.domain

interface FavoriteRepository {

    suspend fun getFavorites(): List<Favorite>

    suspend fun  addFavorite(favorite: Favorite)

    suspend fun removeFavorite(favorite: Favorite)
}