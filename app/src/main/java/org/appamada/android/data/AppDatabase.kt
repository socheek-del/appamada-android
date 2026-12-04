package org.appamada.android.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    version = 1,
    exportSchema = true,
    entities = [
        CatalogItemEntity::class,
        AssetEntity::class,
        TransferEntity::class,
        ResumePositionEntity::class,
        BookmarkEntity::class,
    ],
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun catalogDao(): CatalogDao
    abstract fun transferDao(): TransferDao
    abstract fun resumePositionDao(): ResumePositionDao
    abstract fun bookmarkDao(): BookmarkDao
}
