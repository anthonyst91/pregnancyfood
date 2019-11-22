package fr.yochi376.pregnancyfood.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import fr.yochi376.pregnancyfood.core.database.dao.FoodDao
import fr.yochi376.pregnancyfood.core.model.FoodModel
import java.util.*

@Database(
    entities = [FoodModel::class],
    version = FoodDatabase.DATABASE_VERSION,
    exportSchema = false)
abstract class FoodDatabase internal constructor(): RoomDatabase() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val ASSETS_DATABASE_PATH = "database/food_db.v%d.sqlite"

        const val DATABASE_NAME = "food_database"
        const val DATABASE_VERSION = 2

        private var instance: FoodDatabase? = null

        @Synchronized
        fun getInstance(context: Context): FoodDatabase {
            if (instance == null) {
                val databasePath = String.format(Locale.getDefault(),
                    ASSETS_DATABASE_PATH, DATABASE_VERSION)

                instance = Room
                    .databaseBuilder(context, FoodDatabase::class.java, DATABASE_NAME)
                    .createFromAsset(databasePath)
                    .fallbackToDestructiveMigration()
                    .build()
            }
            return instance!!
        }

    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    abstract fun foodDao(): FoodDao

}