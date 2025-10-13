package com.max77.skeleton.navigation

class TrackerListNavigatorImpl(private val provider: NavControllerProvider) :
    TrackerListNavigator {
    override fun navigateToTrackerList() {
        provider.navController?.navigate(Routes.TrackerList)
    }
}