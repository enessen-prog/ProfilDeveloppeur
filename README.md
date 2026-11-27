# Profil développeur interactif

> Branche `12-Devoir-Rendre-Profil-developpeur-interactive`. Les versions précédentes sont sur `main` (premier devoir) et `08-Devoir-Amelioration-UI-Profil-developpeur` (amélioration UI).

## Description

Mon application Profil développeur devient un petit portfolio interactif en Jetpack Compose.

**Fonctionnalités demandées :**

- rechercher un projet par titre, technologie ou description ;
- ajouter ou retirer un projet des favoris avec l'étoile ;
- afficher tous les projets ou seulement les favoris ;
- voir le nombre de projets affichés ;
- afficher ou masquer les informations de contact.

**Fonctionnalités en plus :**

- filtrer les projets en touchant une ou plusieurs compétences ;
- bouton « Réinitialiser » à côté de « Projets » quand un filtre est actif ;
- croix pour effacer la recherche ;
- nombre de favoris sur le filtre, par exemple « Favoris uniquement (2) » ;
- message adapté quand aucun projet ne correspond ;
- le bouton « Contacter » ouvre l'application mail avec l'adresse déjà remplie.

Les données sont locales, dans `data/DeveloperProfile.kt`. Chaque projet a un `id`.

## États gérés par l'application

Ils sont regroupés dans `ProfileUiState` :

- `searchQuery` : le texte de recherche ;
- `showOnlyFavorites` : le filtre favoris ;
- `favoriteProjectIds` : les projets favoris ;
- `selectedTechnologies` : les compétences sélectionnées ;
- `projects` : la liste affichée.

## État local

> Quel état avez-vous conservé directement dans un composable et pourquoi ?

`isExpanded` dans `ContactSection`, avec `rememberSaveable`. Il sert seulement à afficher ou masquer les infos de contact, rien d'autre dans l'écran n'en dépend, donc pas besoin de le mettre dans le ViewModel.

## State Hoisting

> Pourquoi votre composable d'écran principal peut-il être considéré comme stateless ?

`ProfileScreen` ne garde aucun état : il reçoit les valeurs en paramètres et appelle des callbacks (`onSearchQueryChange`, `onFavoriteClick`…) quand l'utilisateur agit. C'est pour ça que les previews peuvent l'afficher sans ViewModel.

## ViewModel

> Quel est le rôle de votre ViewModel dans cette application ?

`ProfileViewModel` garde l'état de l'écran et réagit aux actions : recherche, favoris, filtres et réinitialisation. À chaque changement, il recalcule la liste des projets affichés.

## StateFlow

> Comment l'interface est-elle informée lorsqu'un état change ?

Le ViewModel a un `MutableStateFlow` privé et expose un `StateFlow` public. `ProfileContainer` le lit avec `collectAsState()`, donc dès que le ViewModel publie un nouvel état, Compose redessine l'écran.

## Organisation du code

| Élément | Rôle |
|---|---|
| `ProfileViewModel` | gère l'état et les actions |
| `ProfileUiState` | regroupe l'état de l'écran |
| `ProfileContainer` | relie le ViewModel à l'écran |
| `ProfileScreen` | affiche l'écran (stateless) |
| `ProjectCard` | la carte d'un projet avec son étoile |
| `ui/components/` | les autres composables : en-tête, compétences, recherche, filtres, contact |

Previews dans `ProfileScreen.kt` : écran par défaut (clair), recherche « Kotlin » avec favoris (sombre), filtre sans résultat, et une carte favori.

## Captures d'écran

| Au lancement | Une compétence | Deux compétences |
|---|---|---|
| ![Au lancement](screenshots/app-defaut.png) | ![Une compétence](screenshots/app-une-competence.png) | ![Deux compétences](screenshots/app-deux-competences.png) |

| Mode sombre, recherche « Kotlin » et favoris | Carte d'un projet favori |
|---|---|
| ![Mode sombre](screenshots/interactif-sombre.png) | ![Carte favori](screenshots/interactif-carte-favori.png) |
