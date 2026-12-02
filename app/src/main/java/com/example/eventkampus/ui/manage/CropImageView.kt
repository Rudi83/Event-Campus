package com.example.eventkampus.ui.manage

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.math.max
import kotlin.math.min

/**
 * Custom View untuk crop gambar secara manual.
 * Menampilkan gambar penuh dengan overlay gelap di luar area crop.
 * Pengguna bisa geser area crop dan resize dengan sudut-sudut handle.
 */
class CropImageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    // Bitmap sumber
    private var sourceBitmap: Bitmap? = null

    // Matrix untuk menampilkan bitmap di dalam view (fit center)
    private val imageMatrix = Matrix()
    private val imageMatrixInverse = Matrix()

    // Rect area crop dalam koordinat VIEW
    private val cropRect = RectF()

    // Rect area gambar yang terlihat di view
    private val imageRect = RectF()

    // Aspect ratio target (default 16:9)
    private var aspectRatioX = 16f
    private var aspectRatioY = 9f

    // Paint
    private val overlayPaint = Paint().apply {
        color = Color.parseColor("#99000000")
        style = Paint.Style.FILL
    }
    private val borderPaint = Paint().apply {
        color = Color.WHITE
        style = Paint.Style.STROKE
        strokeWidth = 2f
        isAntiAlias = true
    }
    private val handlePaint = Paint().apply {
        color = Color.WHITE
        style = Paint.Style.FILL
        isAntiAlias = true
    }
    private val gridPaint = Paint().apply {
        color = Color.parseColor("#66FFFFFF")
        style = Paint.Style.STROKE
        strokeWidth = 1f
    }

    // Touch state
    private enum class DragMode { NONE, MOVE, RESIZE_TL, RESIZE_TR, RESIZE_BL, RESIZE_BR }
    private var dragMode = DragMode.NONE
    private var lastTouchX = 0f
    private var lastTouchY = 0f
    private val HANDLE_RADIUS = 24f
    private val TOUCH_SLOP = 40f

    fun setBitmap(bitmap: Bitmap) {
        sourceBitmap = bitmap
        requestLayout()
        invalidate()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        if (w > 0 && h > 0) {
            setupImageMatrix(w, h)
            initCropRect(w, h)
        }
    }

    private fun setupImageMatrix(viewW: Int, viewH: Int) {
        val bmp = sourceBitmap ?: return
        val bmpW = bmp.width.toFloat()
        val bmpH = bmp.height.toFloat()

        val scaleX = viewW / bmpW
        val scaleY = viewH / bmpH
        val scale = min(scaleX, scaleY)

        val scaledW = bmpW * scale
        val scaledH = bmpH * scale
        val dx = (viewW - scaledW) / 2f
        val dy = (viewH - scaledH) / 2f

        imageMatrix.reset()
        imageMatrix.setScale(scale, scale)
        imageMatrix.postTranslate(dx, dy)
        imageMatrix.invert(imageMatrixInverse)

        imageRect.set(dx, dy, dx + scaledW, dy + scaledH)
    }

    private fun initCropRect(viewW: Int, viewH: Int) {
        // Hitung ukuran crop awal dengan aspect ratio di tengah view
        val maxW = imageRect.width() * 0.9f
        val maxH = imageRect.height() * 0.9f

        var cropW = maxW
        var cropH = cropW * aspectRatioY / aspectRatioX
        if (cropH > maxH) {
            cropH = maxH
            cropW = cropH * aspectRatioX / aspectRatioY
        }

        val cx = viewW / 2f
        val cy = viewH / 2f
        cropRect.set(cx - cropW / 2f, cy - cropH / 2f, cx + cropW / 2f, cy + cropH / 2f)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val bmp = sourceBitmap ?: return

        // Gambar bitmap
        canvas.drawBitmap(bmp, imageMatrix, null)

        // Overlay gelap di luar crop
        canvas.save()
        canvas.clipRect(cropRect, Region.Op.DIFFERENCE)
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), overlayPaint)
        canvas.restore()

        // Grid 3x3 di dalam crop
        val thirdW = cropRect.width() / 3f
        val thirdH = cropRect.height() / 3f
        for (i in 1..2) {
            canvas.drawLine(cropRect.left + thirdW * i, cropRect.top,
                cropRect.left + thirdW * i, cropRect.bottom, gridPaint)
            canvas.drawLine(cropRect.left, cropRect.top + thirdH * i,
                cropRect.right, cropRect.top + thirdH * i, gridPaint)
        }

        // Border crop
        canvas.drawRect(cropRect, borderPaint)

        // Corner handles
        val r = HANDLE_RADIUS
        canvas.drawCircle(cropRect.left, cropRect.top, r, handlePaint)
        canvas.drawCircle(cropRect.right, cropRect.top, r, handlePaint)
        canvas.drawCircle(cropRect.left, cropRect.bottom, r, handlePaint)
        canvas.drawCircle(cropRect.right, cropRect.bottom, r, handlePaint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                dragMode = detectDragMode(event.x, event.y)
                lastTouchX = event.x
                lastTouchY = event.y
                return dragMode != DragMode.NONE
            }
            MotionEvent.ACTION_MOVE -> {
                val dx = event.x - lastTouchX
                val dy = event.y - lastTouchY
                handleDrag(dx, dy)
                lastTouchX = event.x
                lastTouchY = event.y
                invalidate()
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                dragMode = DragMode.NONE
            }
        }
        return true
    }

    private fun detectDragMode(x: Float, y: Float): DragMode {
        val slop = TOUCH_SLOP
        return when {
            dist(x, y, cropRect.left, cropRect.top) < slop     -> DragMode.RESIZE_TL
            dist(x, y, cropRect.right, cropRect.top) < slop    -> DragMode.RESIZE_TR
            dist(x, y, cropRect.left, cropRect.bottom) < slop  -> DragMode.RESIZE_BL
            dist(x, y, cropRect.right, cropRect.bottom) < slop -> DragMode.RESIZE_BR
            cropRect.contains(x, y)                            -> DragMode.MOVE
            else                                                -> DragMode.NONE
        }
    }

    private fun handleDrag(dx: Float, dy: Float) {
        val minSize = 100f
        val ratio = aspectRatioX / aspectRatioY

        when (dragMode) {
            DragMode.MOVE -> {
                val newLeft  = cropRect.left + dx
                val newTop   = cropRect.top + dy
                val newRight = cropRect.right + dx
                val newBottom= cropRect.bottom + dy
                if (newLeft >= imageRect.left && newRight <= imageRect.right &&
                    newTop >= imageRect.top && newBottom <= imageRect.bottom) {
                    cropRect.offset(dx, dy)
                }
            }
            DragMode.RESIZE_TL -> {
                var newLeft = max(imageRect.left, cropRect.left + dx)
                val newW = cropRect.right - newLeft
                if (newW < minSize) newLeft = cropRect.right - minSize
                val newH = newW / ratio
                val newTop = cropRect.bottom - newH
                if (newTop >= imageRect.top) {
                    cropRect.left = newLeft
                    cropRect.top = newTop
                }
            }
            DragMode.RESIZE_TR -> {
                var newRight = min(imageRect.right, cropRect.right + dx)
                val newW = newRight - cropRect.left
                if (newW < minSize) newRight = cropRect.left + minSize
                val newH = newW / ratio
                val newTop = cropRect.bottom - newH
                if (newTop >= imageRect.top) {
                    cropRect.right = newRight
                    cropRect.top = newTop
                }
            }
            DragMode.RESIZE_BL -> {
                var newLeft = max(imageRect.left, cropRect.left + dx)
                val newW = cropRect.right - newLeft
                if (newW < minSize) newLeft = cropRect.right - minSize
                val newH = newW / ratio
                val newBottom = cropRect.top + newH
                if (newBottom <= imageRect.bottom) {
                    cropRect.left = newLeft
                    cropRect.bottom = newBottom
                }
            }
            DragMode.RESIZE_BR -> {
                var newRight = min(imageRect.right, cropRect.right + dx)
                val newW = newRight - cropRect.left
                if (newW < minSize) newRight = cropRect.left + minSize
                val newH = newW / ratio
                val newBottom = cropRect.top + newH
                if (newBottom <= imageRect.bottom) {
                    cropRect.right = newRight
                    cropRect.bottom = newBottom
                }
            }
            DragMode.NONE -> {}
        }
    }

    /**
     * Eksekusi crop dan kembalikan Bitmap hasil crop.
     */
    fun getCroppedBitmap(): Bitmap? {
        val bmp = sourceBitmap ?: return null

        // Konversi cropRect dari koordinat view ke koordinat bitmap
        val pts = floatArrayOf(
            cropRect.left, cropRect.top,
            cropRect.right, cropRect.bottom
        )
        imageMatrixInverse.mapPoints(pts)

        val bmpLeft   = max(0f, pts[0]).toInt()
        val bmpTop    = max(0f, pts[1]).toInt()
        val bmpRight  = min(bmp.width.toFloat(), pts[2]).toInt()
        val bmpBottom = min(bmp.height.toFloat(), pts[3]).toInt()

        val cropW = bmpRight - bmpLeft
        val cropH = bmpBottom - bmpTop
        if (cropW <= 0 || cropH <= 0) return null

        return try {
            val cropped = Bitmap.createBitmap(bmp, bmpLeft, bmpTop, cropW, cropH)
            // Scale ke output size 1280x720
            Bitmap.createScaledBitmap(cropped, 1280, 720, true)
        } catch (e: Exception) {
            null
        }
    }

    private fun dist(x1: Float, y1: Float, x2: Float, y2: Float): Float {
        val dx = x1 - x2
        val dy = y1 - y2
        return kotlin.math.sqrt(dx * dx + dy * dy)
    }
}
