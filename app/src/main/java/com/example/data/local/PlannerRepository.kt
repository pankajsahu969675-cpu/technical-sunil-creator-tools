package com.example.data.local

import kotlinx.coroutines.flow.Flow

class PlannerRepository(private val plannerDao: PlannerDao) {
  val allItems: Flow<List<PlannerItemEntity>> = plannerDao.getAllItems()

  suspend fun insert(item: PlannerItemEntity): Long = plannerDao.insertItem(item)

  suspend fun update(item: PlannerItemEntity) = plannerDao.updateItem(item)

  suspend fun deleteById(id: Int) = plannerDao.deleteItemById(id)
}
