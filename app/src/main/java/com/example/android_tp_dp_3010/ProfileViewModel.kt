package com.example.android_tp_dp_3010

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onToggleFavoriteFilter() {
        _uiState.update { it.copy(showOnlyFavorites = !it.showOnlyFavorites) }
    }

    fun onFavoriteClick(projectId: Int) {
        _uiState.update {
            val favorites = if (projectId in it.favoriteProjectIds) {
                it.favoriteProjectIds - projectId
            } else {
                it.favoriteProjectIds + projectId
            }
            it.copy(favoriteProjectIds = favorites)
        }
    }
}
