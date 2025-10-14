package com.max77.skeleton.navigation.common

import androidx.navigation.NavController

class NavControllerProvider {
    var navController: NavController? = null
        set(value) {
            if (field != null) return
            field = value
        }
}
