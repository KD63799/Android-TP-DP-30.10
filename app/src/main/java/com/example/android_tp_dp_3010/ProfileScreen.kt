package com.example.android_tp_dp_3010

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.android_tp_dp_3010.ui.theme.AndroidTPDP3010Theme

// Container : relie le ViewModel à Compose (récupère, collecte, transmet).
@Composable
fun ProfileContainer(modifier: Modifier = Modifier, viewModel: ProfileViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    ProfileScreen(
        uiState = uiState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onToggleFavoriteFilter = viewModel::onToggleFavoriteFilter,
        onFavoriteClick = viewModel::onFavoriteClick,
        modifier = modifier
    )
}

// Écran stateless : reçoit l'état et des callbacks, ne stocke rien.
@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onSearchQueryChange: (String) -> Unit,
    onToggleFavoriteFilter: () -> Unit,
    onFavoriteClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val visible = uiState.visibleProjects
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ProfileCard(
                name = "kd63799",
                role = "Développeur / DevOps",
                description = "En poste depuis décembre 2024, je prépare en parallèle " +
                    "un master en architecture logicielle à l'ESGI.",
                skills = listOf("Kotlin", "Jetpack Compose", "Git", "NestJS"),
                email = "kd63799@example.com",
                availability = "En poste depuis décembre 2024 à Marseille, ouvert aux échanges",
                isAvailable = true
            )
        }
        item {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                label = { Text("Rechercher un projet (titre, technologie…)") },
                singleLine = true,
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(Icons.Filled.Clear, contentDescription = "Effacer la recherche")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = projectCountText(visible.size),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
                FilterChip(
                    selected = uiState.showOnlyFavorites,
                    onClick = onToggleFavoriteFilter,
                    label = { Text("Favoris uniquement") }
                )
            }
        }
        if (visible.isEmpty()) {
            item { Text("Aucun projet ne correspond.", style = MaterialTheme.typography.bodyMedium) }
        }
        items(visible, key = { it.id }) { project ->
            ProjectCard(
                project = project,
                isFavorite = project.id in uiState.favoriteProjectIds,
                onFavoriteClick = { onFavoriteClick(project.id) }
            )
        }
    }
}

fun projectCountText(count: Int) =
    if (count <= 1) "$count projet affiché" else "$count projets affichés"

@Composable
fun ProjectCard(
    project: Project,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.medium
    ) {
        Row(modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 12.dp, end = 4.dp)) {
            Column(modifier = Modifier.weight(1f).padding(top = 8.dp)) {
                Text(project.title, style = MaterialTheme.typography.titleMedium)
                Text(project.description, style = MaterialTheme.typography.bodyMedium)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(top = 8.dp).horizontalScroll(rememberScrollState())
                ) {
                    project.technologies.forEach { SkillTag(skill = it) }
                }
            }
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun ProfileCard(
    name: String,
    role: String,
    description: String,
    skills: List<String>,
    email: String,
    availability: String,
    isAvailable: Boolean,
    modifier: Modifier = Modifier
) {
    // État local : purement visuel, personne d'autre n'en a besoin, donc il reste ici.
    var showContact by rememberSaveable { mutableStateOf(false) }
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.large
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            ProfileHeader(name = name, role = role)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 12.dp)
            )
            Text(
                text = "Compétences",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                skills.forEach { SkillTag(skill = it) }
            }
            TextButton(onClick = { showContact = !showContact }) {
                Text(
                    if (showContact) "Masquer les informations de contact"
                    else "Afficher les informations de contact"
                )
            }
            if (showContact) {
                InfoLine(label = "Email", value = email)
                AvailabilityZone(
                    text = availability,
                    isAvailable = isAvailable,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
fun ProfileHeader(name: String, role: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = name, style = MaterialTheme.typography.headlineMedium)
        Text(
            text = role,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun SkillTag(skill: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = skill,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
fun InfoLine(label: String, value: String, modifier: Modifier = Modifier) {
    Text(text = "$label : $value", style = MaterialTheme.typography.bodySmall, modifier = modifier)
}

@Composable
fun AvailabilityZone(text: String, isAvailable: Boolean, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = if (isAvailable) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.errorContainer
        },
        shape = MaterialTheme.shapes.medium
    ) {
        Text(
            text = (if (isAvailable) "Disponible : " else "Non disponible : ") + text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(12.dp)
        )
    }
}

@Preview(showBackground = true, name = "Recherche vide, aucun favori")
@Composable
fun ProfileScreenDefaultPreview() {
    AndroidTPDP3010Theme {
        ProfileScreen(
            uiState = ProfileUiState(),
            onSearchQueryChange = {},
            onToggleFavoriteFilter = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Recherche + favoris uniquement")
@Composable
fun ProfileScreenFilteredPreview() {
    AndroidTPDP3010Theme {
        ProfileScreen(
            uiState = ProfileUiState(
                searchQuery = "compose",
                showOnlyFavorites = true,
                favoriteProjectIds = setOf(1, 4, 5)
            ),
            onSearchQueryChange = {},
            onToggleFavoriteFilter = {},
            onFavoriteClick = {}
        )
    }
}
