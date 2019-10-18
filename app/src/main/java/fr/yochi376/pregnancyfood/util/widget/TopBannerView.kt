package fr.yochi376.pregnancyfood.util.widget

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat
import fr.yochi376.pregnancyfood.R

class TopBannerView @JvmOverloads constructor(context: Context,
                                              attrs: AttributeSet? = null,
                                              defStyleAttr: Int = 0) :
        View(context, attrs, defStyleAttr) {

    ////////////////////////////////////////////
    // Attributes //////////////////////////////
    ////////////////////////////////////////////

    private val frontColor: Int by lazy {
        val a = context.obtainStyledAttributes(attrs,
                R.styleable.TopBannerView, defStyleAttr, 0)
        val res = a.getResourceId(R.styleable.TopBannerView_topFrontColor, R.color.colorPrimary)
        a.recycle()

        ContextCompat.getColor(context, res)
    }

    private val backColor: Int by lazy {
        val a = context.obtainStyledAttributes(attrs,
                R.styleable.TopBannerView, defStyleAttr, 0)
        val res = a.getResourceId(R.styleable.TopBannerView_topBackColor, android.R.color.white)
        a.recycle()

        ContextCompat.getColor(context, res)
    }

    private lateinit var frontPaint: Paint
    private lateinit var backPaint: Paint

    private val rect: RectF by lazy {
        RectF(-0.25f*width.toFloat(), 0f, 1.25f*width.toFloat(), 3*height.toFloat())
    }

    ////////////////////////////////////////////
    // Constructors ////////////////////////////
    ////////////////////////////////////////////

    init {
        initPaint()
    }

    private fun initPaint() {
        frontPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        frontPaint.color = frontColor

        backPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        backPaint.color = backColor
    }

    ////////////////////////////////////////////
    // Implementation //////////////////////////
    ////////////////////////////////////////////

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (width > 0 && height > 0) {
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), frontPaint)

            canvas.drawOval(rect, backPaint)
        }
    }

}