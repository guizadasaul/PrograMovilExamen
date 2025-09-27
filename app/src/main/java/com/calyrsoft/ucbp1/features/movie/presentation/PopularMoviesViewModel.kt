package com.calyrsoft.ucbp1.features.movie.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel
import com.calyrsoft.ucbp1.features.movie.domain.repository.IMoviesRepository
import com.calyrsoft.ucbp1.features.movie.domain.usecase.FetchPopularMoviesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class PopularMoviesViewModel(
    private val fetchPopularMoviesUseCase: FetchPopularMoviesUseCase,
    private val repository: IMoviesRepository
) : ViewModel() {

    sealed interface UiState {
        data object Loading : UiState
        data class Success(val movies: List<MovieModel>) : UiState
        data class Error(val message: String) : UiState
    }

    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state

    private var lastRemote: List<MovieModel> = emptyList()

    init {
        fetchPopularMovies()
        viewModelScope.launch {
            repository.observeLikedIds().collect { likedIds ->
                val merged = applyLikesAndSort(lastRemote, likedIds)
                if (_state.value is UiState.Success) {
                    _state.value = UiState.Success(merged)
                }
            }
        }
    }

    fun fetchPopularMovies() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            fetchPopularMoviesUseCase.invoke()
                .onSuccess { remote ->
                    lastRemote = remote
                    val likedIds = (repository.observeLikedIds().firstOrNull() ?: emptySet())
                    _state.value = UiState.Success(applyLikesAndSort(remote, likedIds))
                }
                .onFailure { e ->
                    _state.value = UiState.Error(e.message ?: "Error desconocido")
                }
        }
    }

    fun onLikeClick(movieId: Int) {
        viewModelScope.launch {
            repository.toggleLike(movieId)
        }
    }

    private fun applyLikesAndSort(
        movies: List<MovieModel>,
        likedIds: Set<Int>
    ): List<MovieModel> =
        movies
            .map { it.copy(isLiked = likedIds.contains(it.id)) }
            .sortedWith(
                compareByDescending<MovieModel> { it.isLiked }
                    .thenBy { it.title.lowercase() }
            )
}
