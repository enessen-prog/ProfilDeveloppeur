package com.example.profildeveloppeur.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.data.DeveloperProfile
import com.example.profildeveloppeur.data.Project
import com.example.profildeveloppeur.data.enesProfile
import com.example.profildeveloppeur.ui.components.AboutCard
import com.example.profildeveloppeur.ui.components.ContactButton
import com.example.profildeveloppeur.ui.components.ContactSection
import com.example.profildeveloppeur.ui.components.EmptyProjectsMessage
import com.example.profildeveloppeur.ui.components.ProfileHeader
import com.example.profildeveloppeur.ui.components.ProjectCard
import com.example.profildeveloppeur.ui.components.ProjectFilterRow
import com.example.profildeveloppeur.ui.components.ProjectSearchBar
import com.example.profildeveloppeur.ui.components.ProjectsHeader
import com.example.profildeveloppeur.ui.components.SectionTitle
import com.example.profildeveloppeur.ui.components.SkillRow
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

@Composable
fun ProfileScreen(
    profile: DeveloperProfile,
    projects: List<Project>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showOnlyFavorites: Boolean,
    onToggleFavoriteFilter: () -> Unit,
    favoriteProjectIds: Set<Int>,
    onFavoriteClick: (Int) -> Unit,
    selectedTechnologies: Set<String>,
    onTechnologyClick: (String) -> Unit,
    onResetFilters: () -> Unit,
    onContactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ProfileHeader(
                name = profile.name,
                role = profile.role,
                isAvailable = profile.isAvailable,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            AboutCard(
                description = profile.description,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            SectionTitle(text = "Compétences")
        }
        item {
            Text(
                text = "Touchez une ou plusieurs compétences pour voir les projets associés.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            SkillRow(
                skills = profile.skills,
                selectedSkills = selectedTechnologies,
                onSkillClick = onTechnologyClick
            )
        }
        item {
            ProjectsHeader(
                showResetButton = searchQuery.isNotBlank() ||
                    showOnlyFavorites ||
                    selectedTechnologies.isNotEmpty(),
                onResetFilters = onResetFilters,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            ProjectSearchBar(
                query = searchQuery,
                onQueryChange = onSearchQueryChange,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            ProjectFilterRow(
                visibleCount = projects.size,
                favoriteCount = favoriteProjectIds.size,
                showOnlyFavorites = showOnlyFavorites,
                onToggleFavoriteFilter = onToggleFavoriteFilter,
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (projects.isEmpty()) {
            item {
                EmptyProjectsMessage(
                    searchQuery = searchQuery,
                    showOnlyFavorites = showOnlyFavorites,
                    selectedTechnologies = selectedTechnologies,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        items(projects, key = { project -> project.id }) { project ->
            ProjectCard(
                project = project,
                isFavorite = project.id in favoriteProjectIds,
                onFavoriteClick = { onFavoriteClick(project.id) },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            SectionTitle(text = "Contact")
        }
        item {
            ContactSection(
                email = profile.email,
                location = profile.location,
                availability = profile.availability,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            ContactButton(
                text = "Contacter",
                onClick = onContactClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(name = "Recherche vide, aucun favori", showBackground = true)
@Composable
fun ProfileScreenDefaultPreview() {
    ProfilDeveloppeurTheme(darkTheme = false) {
        Surface {
            ProfileScreen(
                profile = enesProfile,
                projects = enesProfile.projects,
                searchQuery = "",
                onSearchQueryChange = {},
                showOnlyFavorites = false,
                onToggleFavoriteFilter = {},
                favoriteProjectIds = emptySet(),
                onFavoriteClick = {},
                selectedTechnologies = emptySet(),
                onTechnologyClick = {},
                onResetFilters = {},
                onContactClick = {}
            )
        }
    }
}

@Preview(
    name = "Recherche active, favoris uniquement",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProfileScreenFilteredPreview() {
    val searchQuery = "Kotlin"
    val favoriteProjectIds = setOf(1, 2, 4)
    ProfilDeveloppeurTheme(darkTheme = true) {
        Surface {
            ProfileScreen(
                profile = enesProfile,
                projects = filterProjects(
                    projects = enesProfile.projects,
                    searchQuery = searchQuery,
                    showOnlyFavorites = true,
                    favoriteProjectIds = favoriteProjectIds
                ),
                searchQuery = searchQuery,
                onSearchQueryChange = {},
                showOnlyFavorites = true,
                onToggleFavoriteFilter = {},
                favoriteProjectIds = favoriteProjectIds,
                onFavoriteClick = {},
                selectedTechnologies = emptySet(),
                onTechnologyClick = {},
                onResetFilters = {},
                onContactClick = {}
            )
        }
    }
}

@Preview(name = "Filtre Jetpack Compose sans résultat", showBackground = true)
@Composable
fun ProfileScreenNoResultPreview() {
    val selectedTechnologies = setOf("Jetpack Compose")
    val favoriteProjectIds = setOf(2, 5)
    ProfilDeveloppeurTheme(darkTheme = false) {
        Surface {
            ProfileScreen(
                profile = enesProfile,
                projects = filterProjects(
                    projects = enesProfile.projects,
                    searchQuery = "",
                    showOnlyFavorites = true,
                    favoriteProjectIds = favoriteProjectIds,
                    selectedTechnologies = selectedTechnologies
                ),
                searchQuery = "",
                onSearchQueryChange = {},
                showOnlyFavorites = true,
                onToggleFavoriteFilter = {},
                favoriteProjectIds = favoriteProjectIds,
                onFavoriteClick = {},
                selectedTechnologies = selectedTechnologies,
                onTechnologyClick = {},
                onResetFilters = {},
                onContactClick = {}
            )
        }
    }
}

@Preview(name = "ProjectCard favori", showBackground = true)
@Composable
fun ProjectCardPreview() {
    ProfilDeveloppeurTheme {
        ProjectCard(
            project = enesProfile.projects.first(),
            isFavorite = true,
            onFavoriteClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
