package com.max77.skeleton.navigation

import com.max77.skeleton.navigation.common.NavControllerProvider

class TrackerDetailsNavigatorImpl(private val provider: NavControllerProvider) :
    TrackerDetailsNavigator {
    override fun navigateToTrackerDetails(trackerId: String) {
        provider.navController?.navigate(Routes.TrackerDetails(trackerId))
    }
}