package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.domain.CatalogData
import com.example.domain.CreatorToolId
import com.example.domain.ToolCategory
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.components.ChoiceChipRow
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.iconForTool

@Composable
fun AllToolsScreen(
  language: AppLanguage,
  onOpenTool: (CreatorToolId) -> Unit,
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf<ToolCategory?>(null) }

  val categoryOptions = listOf(null) + ToolCategory.entries

  val filteredTools =
    remember(searchQuery, selectedCategory) {
      val q = searchQuery.trim().lowercase()
      CatalogData.allTools.filter { tool ->
        val matchesCategory = selectedCategory == null || tool.category == selectedCategory
        val matchesQuery =
          q.isEmpty() ||
            tool.titleEn.lowercase().contains(q) ||
            tool.titleHi.lowercase().contains(q) ||
            tool.subtitleEn.lowercase().contains(q) ||
            tool.subtitleHi.lowercase().contains(q)
        matchesCategory && matchesQuery
      }
    }

  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        OutlinedTextField(
          value = searchQuery,
          onValueChange = { searchQuery = it },
          placeholder = { Text(AppStrings.searchPlaceholder(language)) },
          leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(onClick = { searchQuery = "" }) {
                Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
              }
            }
          },
          singleLine = true,
          shape = MaterialTheme.shapes.medium,
          modifier = Modifier.fillMaxWidth().testTag("all_tools_search"),
        )
        Spacer(modifier = Modifier.height(10.dp))
        ChoiceChipRow(
          items = categoryOptions,
          selected = selectedCategory,
          labelProvider = { cat ->
            when (cat) {
              null -> bi(language, "All (12)", "सभी (12)")
              ToolCategory.WRITING -> bi(language, "Writing", "लेखन")
              ToolCategory.VIDEO_SCRIPT -> bi(language, "Video & Scripts", "वीडियो और स्क्रिप्ट")
              ToolCategory.PLANNING -> bi(language, "Planning", "योजना")
              ToolCategory.RESOURCES -> bi(language, "Resources", "संसाधन")
            }
          },
          onSelect = { selectedCategory = it },
        )
      }

      if (filteredTools.isEmpty()) {
        item {
          EmptyStateCard(
            title = AppStrings.noResultsTitle(language),
            subtitle = AppStrings.noResultsHint(language),
          )
        }
      } else {
        itemsIndexed(filteredTools, key = { _, item -> item.id.name }) { index, tool ->
          Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier =
              Modifier.fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .clickable { onOpenTool(tool.id) }
                .testTag("all_tools_row_${tool.id.name.lowercase()}"),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Box(
                modifier =
                  Modifier.size(46.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = iconForTool(tool.id),
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
              Spacer(modifier = Modifier.width(14.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "${index + 1}. ${bi(language, tool.titleEn, tool.titleHi)}",
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                  text = bi(language, tool.subtitleEn, tool.subtitleHi),
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
            }
          }
        }
      }
    }
  }
}
