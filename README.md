# Profil développeur interactif

## Description

Un petit portfolio Android en Jetpack Compose : une fiche de profil et une liste de projets.
On peut rechercher un projet (titre, description ou technologie), le mettre en favori, n'afficher que les favoris, et le nombre de projets affichés se met à jour (« 1 projet affiché », « 4 projets affichés »).

## États gérés par l'application

- texte de recherche (`searchQuery`)
- filtre « favoris uniquement » (`showOnlyFavorites`)
- identifiants des projets favoris (`favoriteProjectIds`)
- liste affichée (`visibleProjects`, calculée à partir des trois états ci-dessus)
- affichage des informations de contact (état local, voir ci-dessous)

## État local

`showContact` (afficher/masquer les informations de contact) est gardé dans `ProfileCard` avec `rememberSaveable`.
C'est un détail purement visuel : aucun autre composant ni le ViewModel n'en a besoin. `rememberSaveable` le conserve lors d'une rotation de l'écran.

## State Hoisting

`ProfileScreen` est stateless : il ne stocke rien. Il reçoit `uiState` en paramètre et des callbacks (`onSearchQueryChange`, `onToggleFavoriteFilter`, `onFavoriteClick`). Il ne décide pas comment l'état est stocké, ce qui permet aussi de l'afficher dans les previews avec n'importe quel état.

## ViewModel

`ProfileViewModel` détient l'état principal de l'écran et les actions qui le modifient (recherche, bascule du filtre, ajout/retrait d'un favori). Il ne dépend d'aucun composant Compose.

## StateFlow

Le ViewModel garde un `MutableStateFlow` privé et expose un `StateFlow` public en lecture seule. `ProfileContainer` le collecte avec `collectAsState()` : à chaque nouvel `ProfileUiState` publié, Compose recompose les composables qui lisent cet état. L'utilisateur agit → l'écran appelle un callback → le ViewModel met à jour le flux → l'interface se redessine.

## Organisation du code

- `ProfileViewModel` : état et actions.
- `ProfileUiState` : classe de l'état UI, avec `visibleProjects` (recherche + filtre).
- `Project` : modèle de données et projets locaux d'exemple.
- `ProfileContainer` : relie le ViewModel à Compose (collecte l'état, passe valeurs et callbacks).
- `ProfileScreen` : écran stateless, avec deux previews (état par défaut / recherche + favoris).
- `ProfileCard`, `ProjectCard`, `SkillTag`, … : composants réutilisables.

## Capture d'écran

![Capture de l'application](screenshots/tp-android-screen.png)
