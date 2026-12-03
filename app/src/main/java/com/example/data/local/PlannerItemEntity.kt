package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class PlannerPlatform(val labelEn: String, val labelHi: String) {
  YOUTUBE("YouTube", "यूट्यूब"),
  INSTAGRAM("Instagram", "इंस्टाग्राम"),
  FACEBOOK("Facebook", "फेसबुक"),
}

enum class PlannerStatus(val labelEn: String, val labelHi: String) {
  IDEA("Idea", "आइडिया"),
  SCRIPTED("Scripted", "स्क्रिप्ट तैयार"),
  READY("Ready", "तैयार"),
  PUBLISHED("Published", "प्रकाशित"),
}

@Entity(tableName = "planner_items")
data class PlannerItemEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val title: String,
  val platform: String,
  val dayOfWeek: Int, // 0 = Monday .. 6 = Sunday
  val timeSlot: String,
  val status: String,
  val notes: String,
  val updatedAt: Long = System.currentTimeMillis(),
)
