package org.appamada.android.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class AppDatabaseTest {
    private lateinit var database: AppDatabase

    @Before
    fun createDatabase() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java,
        ).build()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun bookmarksOutliveWithdrawnCatalogItem() = runBlocking {
        val item = CatalogItemEntity(
            itemId = "item-1",
            title = "Sample",
            contentLanguage = "en",
            collectionId = null,
            sequence = null,
            sourcePageUrl = "https://example.org/item-1",
        )
        val bookmark = BookmarkEntity(
            bookmarkId = "bookmark-1",
            itemId = "item-1",
            assetId = "asset-1",
            revision = "r1",
            pageIndex = 4,
            positionMs = null,
            label = null,
            createdAtMillis = 1_000L,
        )
        database.catalogDao().upsertItem(item)
        database.bookmarkDao().upsert(bookmark)

        database.catalogDao().deleteItem("item-1")

        assertEquals(listOf(bookmark), database.bookmarkDao().observeForAsset("asset-1").first())
    }

    @Test
    fun resumePositionIsKeyedByRevision() = runBlocking {
        val position = ResumePositionEntity(
            assetId = "asset-1",
            revision = "r1",
            pageIndex = 12,
            pageOffset = 0.25f,
            playbackPositionMs = null,
            updatedAtMillis = 2_000L,
        )
        database.resumePositionDao().upsert(position)

        assertEquals(position, database.resumePositionDao().find("asset-1", "r1"))
        assertNull(database.resumePositionDao().find("asset-1", "r2"))
    }
}
