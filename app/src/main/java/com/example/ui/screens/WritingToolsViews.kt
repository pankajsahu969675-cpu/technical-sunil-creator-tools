package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.domain.CreatorGenerators
import com.example.domain.HashtagGroup
import com.example.domain.YouTubeTitleOutput
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.components.ChoiceChipRow
import com.example.ui.components.CopyableResultCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.GeneratorLoadingCard
import com.example.ui.components.PolicyNoticePill
import com.example.ui.components.SuccessStatusBanner
import com.example.ui.components.copyTextToClipboard
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CaptionGeneratorView(language: AppLanguage, onMessage: (String) -> Unit) {
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val platforms = listOf("Instagram", "Facebook", "YouTube")
  val categories =
    listOf("Tech & Tips", "Motivation", "Business", "Lifestyle", "Education", "Comedy")

  var selectedPlatform by remember { mutableStateOf("Instagram") }
  var selectedCategory by remember { mutableStateOf("Tech & Tips") }
  var topic by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }
  var isGenerating by remember { mutableStateOf(false) }
  var results by remember { mutableStateOf<List<String>>(emptyList()) }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Text(bi(language, "Platform", "प्लेटफॉर्म"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      platforms,
      selectedPlatform,
      { CreatorGenerators.localizePlatform(it, language) },
      { selectedPlatform = it },
    )

    Text(bi(language, "Category", "कैटेगरी"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      categories,
      selectedCategory,
      { CreatorGenerators.localizeCategory(it, language) },
      { selectedCategory = it },
    )

    OutlinedTextField(
      value = topic,
      onValueChange = {
        topic = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Topic or Post Idea", "पोस्ट का विषय")) },
      placeholder = { Text(bi(language, "e.g., Mobile video lighting tips", "उदा: मोबाइल वीडियो लाइटिंग टिप्स")) },
      trailingIcon = {
        if (topic.isNotEmpty()) {
          IconButton(onClick = { topic = "" }) {
            Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
          }
        }
      },
      isError = errorText != null,
      supportingText = errorText?.let { { Text(it) } },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("caption_topic_input"),
    )

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Button(
        onClick = {
          if (topic.trim().length < 3) {
            errorText = AppStrings.errorTopicRequired(language)
          } else {
            errorText = null
            scope.launch {
              isGenerating = true
              delay(220)
              results =
                CreatorGenerators.generateCaptions(
                  platform = selectedPlatform,
                  category = selectedCategory,
                  topic = topic,
                  lang = language,
                )
              isGenerating = false
            }
          }
        },
        enabled = !isGenerating,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("caption_generate_btn"),
      ) {
        Text(
          bi(language, "Generate 5 Captions", "5 कैप्शन बनाएं"),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
      if (results.isNotEmpty()) {
        OutlinedButton(
          onClick = {
            copyTextToClipboard(
              context,
              "Captions",
              results.joinToString("\n\n---\n\n"),
              onMessage,
              language,
            )
          },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(AppStrings.copyAll(language), maxLines = 1)
        }
        OutlinedButton(
          onClick = {
            topic = ""
            results = emptyList()
            errorText = null
          },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text(AppStrings.clear(language), maxLines = 1)
        }
      }
    }

    GeneratorLoadingCard(visible = isGenerating, language = language)

    SuccessStatusBanner(
      visible = !isGenerating && results.isNotEmpty(),
      message = bi(language, "5 captions ready! Tap Copy on any card.", "5 कैप्शन तैयार हैं! कॉपी करने के लिए बटन दबाएं।"),
    )

    if (!isGenerating && results.isEmpty()) {
      EmptyStateCard(
        title = bi(language, "Ready to write 5 captions", "5 कैप्शन तैयार करने के लिए तैयार"),
        subtitle =
          bi(
            language,
            "Choose a platform, category, and enter your topic above.",
            "ऊपर प्लेटफॉर्म, कैटेगरी चुनें और अपना विषय लिखें।",
          ),
      )
    } else {
      AnimatedVisibility(visible = !isGenerating, enter = fadeIn()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          val platLabel = CreatorGenerators.localizePlatform(selectedPlatform, language)
          results.forEachIndexed { idx, caption ->
            CopyableResultCard(
              title = bi(language, "Caption #${idx + 1} ($platLabel)", "कैप्शन #${idx + 1} ($platLabel)"),
              content = caption,
              language = language,
              onCopied = onMessage,
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HashtagGeneratorView(language: AppLanguage, onMessage: (String) -> Unit) {
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val audiences = listOf("India", "USA", "Global")
  var selectedAudience by remember { mutableStateOf("India") }
  var topic by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }
  var isGenerating by remember { mutableStateOf(false) }
  var groups by remember { mutableStateOf<List<HashtagGroup>>(emptyList()) }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    PolicyNoticePill(
      text =
        bi(
          language,
          "Hashtags assist topic discovery only — no viral reach guarantees.",
          "हैशटैग केवल विषय खोजने में मदद करते हैं — वायरल होने की कोई गारंटी नहीं।",
        ),
      icon = Icons.Rounded.Info,
    )

    Text(bi(language, "Target Audience", "लक्षित दर्शक"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      audiences,
      selectedAudience,
      { CreatorGenerators.localizeAudience(it, language) },
      { selectedAudience = it },
    )

    OutlinedTextField(
      value = topic,
      onValueChange = {
        topic = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Niche or Video Topic", "निश या वीडियो विषय")) },
      placeholder = { Text(bi(language, "e.g., Smartphone photography", "उदा: स्मार्टफोन फोटोग्राफी")) },
      trailingIcon = {
        if (topic.isNotEmpty()) {
          IconButton(onClick = { topic = "" }) {
            Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
          }
        }
      },
      isError = errorText != null,
      supportingText = errorText?.let { { Text(it) } },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("hashtag_topic_input"),
    )

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Button(
        onClick = {
          if (topic.trim().length < 3) {
            errorText = AppStrings.errorTopicRequired(language)
          } else {
            errorText = null
            scope.launch {
              isGenerating = true
              delay(220)
              groups = CreatorGenerators.generateHashtags(selectedAudience, topic, language)
              isGenerating = false
            }
          }
        },
        enabled = !isGenerating,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("hashtag_generate_btn"),
      ) {
        Text(bi(language, "Generate Hashtags", "हैशटैग बनाएं"), maxLines = 1)
      }
      if (groups.isNotEmpty()) {
        OutlinedButton(
          onClick = {
            val allTags = groups.flatMap { it.tags }.joinToString(" ")
            copyTextToClipboard(context, "Hashtags", allTags, onMessage, language)
          },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(AppStrings.copyAll(language), maxLines = 1)
        }
        OutlinedButton(
          onClick = {
            topic = ""
            groups = emptyList()
            errorText = null
          },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text(AppStrings.clear(language), maxLines = 1)
        }
      }
    }

    GeneratorLoadingCard(visible = isGenerating, language = language)

    SuccessStatusBanner(
      visible = !isGenerating && groups.isNotEmpty(),
      message = bi(language, "3 hashtag sets generated for your audience!", "आपके दर्शकों के लिए 3 हैशटैग सेट तैयार हैं!"),
    )

    if (!isGenerating && groups.isEmpty()) {
      EmptyStateCard(
        title = bi(language, "No hashtags generated yet", "अभी कोई हैशटैग नहीं बनाया गया"),
        subtitle =
          bi(
            language,
            "Select India, USA, or Global audience and enter a topic.",
            "इंडिया, USA या ग्लोबल दर्शक चुनें और विषय लिखें।",
          ),
      )
    } else {
      AnimatedVisibility(visible = !isGenerating, enter = fadeIn()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          groups.forEach { group ->
            CopyableResultCard(
              title = bi(language, group.groupTitleEn, group.groupTitleHi),
              content = group.tags.joinToString(" "),
              language = language,
              onCopied = onMessage,
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun YouTubeTitleGeneratorView(language: AppLanguage, onMessage: (String) -> Unit) {
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val styles = listOf("How-To / Tutorial", "Listicle", "Review / Case Study", "Beginners Guide")
  var selectedStyle by remember { mutableStateOf(styles.first()) }
  var topic by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }
  var isGenerating by remember { mutableStateOf(false) }
  var output by remember { mutableStateOf<YouTubeTitleOutput?>(null) }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Text(bi(language, "Title Format", "टाइटल प्रकार"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      styles,
      selectedStyle,
      { CreatorGenerators.localizeTitleStyle(it, language) },
      { selectedStyle = it },
    )

    OutlinedTextField(
      value = topic,
      onValueChange = {
        topic = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Video Topic", "वीडियो का विषय")) },
      placeholder = { Text(bi(language, "e.g., Home studio audio setup", "उदा: होम स्टूडियो ऑडियो सेटअप")) },
      trailingIcon = {
        if (topic.isNotEmpty()) {
          IconButton(onClick = { topic = "" }) {
            Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
          }
        }
      },
      isError = errorText != null,
      supportingText = errorText?.let { { Text(it) } },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("yt_title_topic_input"),
    )

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Button(
        onClick = {
          if (topic.trim().length < 3) {
            errorText = AppStrings.errorTopicRequired(language)
          } else {
            errorText = null
            scope.launch {
              isGenerating = true
              delay(220)
              output = CreatorGenerators.generateYouTubeTitles(topic, selectedStyle, language)
              isGenerating = false
            }
          }
        },
        enabled = !isGenerating,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("yt_title_generate_btn"),
      ) {
        Text(bi(language, "Generate 5 Titles & Keywords", "5 टाइटल और कीवर्ड बनाएं"), maxLines = 1)
      }
      if (output != null) {
        OutlinedButton(
          onClick = {
            topic = ""
            output = null
            errorText = null
          },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text(AppStrings.clear(language), maxLines = 1)
        }
      }
    }

    GeneratorLoadingCard(visible = isGenerating, language = language)

    val current = output
    SuccessStatusBanner(
      visible = !isGenerating && current != null,
      message = bi(language, "5 titles & keyword tags ready!", "5 टाइटल और कीवर्ड सुझाव तैयार हैं!"),
    )

    if (!isGenerating && current == null) {
      EmptyStateCard(
        title = bi(language, "5 clean titles + search keywords", "5 साफ़ टाइटल + सर्च कीवर्ड"),
        subtitle = bi(language, "Enter your video topic to get structured title ideas.", "टाइटल सुझाव पाने के लिए वीडियो का विषय दर्ज करें।"),
      )
    } else if (!isGenerating && current != null) {
      current.titles.forEachIndexed { idx, title ->
        CopyableResultCard(
          title = bi(language, "Title Option #${idx + 1}", "टाइटल विकल्प #${idx + 1}"),
          content = title,
          language = language,
          onCopied = onMessage,
        )
      }

      Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              bi(language, "Suggested Keywords", "सुझाए गए कीवर्ड"),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.primary,
            )
            OutlinedButton(
              onClick = {
                copyTextToClipboard(
                  context,
                  "YouTube Keywords",
                  current.keywords.joinToString(", "),
                  onMessage,
                  language,
                )
              },
              modifier = Modifier.minimumInteractiveComponentSize(),
            ) {
              Text(AppStrings.copyAll(language), maxLines = 1)
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            current.keywords.forEach { kw ->
              AssistChip(
                onClick = { copyTextToClipboard(context, "Keyword", kw, onMessage, language) },
                label = { Text(kw, style = MaterialTheme.typography.labelMedium) },
              )
            }
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DescriptionGeneratorView(language: AppLanguage, onMessage: (String) -> Unit) {
  val scope = rememberCoroutineScope()
  val platforms = listOf("YouTube", "Instagram", "Facebook")
  var selectedPlatform by remember { mutableStateOf("YouTube") }
  var topic by remember { mutableStateOf("") }
  var includeCta by remember { mutableStateOf(true) }
  var customCta by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }
  var isGenerating by remember { mutableStateOf(false) }
  var result by remember { mutableStateOf<String?>(null) }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Text(bi(language, "Platform", "प्लेटफॉर्म"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      platforms,
      selectedPlatform,
      { CreatorGenerators.localizePlatform(it, language) },
      { selectedPlatform = it },
    )

    OutlinedTextField(
      value = topic,
      onValueChange = {
        topic = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Video or Post Topic", "वीडियो या पोस्ट का विषय")) },
      placeholder = { Text(bi(language, "e.g., Beginner editing workflow", "उदा: शुरुआती एडिटिंग वर्कफ़्लो")) },
      trailingIcon = {
        if (topic.isNotEmpty()) {
          IconButton(onClick = { topic = "" }) {
            Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
          }
        }
      },
      isError = errorText != null,
      supportingText = errorText?.let { { Text(it) } },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("desc_topic_input"),
    )

    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Text(
        bi(language, "Include Call-to-Action (CTA)", "कॉल-टू-एक्शन (CTA) जोड़ें"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.weight(1f).padding(end = 8.dp),
      )
      Switch(checked = includeCta, onCheckedChange = { includeCta = it })
    }

    if (includeCta) {
      OutlinedTextField(
        value = customCta,
        onValueChange = { customCta = it },
        label = { Text(bi(language, "Optional Custom CTA", "वैकल्पिक कस्टम CTA")) },
        placeholder = {
          Text(
            bi(
              language,
              "e.g., Comment 'GUIDE' for the checklist",
              "उदा: चेकलिस्ट के लिए कमेंट में 'GUIDE' लिखें",
            )
          )
        },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
      )
    }

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Button(
        onClick = {
          if (topic.trim().length < 3) {
            errorText = AppStrings.errorTopicRequired(language)
          } else {
            errorText = null
            scope.launch {
              isGenerating = true
              delay(220)
              result =
                CreatorGenerators.generateDescription(
                  platform = selectedPlatform,
                  topic = topic,
                  includeCta = includeCta,
                  customCta = customCta,
                  lang = language,
                )
              isGenerating = false
            }
          }
        },
        enabled = !isGenerating,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("desc_generate_btn"),
      ) {
        Text(bi(language, "Generate Description", "डिस्क्रिप्शन बनाएं"), maxLines = 1)
      }
      if (result != null) {
        OutlinedButton(
          onClick = {
            topic = ""
            customCta = ""
            result = null
            errorText = null
          },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text(AppStrings.clear(language), maxLines = 1)
        }
      }
    }

    GeneratorLoadingCard(visible = isGenerating, language = language)

    val desc = result
    SuccessStatusBanner(
      visible = !isGenerating && desc != null,
      message = bi(language, "Description generated and ready to copy!", "डिस्क्रिप्शन तैयार है और कॉपी करने के लिए उपलब्ध है!"),
    )

    if (!isGenerating && desc == null) {
      EmptyStateCard(
        title = bi(language, "Formatted description with chapters", "चैप्टर और CTA के साथ डिस्क्रिप्शन"),
        subtitle = bi(language, "Enter a topic and optionally customize your CTA above.", "ऊपर विषय दर्ज करें और चाहें तो CTA जोड़ें।"),
      )
    } else if (!isGenerating && desc != null) {
      val platLabel = CreatorGenerators.localizePlatform(selectedPlatform, language)
      CopyableResultCard(
        title = "$platLabel ${bi(language, "Description", "डिस्क्रिप्शन")}",
        content = desc,
        language = language,
        onCopied = onMessage,
      )
    }
  }
}
