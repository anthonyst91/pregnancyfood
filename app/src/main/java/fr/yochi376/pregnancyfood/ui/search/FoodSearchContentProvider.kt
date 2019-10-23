package fr.yochi376.pregnancyfood.ui.search

import android.app.SearchManager
import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import fr.yochi376.pregnancyfood.PFApplication
import fr.yochi376.pregnancyfood.util.Log
import fr.yochi376.pregnancyfood.util.SearchUtils
import java.util.*

class FoodSearchContentProvider: ContentProvider() {

    ////////////////////////////////////////////
    // Constants ///////////////////////////////
    ////////////////////////////////////////////

    companion object {

        private const val TAG = "FoodSearchCP"

        private const val AUTHORITY = "fr.yochi376.pregnancyfood.search"
        private const val PATH = "foods/"

        private const val FOODS_URI_PATH = "$PATH${SearchManager.SUGGEST_URI_PATH_QUERY}/*"
        private const val SEARCH_SUGGESTION_CODE = 1

        private val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).also {
            it.addURI(AUTHORITY, FOODS_URI_PATH, SEARCH_SUGGESTION_CODE)
        }

        private val matrixCursorColumns = arrayOf(
            "_id",
            SearchManager.SUGGEST_COLUMN_TEXT_1,
            SearchManager.SUGGEST_COLUMN_TEXT_2,
            SearchManager.SUGGEST_COLUMN_ICON_1,
            SearchManager.SUGGEST_COLUMN_ICON_2,
            SearchManager.SUGGEST_COLUMN_INTENT_DATA
        )

    }

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val foodRepository by lazy {
        PFApplication.getFoodRepository()
    }

    ////////////////////////////////////////////
    // Lifecycle ///////////////////////////////
    ////////////////////////////////////////////

    override fun onCreate(): Boolean = true

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun query(uri: Uri,
                       projection: Array<out String>?,
                       selection: String?,
                       selectionArgs: Array<out String>?,
                       sortOrder: String?): Cursor? {
        return when (uriMatcher.match(uri)) {
            SEARCH_SUGGESTION_CODE -> {
                Log.i(TAG, "query.code: SEARCH_SUGGESTION_CODE")
                val query = uri.lastPathSegment?.toLowerCase(Locale.getDefault())
                getSearchResultsCursor(query)
            }
            else -> {
                Log.i(TAG, "query.code: UNKNOWN")
                null
            }
        }
    }

    override fun insert(uri: Uri,
                        contentValues: ContentValues?): Uri? = null

    override fun update(uri: Uri,
                        contentValues: ContentValues?,
                        s: String?, strings
                        : Array<out String>?): Int = 0

    override fun delete(uri: Uri,
                        s: String?,
                        strings: Array<out String>?): Int = 0

    override fun getType(uri: Uri): String? = null

    ////////////////////////////////////////////
    // Private Methods /////////////////////////
    ////////////////////////////////////////////

    private fun getSearchResultsCursor(_searchedString: String?): MatrixCursor {
        Log.d(TAG, "getSearchResultsCursor: $_searchedString")

        val searchResults = MatrixCursor(matrixCursorColumns)
        val row = arrayOfNulls<Any>(matrixCursorColumns.size)
        var counterId = 0

        _searchedString?.let {
            val searchedString = SearchUtils.filterSpecialChars(_searchedString)

            val foods = foodRepository.getAllFoodsContaining(searchedString)
            Log.d(TAG, "getSearchResultsCursor.found foods: ${foods.size}")

            foods.forEach { food ->
                Log.v(TAG, "append: $food")

                row[0] = (counterId++).toString()
                row[1] = food.getFoodName(context!!)
                row[2] = context!!.getString(food.getFoodSubgroup().nameRes)
                row[3] = food.getFoodGroup().icon1Res
                row[4] = food.getFoodStatus().iconRes
                row[5] = food.foodId

                searchResults.addRow(row)
            }
        }
        return searchResults
    }

}