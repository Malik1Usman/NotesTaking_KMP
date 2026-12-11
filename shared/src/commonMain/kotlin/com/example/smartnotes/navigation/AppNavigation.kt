package com.example.smartnotes.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartnotes.core.platform.rememberShareAction
import com.example.smartnotes.core.state.NotesViewModel
import com.example.smartnotes.core.util.stripMarkup
import com.example.smartnotes.ui.screens.addedit.AddEditNoteScreen
import com.example.smartnotes.ui.screens.archive.ArchiveScreen
import com.example.smartnotes.ui.screens.detail.NoteDetailScreen
import com.example.smartnotes.ui.screens.favorites.FavoritesScreen
import com.example.smartnotes.ui.screens.home.HomeScreen
import com.example.smartnotes.ui.screens.search.SearchScreen
import com.example.smartnotes.ui.screens.settings.SettingsScreen

object Routes {
    const val HOME = "home"
    const val FAVORITES = "favorites"
    const val ARCHIVE = "archive"
    const val SETTINGS = "settings"
    const val SEARCH = "search"
    const val DETAIL = "detail"
    const val ADD_EDIT = "add_edit"

    /** Order must match the bottom navigation bar. */
    val tabs = listOf(HOME, FAVORITES, ARCHIVE, SETTINGS)
}

private fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(Routes.HOME) { inclusive = false }
        launchSingleTop = true
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val viewModel = viewModel { NotesViewModel() }
    val shareText = rememberShareAction()

    val onTabSelected: (Int) -> Unit = { index ->
        navController.navigateToTab(Routes.tabs[index])
    }

    val openDetail: (Int) -> Unit = { id ->
        viewModel.selectNote(id)
        navController.navigate(Routes.DETAIL)
    }

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        composable(Routes.HOME) {
            HomeScreen(
                pinnedNotes = viewModel.pinnedNotes,
                otherNotes = viewModel.otherNotes,
                onNoteClick = { openDetail(it.id) },
                onFavoriteClick = { viewModel.toggleFavorite(it.id) },
                onSearchClick = { navController.navigate(Routes.SEARCH) },
                onAddClick = {
                    viewModel.startNewNote()
                    navController.navigate(Routes.ADD_EDIT)
                },
                onProfileClick = { navController.navigateToTab(Routes.SETTINGS) },
                onTabSelected = onTabSelected
            )
        }

        composable(Routes.FAVORITES) {
            FavoritesScreen(
                notes = viewModel.favoriteNotes,
                onNoteClick = { openDetail(it.id) },
                onFavoriteClick = { viewModel.toggleFavorite(it.id) },
                onTabSelected = onTabSelected
            )
        }

        composable(Routes.ARCHIVE) {
            ArchiveScreen(
                notes = viewModel.archivedNotes,
                onRestore = { viewModel.restore(it.id) },
                onDelete = { viewModel.deletePermanently(it.id) },
                onTabSelected = onTabSelected
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                settings = viewModel.settings,
                onThemeModeChange = viewModel::setThemeMode,
                onDefaultColorChange = viewModel::setDefaultColor,
                onSortOrderChange = viewModel::setSortOrder,
                onDailyReminderChange = viewModel::setDailyReminder,
                onTabSelected = onTabSelected
            )
        }

        composable(Routes.SEARCH) {
            SearchScreen(
                recentSearches = viewModel.recentSearches,
                search = viewModel::search,
                onBack = { navController.popBackStack() },
                onSubmitQuery = viewModel::addRecentSearch,
                onRemoveRecent = viewModel::removeRecentSearch,
                onClearRecent = viewModel::clearRecentSearches,
                onNoteClick = { openDetail(it.id) },
                onFavoriteClick = { viewModel.toggleFavorite(it.id) }
            )
        }

        composable(Routes.DETAIL) {
            val note = viewModel.selectedNote
            if (note == null) {
                LaunchedEffect(Unit) { navController.popBackStack() }
            } else {
                NoteDetailScreen(
                    note = note,
                    onBack = { navController.popBackStack() },
                    onTogglePin = { viewModel.togglePin(note.id) },
                    onToggleFavorite = { viewModel.toggleFavorite(note.id) },
                    onShare = { shareText("${note.title}\n\n${stripMarkup(note.body)}") },
                    onArchive = {
                        viewModel.archive(note.id)
                        navController.popBackStack()
                    },
                    onEdit = {
                        viewModel.startEditing(note.id)
                        navController.navigate(Routes.ADD_EDIT)
                    },
                    onTabSelected = onTabSelected
                )
            }
        }

        composable(Routes.ADD_EDIT) {
            AddEditNoteScreen(
                note = viewModel.editingNote,
                defaultColorIndex = viewModel.settings.defaultColorIndex,
                onBack = { navController.popBackStack() },
                onSave = { category, title, body, colorIndex, isPinned, isFavorite ->
                    viewModel.saveNote(category, title, body, colorIndex, isPinned, isFavorite)
                    navController.popBackStack()
                }
            )
        }
    }
}
