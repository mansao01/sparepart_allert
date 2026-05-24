package com.mansao.sparepartallert.utils

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.navigation.NavHostController

val NavHostController.canGoBack:Boolean
    get() = (this.currentBackStackEntry as? LifecycleOwner)?.lifecycle?.currentState == Lifecycle.State.RESUMED