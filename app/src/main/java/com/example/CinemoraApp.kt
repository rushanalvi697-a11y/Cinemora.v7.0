package com.example

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.example.data.CinemoraRepository
import com.example.data.local.CinemoraDatabase
import com.example.data.local.UserPreferencesStore

class CinemoraApp : Application(), ImageLoaderFactory {

    val database: CinemoraDatabase by lazy { CinemoraDatabase.getInstance(this) }
    val preferencesStore: UserPreferencesStore by lazy { UserPreferencesStore(this) }
    val repository: CinemoraRepository by lazy {
        CinemoraRepository(database.cinemoraDao(), preferencesStore)
    }

    /**
     * Tuned for low-RAM devices like Samsung Galaxy A13 (Android 14):
     * Caps memory cache at 15% and disk cache at 40MB with RGB_565 friendly decoding.
     */
    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .memoryCache {
                MemoryCache.Builder(this)
                    .maxSizePercent(0.15)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(cacheDir.resolve("cinemora_image_cache"))
                    .maxSizeBytes(40L * 1024L * 1024L)
                    .build()
            }
            .crossfade(200)
            .respectCacheHeaders(false)
            .build()
    }
}
