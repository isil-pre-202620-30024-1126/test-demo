package pe.isil.testdemo

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import pe.isil.testdemo.domain.Favorite
import pe.isil.testdemo.domain.FavoriteRepository
import pe.isil.testdemo.presentation.FavoritesViewModel

@OptIn(ExperimentalCoroutinesApi::class)
class FavoritesViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: FavoriteRepository
    private lateinit var viewModel: FavoritesViewModel

    @Before
    fun setUp () {
        repository = FakeRepository()
        viewModel = FavoritesViewModel(repository)
    }

    @Test
    fun getFavoritesReturnsEmptyList() = runTest {
        viewModel.getFavorites()
        advanceUntilIdle()
        assert(viewModel.favorites.value.isEmpty())
    }

    @Test
    fun toggleFavoriteUpdatesFavorites() = runTest {
        val favorite = Favorite(1, "Nike Air")

        viewModel.toggleFavorite(favorite)
        viewModel.toggleFavorite(favorite)
        advanceUntilIdle()
        assert(viewModel.favorites.value.isEmpty())
    }

}