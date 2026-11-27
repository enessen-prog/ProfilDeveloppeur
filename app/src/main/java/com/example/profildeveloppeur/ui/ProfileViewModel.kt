package com.example.profildeveloppeur.ui

import androidx.lifecycle.ViewModel
import com.example.profildeveloppeur.data.enesProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState(profile = enesProfile))
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { state -> state.copy(searchQuery = query).withVisibleProjects() }
    }

    fun onToggleFavoriteFilter() {
        _uiState.update { state ->
            state.copy(showOnlyFavorites = !state.showOnlyFavorites).withVisibleProjects()
        }
    }

    fun onFavoriteClick(projectId: Int) {
        _uiState.update { state ->
            val favorites = if (projectId in state.favoriteProjectIds) {
                state.favoriteProjectIds - projectId
            } else {
                state.favoriteProjectIds + projectId
            }
            state.copy(favoriteProjectIds = favorites).withVisibleProjects()
        }
    }

    fun onTechnologyClick(technology: String) {
        _uiState.update { state ->
            val selected = if (technology in state.selectedTechnologies) {
                state.selectedTechnologies - technology
            } else {
                state.selectedTechnologies + technology
            }
            state.copy(selectedTechnologies = selected).withVisibleProjects()
        }
    }

    fun onResetFilters() {
        _uiState.update { state ->
            state.copy(
                searchQuery = "",
                showOnlyFavorites = false,
                selectedTechnologies = emptySet()
            ).withVisibleProjects()
        }
    }

    private fun ProfileUiState.withVisibleProjects(): ProfileUiState =
        copy(
            projects = filterProjects(
                projects = profile.projects,
                searchQuery = searchQuery,
                showOnlyFavorites = showOnlyFavorites,
                favoriteProjectIds = favoriteProjectIds,
                selectedTechnologies = selectedTechnologies
            )
        )
}
