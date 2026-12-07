package com.example.recipebook

import android.app.Application
import com.example.recipebook.di.AppContainer

class RecipeBookApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()

        container = AppContainer(this)
    }
}