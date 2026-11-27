package com.example.android_tp_dp_3010

data class Project(
    val id: Int,
    val title: String,
    val description: String,
    val technologies: List<String>
)

val sampleProjects = listOf(
    Project(1, "Profil développeur", "Fiche de profil en Jetpack Compose.", listOf("Kotlin", "Compose", "Material 3")),
    Project(2, "API de tâches", "API REST pour gérer une liste de tâches.", listOf("NestJS", "TypeScript", "PostgreSQL")),
    Project(3, "Pipeline CI/CD", "Build, tests et déploiement automatisés.", listOf("Docker", "GitHub Actions", "Git")),
    Project(4, "Product Explorer", "Catalogue de produits avec détail et favoris.", listOf("Kotlin", "Compose", "ViewModel")),
    Project(5, "Monitoring serveur", "Tableau de bord de supervision d'infrastructure.", listOf("Docker", "Linux", "Grafana"))
)
