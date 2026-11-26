package com.example.profildeveloppeur.data

data class Project(
    val title: String,
    val description: String,
    val technologies: String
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
            title = "Profil développeur",
            description = "Fiche de profil réalisée avec des composables réutilisables.",
            technologies = "Kotlin · Compose"
        ),
        Project(
            title = "Gestion de bibliothèque",
            description = "Application de suivi des emprunts de livres pour un projet universitaire.",
            technologies = "Java · SQL"
        ),
        Project(
            title = "Site vitrine",
            description = "Site web responsive pour une association étudiante.",
            technologies = "HTML · CSS · JavaScript"
        )
    ),
    email = "enes.sen@exemple.fr",
    location = "France",
    availability = "Alternance à partir de septembre"
)

val paulProfile = DeveloperProfile(
    name = "Paul Durand",
    role = "Développeur full-stack",
    description = "Trois ans d'expérience sur des applications web et des API REST.",
    isAvailable = false,
    skills = listOf("TypeScript", "React", "Node.js", "PostgreSQL", "Docker"),
    projects = listOf(
        Project(
            title = "Plateforme de réservation",
            description = "Réservation de salles de réunion en ligne.",
            technologies = "React · Node.js"
        ),
        Project(
            title = "API de facturation",
            description = "API REST pour générer des factures en PDF.",
            technologies = "Node.js · PostgreSQL"
        )
    ),
    email = "paul.durand@exemple.fr",
    location = "Lyon",
    availability = "En poste actuellement"
)
