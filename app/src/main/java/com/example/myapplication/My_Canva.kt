package com.example.myapplication

import android.content.Context
import android.graphics.* //paint, path and canvas from here
import android.util.AttributeSet
import android.view.MotionEvent //to detect motion
import android.view.View

class MyCanvas(context: Context, attrs: AttributeSet) : View(context, attrs)
{
    private var drawPath = Path() //instancing objects of paint and path.
    private var drawPaint = Paint() //here parenthesis is for calling constructors, path() and paint() aren't functions

    init //initializer block
    {
        setupDrawing()
    }

    private fun setupDrawing() //for the brush properties
    {
        drawPaint.color = Color.BLACK
        drawPaint.isAntiAlias = true
        drawPaint.strokeWidth = 20f
        drawPaint.style = Paint.Style.STROKE
        drawPaint.strokeJoin = Paint.Join.ROUND
        drawPaint.strokeCap = Paint.Cap.ROUND
    }
    fun changeColor(newColor:Int)
    {
        drawPaint.color = newColor

    }

    override fun onDraw(canvas: Canvas)  //to draw using path and paint on the canvas
    {
        canvas.drawPath(drawPath, drawPaint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean //detects the changes on the screen
    {
        val touchX = event.x
        val touchY = event.y

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                drawPath.moveTo(touchX, touchY)
            }
            MotionEvent.ACTION_MOVE -> {
                drawPath.lineTo(touchX, touchY)
            }
        }
        invalidate() // to redraw the canvas
        return true
    }
}