package com.example.android_tp_dp_3010

data class ProfileUiState(
    val projects: List<Project> = sampleProjects,
    val searchQuery: String = "",
    val showOnlyFavorites: Boolean = false,
    val favoriteProjectIds: Set<Int> = emptySet()
) {
    // Liste affichée : dérivée des autres champs, donc toujours cohérente avec eux.
    val visibleProjects: List<Project>
        get() {
            val query = searchQuery.trim()
            return projects.filter { project ->
                (!showOnlyFavorites || project.id in favoriteProjectIds) &&
                    (query.isEmpty() ||
                        project.title.contains(query, ignoreCase = true) ||
                        project.description.contains(query, ignoreCase = true) ||
                        project.technologies.any { it.contains(query, ignoreCase = true) })
            }
        }
}
