package fr.yochi376.pregnancyfood.core.database

import android.content.Context
import fr.yochi376.pregnancyfood.util.Log
import java.io.FileOutputStream
import java.io.IOException
import java.util.*

class AssetsDatabaseParser(val context: Context) {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "AssetsDatabaseParser"

        private const val ASSETS_DATABASE_PATH = "database"

        private const val ASSETS_DATABASE_NAME = "food_db.v%d.sqlite"

        private const val ASSETS_DATABASE_VERSION = 1

    }

    ////////////////////////////////////////////
    // Business Methods ////////////////////////
    ////////////////////////////////////////////

    @Synchronized
    fun copyAttachedDatabase() {
        Log.v(TAG, "copyAttachedDatabase.called")

        val roomDatabasePath = context.getDatabasePath(FoodDatabase.DATABASE_NAME)

        // If the database already exists, return
        if (roomDatabasePath.exists()) return //TODO check if new version available

        Log.i(TAG, "copyAttachedDatabase.db does not exist, copy it")

        // Make sure we have a path to the file
        roomDatabasePath.parentFile?.mkdirs()

        // Try to copy database file
        try {
            val assetDatabaseName = String.format(Locale.getDefault(),
                ASSETS_DATABASE_NAME, ASSETS_DATABASE_VERSION)
            //TODO check if needed (new version available)

            val inputStream = context.assets.open("$ASSETS_DATABASE_PATH/$assetDatabaseName")
            val output = FileOutputStream(roomDatabasePath)

            val buffer = ByteArray(8192)

            var length = inputStream.read(buffer, 0, 8192)
            while (length > 0) {
                output.write(buffer, 0, length)
                length = inputStream.read(buffer, 0, 8192)
            }

            output.flush()
            output.close()
            inputStream.close()

            Log.i(TAG, "copyAttachedDatabase.copy done")

        } catch (e: IOException) {
            Log.e(TAG, "copyAttachedDatabase.can't copy file", e)
        }
    }


}