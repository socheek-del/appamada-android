package org.appamada.android.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

// No foreign keys: bookmarks, progress and transfers must outlive a catalog entry that is withdrawn.

@Entity(tableName = "catalog_items")
data class CatalogItemEntity(
    @PrimaryKey val itemId: String,
    val title: String,
    val contentLanguage: String,
    val collectionId: String?,
    val sequence: Int?,
    val sourcePageUrl: String,
)

@Entity(
    tableName = "assets",
    indices = [Index("itemId")],
)
data class AssetEntity(
    @PrimaryKey val assetId: String,
    val itemId: String,
    val kind: AssetKind,
    val revision: String,
    val originalUrl: String,
    val deliveryUrl: String,
    val byteCount: Long?,
)

@Entity(
    tableName = "transfers",
    primaryKeys = ["assetId", "revision"],
)
data class TransferEntity(
    val assetId: String,
    val revision: String,
    val state: TransferState,
    val bytesTransferred: Long,
    val byteCount: Long?,
    val partialFileName: String?,
    val committedFileName: String?,
    val externalDownloadId: String?,
    val updatedAtMillis: Long,
)

@Entity(
    tableName = "resume_positions",
    primaryKeys = ["assetId", "revision"],
)
data class ResumePositionEntity(
    val assetId: String,
    val revision: String,
    val pageIndex: Int?,
    val pageOffset: Float?,
    val playbackPositionMs: Long?,
    val updatedAtMillis: Long,
)

@Entity(
    tableName = "bookmarks",
    indices = [Index("assetId")],
)
data class BookmarkEntity(
    @PrimaryKey val bookmarkId: String,
    val itemId: String,
    val assetId: String,
    val revision: String,
    val pageIndex: Int?,
    val positionMs: Long?,
    val label: String?,
    val createdAtMillis: Long,
)

enum class AssetKind { PDF, AUDIO, VIDEO }

enum class TransferState { QUEUED, TRANSFERRING, PAUSED, FAILED, AVAILABLE }
