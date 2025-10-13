package com.max77.skeleton.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.max77.feature.tracker_details.ui.TrackerDetailsScreen
import com.max77.feature.tracker_details.ui.TrackerDetailsViewModel
import com.max77.skeleton.feature.tracker_list.ui.TrackerListScreen
import com.max77.skeleton.feature.tracker_list.ui.TrackerListViewModel
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf

@Composable
fun NavigationScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    val provider = koinInject<NavControllerProvider>()
    provider.navController = navController

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Routes.TrackerList
    ) {
        composable<Routes.TrackerList> {
            val viewModel = koinInject<TrackerListViewModel>()
            TrackerListScreen(viewModel)
        }
        composable<Routes.TrackerDetails> { backStackEntry ->
            val details: Routes.TrackerDetails = backStackEntry.toRoute()
            val viewModel =
                koinInject<TrackerDetailsViewModel> { parametersOf(details.trackerId) }
            TrackerDetailsScreen(viewModel)
        }
    }
}