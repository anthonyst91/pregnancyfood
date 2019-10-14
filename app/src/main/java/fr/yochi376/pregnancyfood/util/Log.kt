package fr.yochi376.pregnancyfood.util

object Log {

    fun v(tag: String, message: String, throwable: Throwable? = null) =
        if (throwable == null) android.util.Log.v(tag, message)
        else android.util.Log.v(tag, message, throwable)

    fun d(tag: String, message: String, throwable: Throwable? = null) =
        if (throwable == null) android.util.Log.d(tag, message)
        else android.util.Log.d(tag, message, throwable)

    fun i(tag: String, message: String, throwable: Throwable? = null) =
        if (throwable == null) android.util.Log.i(tag, message)
        else android.util.Log.i(tag, message, throwable)

    fun w(tag: String, message: String, throwable: Throwable? = null) =
        if (throwable == null) android.util.Log.w(tag, message)
        else android.util.Log.w(tag, message, throwable)

    fun e(tag: String, message: String, throwable: Throwable? = null) =
        if (throwable == null) android.util.Log.e(tag, message)
        else android.util.Log.e(tag, message, throwable)

}