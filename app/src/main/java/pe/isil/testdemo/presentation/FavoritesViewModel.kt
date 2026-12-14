package pe.isil.testdemo.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import pe.isil.testdemo.domain.Favorite
import pe.isil.testdemo.domain.FavoriteRepository

class FavoritesViewModel(private val repository: FavoriteRepository) : ViewModel() {

    private val _favorites = MutableStateFlow<List<Favorite>>(emptyList())
    val favorites: StateFlow<List<Favorite>> = _favorites.asStateFlow()

    fun getFavorites() {
        viewModelScope.launch {
            _favorites.value = repository.getFavorites()
        }
    }

    fun toggleFavorite(favorite: Favorite) {
        viewModelScope.launch {
            if (_favorites.value.contains(favorite)) {
                repository.removeFavorite(favorite)
            } else {
                repository.addFavorite(favorite)
            }
            _favorites.value = repository.getFavorites()
        }
    }
}