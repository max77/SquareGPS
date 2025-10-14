package com.max77.skeleton.navigation.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.max77.feature.tracker_details.ui.TrackerDetailsScreen
import com.max77.skeleton.feature.tracker_list.ui.TrackerListScreen
import com.max77.skeleton.feature.tracker_map.ui.TrackerMapScreen
import com.max77.skeleton.navigation.Routes
import org.koin.androidx.compose.koinViewModel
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
        composable<Routes.TrackerList> { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Routes.TrackerList)
            }
            TrackerListScreen(
                koinViewModel(
                    viewModelStoreOwner = parentEntry, // Preventing viewmodel re-creation on return to root
                )
            )
        }

        composable<Routes.TrackerDetails> { backStackEntry ->
            val details: Routes.TrackerDetails = backStackEntry.toRoute()

            TrackerDetailsScreen(
                koinViewModel(parameters = { parametersOf(details.trackerId) })
            )
        }

        composable<Routes.TrackerMap> {
            TrackerMapScreen(koinViewModel())
        }
    }
}