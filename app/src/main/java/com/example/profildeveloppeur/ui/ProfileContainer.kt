package com.example.profildeveloppeur.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProfileContainer(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    ProfileScreen(
        profile = uiState.profile,
        projects = uiState.projects,
        searchQuery = uiState.searchQuery,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        showOnlyFavorites = uiState.showOnlyFavorites,
        onToggleFavoriteFilter = viewModel::onToggleFavoriteFilter,
        favoriteProjectIds = uiState.favoriteProjectIds,
        onFavoriteClick = viewModel::onFavoriteClick,
        selectedTechnologies = uiState.selectedTechnologies,
        onTechnologyClick = viewModel::onTechnologyClick,
        onResetFilters = viewModel::onResetFilters,
        onContactClick = { context.openEmail(uiState.profile.email) },
        modifier = modifier
    )
}

private fun Context.openEmail(email: String) {
    val intent = Intent(Intent.ACTION_SENDTO, "mailto:$email".toUri())
    runCatching { startActivity(intent) }
        .onFailure { error ->
            if (error !is ActivityNotFoundException) throw error
            Toast.makeText(this, "Aucune application de messagerie installée", Toast.LENGTH_SHORT).show()
        }
}
