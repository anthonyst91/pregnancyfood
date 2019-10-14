package fr.yochi376.pregnancyfood.core.database

import android.content.Context
import androidx.room.*
import androidx.sqlite.db.SupportSQLiteOpenHelper
import fr.yochi376.pregnancyfood.core.model.FoodModel

@Database(
    entities = [FoodModel::class],
    version = FoodDatabase.DATABASE_VERSION,
    exportSchema = false)
abstract class FoodDatabase internal constructor(): RoomDatabase() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        const val DATABASE_NAME = "food_database"

        const val DATABASE_VERSION = 1

        private var instance: FoodDatabase? = null

        @Synchronized
        fun getInstance(context: Context): FoodDatabase {
            if (instance == null) {
                // Copy the database file if needed
                AssetsDatabaseParser(context).copyAttachedDatabase()

                instance = Room
                    .databaseBuilder(context, FoodDatabase::class.java, DATABASE_NAME)
                    .build()
            }
            return instance!!
        }

    }

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun createOpenHelper(config: DatabaseConfiguration?): SupportSQLiteOpenHelper {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun clearAllTables() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

}