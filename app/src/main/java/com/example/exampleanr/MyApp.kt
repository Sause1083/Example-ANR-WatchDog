package com.example.exampleanr

import android.app.Activity
import android.app.Application
import android.os.Bundle
import android.util.Log
import com.github.anrwatchdog.ANRWatchDog

class MyApp : Application() {
    private var currentActivity: String? = null

    override fun onCreate() {
        super.onCreate()
        registerActivityLifecycleCallbacks(object : ActivityLifecycleCallbacks {
            override fun onActivityResumed(activity: Activity) {
                currentActivity = activity.localClassName
            }
            override fun onActivityPaused(activity: Activity) {}
            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
            override fun onActivityStarted(activity: Activity) {}
            override fun onActivityStopped(activity: Activity) {}
            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}
            override fun onActivityDestroyed(activity: Activity) {}
        })

        ANRWatchDog()
            .setANRListener { error ->
                Log.e(
                    "ANR-WatchDog",
                    "ANR detectado en Activity: $currentActivity",
                    error
                )
            }.start()

    }



}