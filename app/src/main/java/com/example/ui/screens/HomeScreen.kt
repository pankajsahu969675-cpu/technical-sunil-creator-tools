package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.AppLanguage
import com.example.data.local.PlannerItemEntity
import com.example.domain.CatalogData
import com.example.domain.CreatorToolId
import com.example.domain.CreatorToolMeta
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.IndependentDisclaimerBanner
import com.example.ui.components.iconForTool
import com.example.ui.navigation.Routes

@Composable
fun HomeScreen(
  language: AppLanguage,
  plannerItems: List<PlannerItemEntity>,
  onOpenTool: (CreatorToolId) -> Unit,
  onNavigateRoute: (String) -> Unit,
) {
  var searchQuery by remember { mutableStateOf("") }

  val filteredTools =
    remember(searchQuery, language) {
      val q = searchQuery.trim().lowercase()
      if (q.isEmpty()) {
        CatalogData.allTools.take(6)
      } else {
        CatalogData.allTools.filter {
          it.titleEn.lowercase().contains(q) ||
            it.titleHi.lowercase().contains(q) ||
            it.subtitleEn.lowercase().contains(q) ||
            it.subtitleHi.lowercase().contains(q)
        }
      }
    }

  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Hero Banner Card
      item {
        Surface(
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          tonalElevation = 2.dp,
        ) {
          Column {
            Box(modifier = Modifier.fillMaxWidth().height(155.dp)) {
              Image(
                painter = painterResource(id = R.drawable.img_hero_creator),
                contentDescription = AppStrings.tagline(language),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(155.dp),
              )
              Box(
                modifier =
                  Modifier.fillMaxWidth()
                    .height(155.dp)
                    .background(
                      Brush.verticalGradient(
                        colors =
                          listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                          )
                      )
                    )
              )
              Column(
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
              ) {
                Surface(
                  color = MaterialTheme.colorScheme.primary,
                  shape = RoundedCornerShape(8.dp),
                ) {
                  Text(
                    text = bi(language, "12 OFFLINE CREATOR TOOLS", "12 ऑफ़लाइन क्रिएटर टूल्स"),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = AppStrings.brandName(language),
                  style = MaterialTheme.typography.headlineMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = AppStrings.tagline(language),
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.Medium,
                )
              }
            }
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Button(
                onClick = { onNavigateRoute(Routes.ALL_TOOLS) },
                modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("home_explore_tools_btn"),
              ) {
                Text(AppStrings.navAllTools(language), maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
              }
              OutlinedButton(
                onClick = { onNavigateRoute(Routes.PLANNER) },
                modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("home_open_planner_btn"),
              ) {
                Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(AppStrings.navPlanner(language), maxLines = 1, overflow = TextOverflow.Ellipsis)
              }
            }
          }
        }
      }

      // Quick Search Bar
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
          modifier = Modifier.fillMaxWidth().testTag("home_search_input"),
        )
      }

      // Section Header
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text =
              if (searchQuery.isBlank()) {
                bi(language, "Popular Creator Tools", "लोकप्रिय क्रिएटर टूल्स")
              } else {
                bi(language, "Matching Tools", "खोज परिणाम")
              },
            style = MaterialTheme.typography.titleLarge,
          )
          TextButton(onClick = { onNavigateRoute(Routes.ALL_TOOLS) }) {
            Text(bi(language, "View all 12", "सभी 12 देखें"))
          }
        }
      }

      // Tool Grid (2 columns)
      if (filteredTools.isEmpty()) {
        item {
          EmptyStateCard(
            title = AppStrings.noResultsTitle(language),
            subtitle = AppStrings.noResultsHint(language),
          )
        }
      } else {
        val rows = filteredTools.chunked(2)
        items(rows.size) { rowIndex ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            rows[rowIndex].forEach { tool ->
              HomeToolCard(
                tool = tool,
                language = language,
                onClick = { onOpenTool(tool.id) },
                modifier = Modifier.weight(1f),
              )
            }
            if (rows[rowIndex].size == 1) {
              Spacer(modifier = Modifier.weight(1f))
            }
          }
        }
      }

      // Weekly Planner Snapshot
      item {
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier =
            Modifier.fillMaxWidth()
              .clip(MaterialTheme.shapes.medium)
              .clickable { onNavigateRoute(Routes.PLANNER) }
              .testTag("home_planner_snapshot"),
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier =
                Modifier.size(44.dp)
                  .clip(RoundedCornerShape(12.dp))
                  .background(MaterialTheme.colorScheme.primaryContainer),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Rounded.CalendarMonth,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = bi(language, "Weekly Content Planner", "साप्ताहिक कंटेंट प्लानर"),
                style = MaterialTheme.typography.titleMedium,
              )
              Text(
                text =
                  if (plannerItems.isEmpty()) {
                    bi(language, "No posts scheduled yet — tap to plan your week", "अभी कोई पोस्ट शेड्यूल नहीं है — सप्ताह प्लान करें")
                  } else {
                    bi(
                      language,
                      "${plannerItems.size} post(s) saved locally on your device",
                      "आपके डिवाइस पर ${plannerItems.size} पोस्ट सहेजे गए हैं",
                    )
                  },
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

      // Quick Resource Hub Links
      item {
        Text(
          text = bi(language, "Guides, Learning & Services", "गाइड्स, लर्निंग और सेवाएं"),
          style = MaterialTheme.typography.titleMedium,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          QuickResourceChip(
            label = AppStrings.navStore(language),
            onClick = { onNavigateRoute(Routes.PDF_STORE) },
            modifier = Modifier.weight(1f),
          )
          QuickResourceChip(
            label = AppStrings.pageLearning(language),
            onClick = { onNavigateRoute(Routes.CREATOR_LEARNING) },
            modifier = Modifier.weight(1f),
          )
          QuickResourceChip(
            label = AppStrings.pageServices(language),
            onClick = { onNavigateRoute(Routes.PREMIUM_SERVICES) },
            modifier = Modifier.weight(1f),
          )
        }
      }

      // Independent Disclaimer & Policy Footer
      item {
        IndependentDisclaimerBanner(
          language = language,
          onClickMore = { onNavigateRoute(Routes.DISCLAIMER) },
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
          TextButton(onClick = { onNavigateRoute(Routes.ABOUT) }) {
            Text(AppStrings.pageAbout(language), style = MaterialTheme.typography.labelMedium)
          }
          TextButton(onClick = { onNavigateRoute(Routes.PRIVACY) }) {
            Text(AppStrings.pagePrivacy(language), style = MaterialTheme.typography.labelMedium)
          }
          TextButton(onClick = { onNavigateRoute(Routes.TERMS) }) {
            Text(AppStrings.pageTerms(language), style = MaterialTheme.typography.labelMedium)
          }
        }
      }
    }
  }
}

@Composable
private fun HomeToolCard(
  tool: CreatorToolMeta,
  language: AppLanguage,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier =
      modifier
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
        .testTag("tool_card_${tool.id.name.lowercase()}"),
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Box(
        modifier =
          Modifier.size(40.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = iconForTool(tool.id),
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(22.dp),
        )
      }
      Spacer(modifier = Modifier.height(10.dp))
      Text(
        text = bi(language, tool.titleEn, tool.titleHi),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = bi(language, tool.subtitleEn, tool.subtitleHi),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
private fun QuickResourceChip(
  label: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier.minimumInteractiveComponentSize().clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick),
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Box(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
      contentAlignment = Alignment.Center,
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}
