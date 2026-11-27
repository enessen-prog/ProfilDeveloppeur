package com.example.profildeveloppeur.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.R
import com.example.profildeveloppeur.data.Project

@Composable
fun ProjectsHeader(
    showResetButton: Boolean,
    onResetFilters: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SectionTitle(
            text = "Projets",
            modifier = Modifier.weight(1f)
        )
        if (showResetButton) {
            TextButton(
                onClick = onResetFilters,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_close),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Réinitialiser")
            }
        }
    }
}

@Composable
fun ProjectSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        singleLine = true,
        label = { Text(text = "Rechercher un projet") },
        placeholder = { Text(text = "Titre, technologie…") },
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_search),
                contentDescription = null
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_close),
                        contentDescription = "Effacer la recherche"
                    )
                }
            }
        },
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
    )
}

@Composable
fun ProjectFilterRow(
    visibleCount: Int,
    favoriteCount: Int,
    showOnlyFavorites: Boolean,
    onToggleFavoriteFilter: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = projectCountLabel(visibleCount),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        FilterChip(
            selected = showOnlyFavorites,
            onClick = onToggleFavoriteFilter,
            label = { Text(text = favoriteFilterLabel(favoriteCount)) },
            leadingIcon = {
                Icon(
                    painter = painterResource(
                        id = if (showOnlyFavorites) R.drawable.ic_star else R.drawable.ic_star_border
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        )
    }
}

private fun projectCountLabel(count: Int): String = when (count) {
    0 -> "Aucun projet affiché"
    1 -> "1 projet affiché"
    else -> "$count projets affichés"
}

private fun favoriteFilterLabel(favoriteCount: Int): String =
    if (favoriteCount == 0) "Favoris uniquement" else "Favoris uniquement ($favoriteCount)"

@Composable
fun EmptyProjectsMessage(
    searchQuery: String,
    showOnlyFavorites: Boolean,
    selectedTechnologies: Set<String>,
    modifier: Modifier = Modifier
) {
    Text(
        text = emptyProjectsLabel(searchQuery, showOnlyFavorites, selectedTechnologies),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(vertical = 8.dp)
    )
}

private fun emptyProjectsLabel(
    searchQuery: String,
    showOnlyFavorites: Boolean,
    selectedTechnologies: Set<String>
): String {
    val query = searchQuery.trim()
    val technologies = selectedTechnologies.joinToString(separator = " ou ")
    return when {
        query.isNotEmpty() -> "Aucun projet ne correspond à « $query »."
        showOnlyFavorites && selectedTechnologies.isNotEmpty() ->
            "Aucun projet favori n'utilise $technologies."
        showOnlyFavorites -> "Aucun projet n'est encore marqué comme favori."
        selectedTechnologies.isNotEmpty() -> "Aucun projet n'utilise $technologies."
        else -> "Aucun projet à afficher."
    }
}

@Composable
fun ProjectCard(
    project: Project,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 16.dp, end = 4.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_code),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = project.technologies.joinToString(separator = " · "),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
            FavoriteButton(
                isFavorite = isFavorite,
                onClick = onFavoriteClick
            )
        }
    }
}

@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            painter = painterResource(
                id = if (isFavorite) R.drawable.ic_star else R.drawable.ic_star_border
            ),
            contentDescription = if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris",
            tint = if (isFavorite) {
                MaterialTheme.colorScheme.tertiary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            }
        )
    }
}
