package com.example.wallpaper

import android.app.Service
import android.app.WallpaperManager
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Handler
import android.os.IBinder
import android.os.Looper

class WallpaperChangerService : Service() {

    private val handler = Handler(Looper.getMainLooper())

    // картинки, которые крутим по кругу
    private val wallpapers = listOf(
        R.drawable.wallpaper1,
        R.drawable.wallpaper2,
        R.drawable.wallpaper3
    )

    private var currentIndex = 0

    private val changeRunnable = object : Runnable {
        override fun run() {
            changeWallpaperOnce()
            // повтор через 10 секунд
            handler.postDelayed(this, 10_000L)
        }
    }

    override fun onCreate() {
        super.onCreate()
        // тут ничего не запускаем
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // каждый запуск сервиса перезапускает цикл
        handler.removeCallbacks(changeRunnable)
        handler.post(changeRunnable)
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(changeRunnable)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun changeWallpaperOnce() {
        if (wallpapers.isEmpty()) return

        val resId = wallpapers[currentIndex]

        try {
            val bitmap = BitmapFactory.decodeResource(resources, resId)
            val wm = WallpaperManager.getInstance(this)
            wm.setBitmap(bitmap)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        currentIndex = (currentIndex + 1) % wallpapers.size
    }
}
