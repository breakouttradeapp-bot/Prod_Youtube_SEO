package com.tubeboost.ai.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// ─── Entity ───────────────────────────────────────────────────────────────────

@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val topic: String,
    val type: String,
    val result: String,
    val timestamp: Long = System.currentTimeMillis()
)

// ─── DAO ──────────────────────────────────────────────────────────────────────

@Dao
interface HistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: HistoryEntity): Long

    @Query("SELECT * FROM history ORDER BY timestamp DESC LIMIT :limit")
    fun getAllHistory(limit: Int = 100): Flow<List<HistoryEntity>>

    @Query("SELECT * FROM history WHERE type = :type ORDER BY timestamp DESC")
    fun getHistoryByType(type: String): Flow<List<HistoryEntity>>

    @Query("SELECT * FROM history WHERE id = :id")
    suspend fun getById(id: Long): HistoryEntity?

    @Delete
    suspend fun delete(history: HistoryEntity)

    @Query("DELETE FROM history WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM history")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM history")
    suspend fun getCount(): Int

    // Keep DB from growing unbounded — delete oldest beyond max
    @Query(
        "DELETE FROM history WHERE id IN " +
        "(SELECT id FROM history ORDER BY timestamp ASC LIMIT MAX(0, (SELECT COUNT(*) FROM history) - :maxEntries))"
    )
    suspend fun trimToMaxEntries(maxEntries: Int)
}
