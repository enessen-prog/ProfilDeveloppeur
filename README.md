# Profil développeur Compose – Amélioration UI

> Branche `08-Devoir-Amelioration-UI-Profil-developpeur`. La version du premier devoir reste disponible sur la branche `main`.

## Description

Cette application Android affiche le profil d'un développeur Android junior, réalisé avec Jetpack Compose et Material Design 3.
L'écran présente un en-tête avec un avatar et un badge de disponibilité, une description, une liste horizontale de compétences, une liste de projets, une zone de contact et un bouton « Contacter ».
Toutes les données sont locales : elles sont écrites directement en Kotlin dans `data/DeveloperProfile.kt`.
L'application prend en charge un thème clair et un thème sombre.

## Composants Compose utilisés

| Composant | Utilisation |
|---|---|
| `Text` | nom, rôle, titres de sections, descriptions, compétences, projets |
| `Button` | action principale « Contacter » (`ContactButton`) |
| `Icon` | icône de projet, icônes des champs de contact, icône du bouton, coche du badge |
| `Image` | avatar du profil, une image PNG dans `res/drawable` (`AvatarWithBadge`) |
| `Card` | `AboutCard`, `SkillCard`, `ProjectCard`, `ContactCard` |
| `OutlinedTextField` (lecture seule) | email, localisation et disponibilité (`ReadOnlyInfoField`) |
| `Surface` | en-tête du profil, badge de l'avatar, étiquette de disponibilité |
| `Scaffold` | structure de l'écran dans `MainActivity` |

## Layouts utilisés

- `LazyColumn` : structure verticale de tout l'écran (`ProfileScreen`) ;
- `Column` : contenu de l'en-tête et des cartes ;
- `Row` : icône et texte côte à côte dans `ProjectCard`, icône et texte dans le bouton ;
- `Box` : avatar avec le badge « disponible » superposé en bas à droite (`AvatarWithBadge`) ;
- `Spacer` : espacements entre l'avatar et le nom, entre une icône et son texte, etc. ;
- `Surface` : zone colorée de l'en-tête, cohérente avec le thème (`primaryContainer`).

## Listes avec LazyColumn et LazyRow

- **`LazyColumn`** (`ProfileScreen`) : tout l'écran est une liste verticale. Les blocs fixes (en-tête, à propos, contact, bouton) sont ajoutés avec `item { }`, et les projets avec `items(profile.projects) { project -> ProjectCard(project) }`. Seuls les éléments visibles sont composés, et l'écran défile naturellement.
- **`LazyRow`** (`SkillRow`) : les compétences s'affichent dans une liste horizontale qui défile, avec `items(skills) { skill -> SkillCard(skill) }`.

Chaque élément est affiché avec un composable réutilisable qui reçoit ses données en paramètre : `SkillCard(skill)` pour les compétences et `ProjectCard(project)` pour les projets.

## Choix de thème

Le thème est défini dans `ui/theme` :

- **`Color.kt` / `Theme.kt`** : une palette personnalisée bleu (primaire), turquoise (secondaire) et orange (tertiaire), déclinée en `lightColorScheme` et `darkColorScheme`. Les couleurs dynamiques d'Android 12 sont désactivées, pour garder une identité visuelle identique sur tous les appareils. Le thème suit le réglage du système (`isSystemInDarkTheme()`).
- **`Type.kt`** : une typographie personnalisée (`headlineMedium` en gras pour le nom, `titleLarge` pour les titres de sections, `bodyLarge`/`bodyMedium` pour les textes, `labelLarge` pour les étiquettes).
- **`Shape.kt`** : des coins arrondis `small` (8 dp) pour les compétences et les champs, `medium` (16 dp) pour les cartes et le bouton, `large` (24 dp) pour l'en-tête.

Les composables n'utilisent jamais de couleur en dur : ils passent toujours par `MaterialTheme.colorScheme`, `MaterialTheme.typography` et `MaterialTheme.shapes`. Le passage au thème sombre est donc automatique.

## Previews

- `ProfileScreenLightPreview` : écran complet en thème clair ;
- `ProfileScreenDarkPreview` : écran complet en thème sombre ;
- `ProfileScreenUnavailablePreview` : un autre profil (full-stack, non disponible, donc sans badge) ;
- `ProjectCardPreview` : la carte de projet seule.

## Captures d'écran

| Thème clair | Thème sombre | Profil non disponible |
|---|---|---|
| ![Thème clair](screenshots/profil-clair.png) | ![Thème sombre](screenshots/profil-sombre.png) | ![Profil non disponible](screenshots/profil-non-disponible.png) |

Carte de projet réutilisable (`ProjectCard`) :

![ProjectCard](screenshots/project-card.png)

## Quelles notions du chapitre Compose UI avez-vous réutilisées dans cette application ?

J'ai réutilisé les **composants fondamentaux** (`Text`, `Button`, `Icon`, `Image`, `Card`, `OutlinedTextField` en lecture seule) et les **layouts** (`Column`, `Row`, `Box` pour superposer le badge sur l'avatar, `Spacer`, `Surface`). J'ai aussi utilisé les **listes modernes**, avec une `LazyColumn` pour l'écran et une `LazyRow` pour les compétences, dont les éléments sont des composables réutilisables (`SkillCard`, `ProjectCard`). Enfin, j'ai appliqué **Material Design 3** avec un `colorScheme`, une `typography` et des `shapes` personnalisés, en thème clair et sombre. Les bonnes pratiques du premier devoir sont conservées : paramètres, `modifier` passé par le parent et callbacks.

## Lien du dépôt

https://github.com/enessen-prog/ProfilDeveloppeur/tree/08-Devoir-Amelioration-UI-Profil-developpeur
