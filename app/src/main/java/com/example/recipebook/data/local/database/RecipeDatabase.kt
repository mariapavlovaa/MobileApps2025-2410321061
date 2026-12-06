package com.example.recipebook.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.recipebook.data.local.dao.CategoryDao
import com.example.recipebook.data.local.dao.RecipeDao
import com.example.recipebook.data.local.entity.Category
import com.example.recipebook.data.local.entity.Recipe

@Database(
    entities = [
        Recipe::class,
        Category::class
    ],
    version = 1,
    exportSchema = false
)
abstract class RecipeDatabase : RoomDatabase() {

    abstract fun recipeDao(): RecipeDao

    abstract fun categoryDao(): CategoryDao

    companion object {

        @Volatile
        private var INSTANCE: RecipeDatabase? = null

        fun getDatabase(context: Context): RecipeDatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RecipeDatabase::class.java,
                    "recipe_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}