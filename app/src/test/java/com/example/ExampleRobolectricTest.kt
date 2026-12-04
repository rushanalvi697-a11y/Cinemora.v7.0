package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.CatalogProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `app name matches CINEMORA`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("CINEMORA", appName)
    }

    @Test
    fun `bilingual hindi and english search returns matching titles`() {
        val hindiAnimeResults = CatalogProvider.search("एनिमे")
        assertTrue(hindiAnimeResults.isNotEmpty())

        val kdramaResults = CatalogProvider.search("K-Drama")
        assertTrue(kdramaResults.isNotEmpty())

        val bollywoodResults = CatalogProvider.search("Bollywood")
        assertTrue(bollywoodResults.isNotEmpty())
    }

    @Test
    fun `all category filters return valid content`() {
        assertTrue(CatalogProvider.filterMovies("Bollywood").isNotEmpty())
        assertTrue(CatalogProvider.filterMovies("Hollywood Hindi Dubbed").isNotEmpty())
        assertTrue(CatalogProvider.filterMovies("South Indian Hindi Dubbed").isNotEmpty())
        assertTrue(CatalogProvider.filterSeriesAndKdramas("Hindi Web Series").isNotEmpty())
        assertTrue(CatalogProvider.filterSeriesAndKdramas("K-Dramas").isNotEmpty())
        assertTrue(CatalogProvider.filterAnime("Hindi Dubbed Anime").isNotEmpty())
    }
}
