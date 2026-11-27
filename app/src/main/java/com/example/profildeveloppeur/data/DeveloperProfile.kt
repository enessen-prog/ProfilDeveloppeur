package com.example.profildeveloppeur.data

data class Project(
    val id: Int,
    val title: String,
    val description: String,
    val technologies: List<String>
)

data class DeveloperProfile(
    val name: String,
    val role: String,
    val description: String,
    val isAvailable: Boolean,
    val skills: List<String>,
    val projects: List<Project>,
    val email: String,
    val location: String,
    val availability: String
)

val enesProfile = DeveloperProfile(
    name = "Enes Sen",
    role = "Développeur Android junior",
    description = "Étudiant en master informatique, passionné par le développement mobile et les interfaces modernes avec Jetpack Compose.",
    isAvailable = true,
    skills = listOf("Kotlin", "Jetpack Compose", "Material 3", "Git", "SQL", "Java"),
    projects = listOf(
        Project(
            id = 1,
            title = "Profil développeur",
            description = "Fiche de profil réalisée avec des composables réutilisables.",
            technologies = listOf("Kotlin", "Jetpack Compose", "Git")
        ),
        Project(
            id = 2,
            title = "Gestion de bibliothèque",
            description = "Application de suivi des emprunts de livres pour un projet universitaire.",
            technologies = listOf("Java", "SQL")
        ),
        Project(
            id = 3,
            title = "Site vitrine",
            description = "Site web responsive pour une association étudiante.",
            technologies = listOf("HTML", "CSS", "JavaScript", "Git")
        ),
        Project(
            id = 4,
            title = "Météo du campus",
            description = "Application qui affiche la météo locale avec une interface Material 3.",
            technologies = listOf("Kotlin", "Jetpack Compose", "Material 3")
        ),
        Project(
            id = 5,
            title = "Gestionnaire de tâches",
            description = "Liste de tâches avec priorités et filtres pour organiser ses révisions.",
            technologies = listOf("Kotlin", "ViewModel", "StateFlow")
        )
    ),
    email = "enes.sen@exemple.fr",
    location = "France",
    availability = "Alternance à partir de septembre"
)
