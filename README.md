# Profil développeur interactif

> Branche `12-Devoir-Rendre-Profil-developpeur-interactive`. Les versions précédentes restent disponibles sur les branches `main` (premier devoir) et `08-Devoir-Amelioration-UI-Profil-developpeur` (amélioration UI).

## Description

L'application Profil développeur devient un petit portfolio interactif réalisé avec Jetpack Compose. Elle présente le développeur (nom, rôle, présentation, compétences, projets, contact) et permet maintenant d'interagir avec ses projets.

### Fonctionnalités demandées par le devoir

| Fonctionnalité | Comment l'utiliser |
|---|---|
| Rechercher un projet | taper dans le champ « Rechercher un projet » : la recherche porte sur le titre, les technologies et la description, sans tenir compte des majuscules |
| Marquer un projet comme favori | toucher l'étoile d'une carte : l'étoile devient pleine et colorée, un nouvel appui retire le favori |
| Afficher uniquement les favoris | activer le filtre « Favoris uniquement » ; le désactiver affiche de nouveau tous les projets |
| Nombre de projets affichés | le texte « 5 projets affichés », « 1 projet affiché » ou « Aucun projet affiché » se met à jour avec la recherche et les filtres |
| État local dans un composable | le bouton « Afficher les informations de contact » affiche ou masque l'email, la localisation et la disponibilité |

### Fonctionnalités en plus

| Fonctionnalité | Comment l'utiliser |
|---|---|
| Filtre par compétence | toucher une ou plusieurs compétences (Kotlin, Java, Git…) : seuls les projets qui utilisent au moins l'une d'elles restent affichés. Une compétence sélectionnée est colorée avec une coche, un nouvel appui la désélectionne. Ce filtre se combine avec la recherche et les favoris |
| Effacer la recherche | toucher la croix qui apparaît dans le champ de recherche dès qu'un texte est saisi |
| Nombre de favoris | le filtre affiche le nombre de favoris, par exemple « Favoris uniquement (2) » |
| Réinitialiser | dès qu'un filtre est actif (compétence cochée, recherche saisie ou favoris uniquement), un bouton « Réinitialiser » apparaît à côté du titre « Projets ». Il remet l'affichage d'origine en un seul appui : recherche vidée, filtre favoris désactivé, compétences désélectionnées. Les favoris sont conservés |
| Message quand la liste est vide | un message explique pourquoi aucun projet n'est affiché (« Aucun projet ne correspond à « xyz » », « Aucun projet favori n'utilise Jetpack Compose »…) |
| Bouton « Contacter » | ouvre l'application de messagerie du téléphone avec l'adresse email du développeur déjà remplie comme destinataire |

Les données restent locales, écrites en Kotlin dans `data/DeveloperProfile.kt`. Chaque projet possède un identifiant `id` et une liste de technologies, ce qui permet de faire le lien avec les compétences du profil.

## États gérés par l'application

L'état principal de l'écran est regroupé dans `ProfileUiState` et géré par `ProfileViewModel` :

| État | Type | Rôle |
|---|---|---|
| `profile` | `DeveloperProfile` | les données du développeur (nom, rôle, compétences, projets, contact) |
| `searchQuery` | `String` | le texte saisi dans le champ de recherche |
| `showOnlyFavorites` | `Boolean` | le filtre « favoris uniquement » activé ou non |
| `favoriteProjectIds` | `Set<Int>` | les identifiants des projets favoris |
| `selectedTechnologies` | `Set<String>` | les compétences sélectionnées pour filtrer les projets (vide si aucune) |
| `projects` | `List<Project>` | la liste des projets réellement affichés après recherche et filtre |

Le nombre de projets affichés est déduit de `projects.size`, et le nombre de favoris de `favoriteProjectIds.size` : ces valeurs ne sont pas stockées une deuxième fois, elles sont calculées à partir de l'état.

## État local

> Quel état avez-vous conservé directement dans un composable et pourquoi ?

L'état `isExpanded` de `ContactSection` est conservé localement avec `rememberSaveable { mutableStateOf(false) }`. Il indique si les informations de contact (email, localisation, disponibilité) sont affichées ou masquées.

Cet état reste dans le composable parce qu'il ne concerne que l'affichage de cette zone : aucune autre partie de l'écran n'en a besoin, et il ne change pas les données de l'application. Le placer dans le ViewModel compliquerait le code sans rien apporter. `rememberSaveable` permet en plus de garder l'état lors d'une rotation de l'écran.

## State Hoisting

> Pourquoi votre composable d'écran principal peut-il être considéré comme stateless ?

`ProfileScreen` ne stocke aucun état principal. Il reçoit toutes les valeurs à afficher en paramètres (`profile`, `projects`, `searchQuery`, `showOnlyFavorites`, `favoriteProjectIds`, `selectedTechnologies`) et toutes les actions sous forme de callbacks (`onSearchQueryChange`, `onToggleFavoriteFilter`, `onFavoriteClick`, `onTechnologyClick`, `onResetFilters`, `onContactClick`).

Quand l'utilisateur tape une recherche ou clique sur une étoile, l'écran ne modifie rien lui-même : il appelle le callback reçu. L'état est « remonté » vers le ViewModel. Grâce à cela, l'écran peut être affiché dans les previews avec n'importe quel état, sans ViewModel.

## ViewModel

> Quel est le rôle de votre ViewModel dans cette application ?

`ProfileViewModel` est le propriétaire de l'état principal de l'écran. Il :

- garde l'état dans un `MutableStateFlow<ProfileUiState>` privé ;
- expose une version publique en lecture seule, `uiState: StateFlow<ProfileUiState>` ;
- reçoit les événements de l'interface : `onSearchQueryChange`, `onToggleFavoriteFilter`, `onFavoriteClick`, `onTechnologyClick` et `onResetFilters` ;
- calcule à chaque changement la nouvelle liste de projets affichés avec `filterProjects`.

`onResetFilters` remet la recherche, le filtre favoris et les compétences sélectionnées à zéro, mais conserve les favoris : ce sont des choix de l'utilisateur, pas des filtres.

Il ne dépend d'aucun composant Compose de l'interface, et il survit aux changements de configuration comme la rotation de l'écran.

L'ouverture de l'application de messagerie n'est pas dans le ViewModel : elle a besoin du `Context` Android, qui appartient à l'interface. C'est donc `ProfileContainer` qui la déclenche, et l'écran se contente d'appeler `onContactClick`.

## StateFlow

> Comment l'interface est-elle informée lorsqu'un état change ?

Le ViewModel publie l'état dans un `StateFlow`. Dans `ProfileContainer`, l'appel `viewModel.uiState.collectAsState()` transforme ce flux en état Compose. Quand le ViewModel publie un nouvel état avec `_uiState.update { ... }`, le `StateFlow` émet la nouvelle valeur, `collectAsState` la reçoit, et Compose recompose automatiquement les parties de l'écran qui utilisent cette valeur. L'interface n'a donc jamais besoin d'aller chercher l'état elle-même : elle est prévenue à chaque changement.

```
ProfileViewModel  --publie un état-->  ProfileContainer  --collecte l'état-->  ProfileScreen
ProfileScreen     --événement (callback)-->  ProfileViewModel  --met à jour l'état-->  ...
```

## Organisation du code

| Élément | Fichier | Rôle |
|---|---|---|
| `Project`, `DeveloperProfile`, `enesProfile` | `data/DeveloperProfile.kt` | les modèles de données et les données locales |
| `ProfileUiState` | `ui/ProfileUiState.kt` | la classe qui regroupe l'état de l'écran |
| `filterProjects` | `ui/ProfileUiState.kt` | la fonction qui applique la recherche et le filtre favoris |
| `ProfileViewModel` | `ui/ProfileViewModel.kt` | il gère l'état principal et les actions de l'utilisateur |
| `ProfileContainer` | `ui/ProfileContainer.kt` | il récupère le ViewModel, collecte le `StateFlow`, transmet valeurs et callbacks à l'écran, et ouvre la messagerie pour « Contacter » |
| `ProfileScreen` | `ui/ProfileScreen.kt` | l'écran principal stateless |
| `ProfileHeader`, `AboutCard`, `SectionTitle` | `ui/components/ProfileHeader.kt` | l'en-tête avec l'avatar et le badge, la présentation et les titres de sections |
| `SkillRow`, `SkillChip` | `ui/components/SkillComponents.kt` | la liste horizontale des compétences, qui servent aussi de filtre par technologie |
| `ProjectSearchBar` | `ui/components/ProjectComponents.kt` | le champ de recherche avec sa croix pour l'effacer |
| `ProjectFilterRow` | `ui/components/ProjectComponents.kt` | le nombre de projets affichés et le filtre « Favoris uniquement » avec le nombre de favoris |
| `ProjectsHeader` | `ui/components/ProjectComponents.kt` | le titre « Projets » avec le bouton « Réinitialiser », affiché seulement quand un filtre est actif |
| `EmptyProjectsMessage` | `ui/components/ProjectComponents.kt` | le message affiché quand la liste est vide |
| `ProjectCard`, `FavoriteButton` | `ui/components/ProjectComponents.kt` | la carte d'un projet et son étoile favori |
| `ContactSection`, `ContactButton` | `ui/components/ContactComponents.kt` | la zone de contact avec son état local afficher / masquer, et le bouton « Contacter » |
| `MainActivity` | `MainActivity.kt` | elle applique le thème et affiche `ProfileContainer` |

### Previews

Les previews utilisent directement `ProfileScreen`, sans ViewModel :

- `ProfileScreenDefaultPreview` : recherche vide, tous les projets affichés, aucun favori (thème clair) ;
- `ProfileScreenFilteredPreview` : recherche « Kotlin », filtre favoris activé, plusieurs projets favoris (thème sombre) ;
- `ProfileScreenNoResultPreview` : compétence « Jetpack Compose » sélectionnée et filtre favoris activé, sans aucun résultat, pour montrer le message de liste vide et le bouton « Réinitialiser » ;
- `ProjectCardPreview` : une carte de projet marquée comme favorite.

## Captures d'écran

| Recherche vide, aucun favori | Compétence et favoris sans résultat |
|---|---|
| ![Recherche vide](screenshots/interactif-defaut.png) | ![Aucun résultat](screenshots/interactif-sans-resultat.png) |

Carte d'un projet marqué comme favori :

![Carte favori](screenshots/interactif-carte-favori.png)
