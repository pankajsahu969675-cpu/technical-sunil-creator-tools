package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PlannerDao {
  @Query("SELECT * FROM planner_items ORDER BY dayOfWeek ASC, updatedAt DESC")
  fun getAllItems(): Flow<List<PlannerItemEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertItem(item: PlannerItemEntity): Long

  @Update
  suspend fun updateItem(item: PlannerItemEntity)

  @Query("DELETE FROM planner_items WHERE id = :id")
  suspend fun deleteItemById(id: Int)
}
