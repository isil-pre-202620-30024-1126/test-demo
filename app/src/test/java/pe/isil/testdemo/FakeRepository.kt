package pe.isil.testdemo

import pe.isil.testdemo.domain.Favorite
import pe.isil.testdemo.domain.FavoriteRepository

class FakeRepository : FavoriteRepository {
    private val favorites = mutableListOf<Favorite>()

    override suspend fun getFavorites(): List<Favorite> {
        return favorites.toList()
    }

    override suspend fun addFavorite(favorite: Favorite) {
        favorites.add(favorite)
    }

    override suspend fun removeFavorite(favorite: Favorite) {
        favorites.remove(favorite)
    }
}