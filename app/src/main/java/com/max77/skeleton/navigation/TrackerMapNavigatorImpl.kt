package com.max77.skeleton.navigation

import com.max77.skeleton.navigation.common.NavControllerProvider

class TrackerMapNavigatorImpl(private val provider: NavControllerProvider) :
    TrackerMapNavigator {
    override fun navigateToTrackerMap() {
        provider.navController?.navigate(Routes.TrackerMap)
    }
}