package com.example.profildeveloppeur.ui

import com.example.profildeveloppeur.data.DeveloperProfile
import com.example.profildeveloppeur.data.Project

data class ProfileUiState(
    val profile: DeveloperProfile,
    val searchQuery: String = "",
    val showOnlyFavorites: Boolean = false,
    val favoriteProjectIds: Set<Int> = emptySet(),
    val selectedTechnologies: Set<String> = emptySet(),
    val projects: List<Project> = profile.projects
)

fun filterProjects(
    projects: List<Project>,
    searchQuery: String,
    showOnlyFavorites: Boolean,
    favoriteProjectIds: Set<Int>,
    selectedTechnologies: Set<String> = emptySet()
): List<Project> {
    val query = searchQuery.trim()
    return projects
        .filter { project ->
            query.isEmpty() ||
                project.title.contains(query, ignoreCase = true) ||
                project.technologies.any { it.contains(query, ignoreCase = true) } ||
                project.description.contains(query, ignoreCase = true)
        }
        .filter { project -> !showOnlyFavorites || project.id in favoriteProjectIds }
        .filter { project ->
            selectedTechnologies.isEmpty() || project.technologies.any { it in selectedTechnologies }
        }
}
