package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.data.local.PlannerItemEntity
import com.example.data.local.PlannerPlatform
import com.example.data.local.PlannerStatus
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.components.ChoiceChipRow
import com.example.ui.components.EmptyStateCard

@Composable
fun ContentPlannerScreen(
  language: AppLanguage,
  items: List<PlannerItemEntity>,
  onSaveItem: (PlannerItemEntity) -> Unit,
  onDeleteItem: (Int) -> Unit,
) {
  var selectedDayFilter by remember { mutableIntStateOf(-1) } // -1 = All week
  var selectedPlatformFilter by remember { mutableStateOf("All") }
  var editingItem by remember { mutableStateOf<PlannerItemEntity?>(null) }
  var showDialog by remember { mutableStateOf(false) }

  val dayLabels = AppStrings.dayNames(language)
  val fullDayLabels = AppStrings.fullDayNames(language)

  val visibleItems =
    remember(items, selectedDayFilter, selectedPlatformFilter) {
      items.filter { item ->
        val dayOk = selectedDayFilter == -1 || item.dayOfWeek == selectedDayFilter
        val platOk = selectedPlatformFilter == "All" || item.platform == selectedPlatformFilter
        dayOk && platOk
      }
    }

  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = bi(language, "Weekly Content Calendar", "साप्ताहिक कंटेंट कैलेंडर"),
              style = MaterialTheme.typography.titleLarge,
            )
            Text(
              text =
                bi(
                  language,
                  "Saved locally on your device • Works offline",
                  "केवल आपके डिवाइस पर सहेजा जाता है • ऑफ़लाइन काम करता है",
                ),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Button(
            onClick = {
              editingItem = null
              showDialog = true
            },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("planner_add_button"),
          ) {
            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(bi(language, "Add Post", "पोस्ट जोड़ें"))
          }
        }
      }

      // Weekly Day Selector Strip
      item {
        Row(
          modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          DayFilterPill(
            label = bi(language, "All", "सभी"),
            count = items.size,
            selected = selectedDayFilter == -1,
            onClick = { selectedDayFilter = -1 },
          )
          dayLabels.forEachIndexed { idx, label ->
            val count = items.count { it.dayOfWeek == idx }
            DayFilterPill(
              label = label,
              count = count,
              selected = selectedDayFilter == idx,
              onClick = { selectedDayFilter = idx },
            )
          }
        }
      }

      // Platform filter
      item {
        val platOptions = listOf("All", "YouTube", "Instagram", "Facebook")
        ChoiceChipRow(
          items = platOptions,
          selected = selectedPlatformFilter,
          labelProvider = {
            if (it == "All") bi(language, "All Platforms", "सभी प्लेटफॉर्म")
            else com.example.domain.CreatorGenerators.localizePlatform(it, language)
          },
          onSelect = { selectedPlatformFilter = it },
        )
      }

      if (visibleItems.isEmpty()) {
        item {
          EmptyStateCard(
            title = bi(language, "No planned posts here", "यहाँ कोई शेड्यूल पोस्ट नहीं है"),
            subtitle =
              bi(
                language,
                "Tap 'Add Post' to schedule your YouTube, Instagram, or Facebook content for the week.",
                "यूट्यूब, इंस्टाग्राम या फेसबुक पोस्ट शेड्यूल करने के लिए 'पोस्ट जोड़ें' दबाएं।",
              ),
            icon = Icons.Rounded.CalendarMonth,
          )
        }
      } else {
        items(visibleItems, key = { it.id }) { entry ->
          val dayText = fullDayLabels.getOrElse(entry.dayOfWeek) { fullDayLabels.first() }
          val statusEnum =
            PlannerStatus.entries.firstOrNull { it.name == entry.status } ?: PlannerStatus.IDEA
          val platText = com.example.domain.CreatorGenerators.localizePlatform(entry.platform, language)
          Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth().testTag("planner_item_${entry.id}"),
          ) {
            Column(modifier = Modifier.padding(14.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(
                  color = MaterialTheme.colorScheme.primaryContainer,
                  shape = RoundedCornerShape(8.dp),
                ) {
                  Text(
                    text = "$dayText • ${entry.timeSlot} • $platText",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  )
                }
                Surface(
                  color = MaterialTheme.colorScheme.surfaceVariant,
                  shape = RoundedCornerShape(8.dp),
                ) {
                  Text(
                    text = bi(language, statusEnum.labelEn, statusEnum.labelHi),
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  )
                }
              }
              Spacer(modifier = Modifier.height(8.dp))
              Text(entry.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
              if (entry.notes.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  entry.notes,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              Spacer(modifier = Modifier.height(6.dp))
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(
                  onClick = {
                    editingItem = entry
                    showDialog = true
                  },
                  modifier = Modifier.minimumInteractiveComponentSize(),
                ) {
                  Icon(
                    Icons.Rounded.Edit,
                    contentDescription = bi(language, "Edit post", "संपादित करें"),
                    tint = MaterialTheme.colorScheme.primary,
                  )
                }
                IconButton(
                  onClick = { onDeleteItem(entry.id) },
                  modifier = Modifier.minimumInteractiveComponentSize(),
                ) {
                  Icon(
                    Icons.Rounded.Delete,
                    contentDescription = bi(language, "Delete post", "हटाएं"),
                    tint = MaterialTheme.colorScheme.error,
                  )
                }
              }
            }
          }
        }
      }
    }
  }

  if (showDialog) {
    PlannerEditorDialog(
      language = language,
      initial = editingItem,
      defaultDay = if (selectedDayFilter in 0..6) selectedDayFilter else 0,
      onDismiss = { showDialog = false },
      onSave = { saved ->
        onSaveItem(saved)
        showDialog = false
      },
    )
  }
}

@Composable
private fun DayFilterPill(
  label: String,
  count: Int,
  selected: Boolean,
  onClick: () -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline),
    modifier = Modifier.minimumInteractiveComponentSize().clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
      )
      if (count > 0) {
        Box(
          modifier =
            Modifier.clip(CircleShape)
              .background(
                if (selected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.22f)
                else MaterialTheme.colorScheme.primaryContainer
              )
              .padding(horizontal = 6.dp, vertical = 1.dp),
        ) {
          Text(
            text = count.toString(),
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
          )
        }
      }
    }
  }
}

@Composable
private fun PlannerEditorDialog(
  language: AppLanguage,
  initial: PlannerItemEntity?,
  defaultDay: Int,
  onDismiss: () -> Unit,
  onSave: (PlannerItemEntity) -> Unit,
) {
  var title by remember { mutableStateOf(initial?.title.orEmpty()) }
  var platform by remember { mutableStateOf(initial?.platform ?: PlannerPlatform.YOUTUBE.labelEn) }
  var dayOfWeek by remember { mutableIntStateOf(initial?.dayOfWeek ?: defaultDay) }
  var timeSlot by remember { mutableStateOf(initial?.timeSlot ?: "06:30 PM") }
  var status by remember { mutableStateOf(initial?.status ?: PlannerStatus.IDEA.name) }
  var notes by remember { mutableStateOf(initial?.notes.orEmpty()) }
  var titleError by remember { mutableStateOf<String?>(null) }

  val days = AppStrings.dayNames(language)

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Text(
        if (initial == null) bi(language, "Add Weekly Post", "साप्ताहिक पोस्ट जोड़ें")
        else bi(language, "Edit Planned Post", "पोस्ट संपादित करें")
      )
    },
    text = {
      Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        OutlinedTextField(
          value = title,
          onValueChange = {
            title = it
            if (titleError != null) titleError = null
          },
          label = { Text(bi(language, "Post Title *", "पोस्ट शीर्षक *")) },
          isError = titleError != null,
          supportingText = titleError?.let { { Text(it) } },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("planner_dialog_title"),
        )

        ChoiceChipRow(
          items = listOf("YouTube", "Instagram", "Facebook"),
          selected = platform,
          labelProvider = { com.example.domain.CreatorGenerators.localizePlatform(it, language) },
          onSelect = { platform = it },
        )

        ChoiceChipRow(
          items = (0..6).toList(),
          selected = dayOfWeek,
          labelProvider = { days[it] },
          onSelect = { dayOfWeek = it },
        )

        ChoiceChipRow(
          items = PlannerStatus.entries.map { it.name },
          selected = status,
          labelProvider = { s ->
            val e = PlannerStatus.valueOf(s)
            bi(language, e.labelEn, e.labelHi)
          },
          onSelect = { status = it },
        )

        OutlinedTextField(
          value = timeSlot,
          onValueChange = { timeSlot = it },
          label = { Text(bi(language, "Target Time", "पोस्ट का समय")) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
        )

        OutlinedTextField(
          value = notes,
          onValueChange = { notes = it },
          label = { Text(bi(language, "Hook / Notes", "हुक या नोट्स")) },
          maxLines = 3,
          modifier = Modifier.fillMaxWidth(),
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          if (title.trim().isEmpty()) {
            titleError = AppStrings.errorTitleRequired(language)
          } else {
            onSave(
              PlannerItemEntity(
                id = initial?.id ?: 0,
                title = title.trim(),
                platform = platform,
                dayOfWeek = dayOfWeek,
                timeSlot = timeSlot.trim().ifBlank { "06:30 PM" },
                status = status,
                notes = notes.trim(),
              )
            )
          }
        },
        modifier = Modifier.testTag("planner_dialog_save"),
      ) {
        Text(bi(language, "Save", "सहेजें"))
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text(bi(language, "Cancel", "रद्द करें"))
      }
    },
  )
}
