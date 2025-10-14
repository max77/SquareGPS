package com.max77.skeleton.navigation

import com.max77.skeleton.navigation.common.NavControllerProvider

class TrackerListNavigatorImpl(private val provider: NavControllerProvider) :
    TrackerListNavigator {
    override fun navigateToTrackerList() {
        provider.navController?.navigate(Routes.TrackerList)
    }
}