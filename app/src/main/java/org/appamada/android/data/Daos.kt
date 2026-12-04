package org.appamada.android.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogDao {
    @Upsert
    suspend fun upsertItem(item: CatalogItemEntity)

    @Upsert
    suspend fun upsertAsset(asset: AssetEntity)

    @Query("SELECT * FROM catalog_items ORDER BY collectionId, sequence, title")
    fun observeItems(): Flow<List<CatalogItemEntity>>

    @Query("DELETE FROM catalog_items WHERE itemId = :itemId")
    suspend fun deleteItem(itemId: String)
}

@Dao
interface TransferDao {
    @Upsert
    suspend fun upsert(transfer: TransferEntity)

    @Query("SELECT * FROM transfers ORDER BY updatedAtMillis DESC")
    fun observeAll(): Flow<List<TransferEntity>>
}

@Dao
interface ResumePositionDao {
    @Upsert
    suspend fun upsert(position: ResumePositionEntity)

    @Query("SELECT * FROM resume_positions WHERE assetId = :assetId AND revision = :revision")
    suspend fun find(assetId: String, revision: String): ResumePositionEntity?
}

@Dao
interface BookmarkDao {
    @Upsert
    suspend fun upsert(bookmark: BookmarkEntity)

    @Query("SELECT * FROM bookmarks WHERE assetId = :assetId ORDER BY pageIndex, positionMs")
    fun observeForAsset(assetId: String): Flow<List<BookmarkEntity>>

    @Query("DELETE FROM bookmarks WHERE bookmarkId = :bookmarkId")
    suspend fun delete(bookmarkId: String)
}
