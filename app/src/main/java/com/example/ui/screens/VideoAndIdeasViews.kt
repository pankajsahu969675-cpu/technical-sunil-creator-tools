package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.data.local.PlannerItemEntity
import com.example.data.local.PlannerStatus
import com.example.domain.CartoonStoryOutput
import com.example.domain.CatalogData
import com.example.domain.CreatorGenerators
import com.example.domain.ReelScene
import com.example.domain.VideoPromptOutput
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.components.ChoiceChipRow
import com.example.ui.components.CopyableResultCard
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.GeneratorLoadingCard
import com.example.ui.components.SuccessStatusBanner
import com.example.ui.components.copyTextToClipboard
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ReelScriptMakerView(language: AppLanguage, onMessage: (String) -> Unit) {
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val durations = listOf(15, 30, 60)
  val hooks = listOf("Problem-First", "Myth-Buster", "Direct Value")
  var duration by remember { mutableIntStateOf(30) }
  var hookStyle by remember { mutableStateOf(hooks.first()) }
  var topic by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }
  var isGenerating by remember { mutableStateOf(false) }
  var scenes by remember { mutableStateOf<List<ReelScene>>(emptyList()) }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Text(bi(language, "Reel Duration", "रील की अवधि"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(durations, duration, { "${it}${bi(language, "s", " सेकंड")}" }, { duration = it })

    Text(bi(language, "Hook Style", "हुक शैली"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      hooks,
      hookStyle,
      { CreatorGenerators.localizeHookStyle(it, language) },
      { hookStyle = it },
    )

    OutlinedTextField(
      value = topic,
      onValueChange = {
        topic = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Reel Topic", "रील का विषय")) },
      placeholder = { Text(bi(language, "e.g., Recording clear voiceovers at home", "उदा: घर पर साफ वॉइसओवर रिकॉर्ड करना")) },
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
      modifier = Modifier.fillMaxWidth().testTag("reel_topic_input"),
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
              scenes = CreatorGenerators.generateReelScript(duration, topic, hookStyle, language)
              isGenerating = false
            }
          }
        },
        enabled = !isGenerating,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("reel_generate_btn"),
      ) {
        Text(bi(language, "Create ${duration}s Script", "${duration}s स्क्रिप्ट बनाएं"), maxLines = 1)
      }
      if (scenes.isNotEmpty()) {
        OutlinedButton(
          onClick = {
            val fullText =
              scenes.joinToString("\n\n") { s ->
                "[${s.timecode}] ${bi(language, s.sectionLabelEn, s.sectionLabelHi)}\n${bi(language, "Visual", "दृश्य")}: ${s.visualCue}\n${bi(language, "Say", "संवाद")}: ${s.spokenLine}\n${bi(language, "Text", "टेक्स्ट")}: ${s.onScreenText}"
              }
            copyTextToClipboard(context, "Reel Script", fullText, onMessage, language)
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
            scenes = emptyList()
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
      visible = !isGenerating && scenes.isNotEmpty(),
      message = bi(language, "${scenes.size} scenes ready for your ${duration}s reel!", "${duration} सेकंड की रील के लिए ${scenes.size} सीन तैयार हैं!"),
    )

    if (!isGenerating && scenes.isEmpty()) {
      EmptyStateCard(
        title = bi(language, "Scene-by-scene Reel Script", "सीन-बाय-सीन रील स्क्रिप्ट"),
        subtitle = bi(language, "Pick 15s, 30s, or 60s and enter your topic.", "15, 30 या 60 सेकंड चुनें और विषय लिखें।"),
      )
    } else {
      AnimatedVisibility(visible = !isGenerating, enter = fadeIn()) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          scenes.forEach { scene ->
            val body =
              "${bi(language, "Visual", "दृश्य")}: ${scene.visualCue}\n\n" +
                "${bi(language, "Spoken Line", "संवाद")}: \"${scene.spokenLine}\"\n\n" +
                "${bi(language, "On-Screen Text", "स्क्रीन टेक्स्ट")}: ${scene.onScreenText}"
            CopyableResultCard(
              title = "${scene.timecode} • ${bi(language, scene.sectionLabelEn, scene.sectionLabelHi)}",
              content = body,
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
fun CartoonStoryMakerView(language: AppLanguage, onMessage: (String) -> Unit) {
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val styles = listOf("2D", "3D")
  val genres = listOf("Funny", "Emotional", "Educational")
  var style by remember { mutableStateOf("3D") }
  var genre by remember { mutableStateOf("Educational") }
  var characterName by remember { mutableStateOf("") }
  var theme by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }
  var isGenerating by remember { mutableStateOf(false) }
  var story by remember { mutableStateOf<CartoonStoryOutput?>(null) }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Text(bi(language, "Animation Style", "एनिमेशन स्टाइल"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      styles,
      style,
      { "$it ${bi(language, "Animation", "एनिमेशन")}" },
      { style = it },
    )

    Text(bi(language, "Story Genre", "कहानी की श्रेणी"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(
      genres,
      genre,
      { g ->
        if (language == AppLanguage.HI) {
          when (g) {
            "Funny" -> "मज़ेदार"
            "Emotional" -> "भावुक"
            else -> "शिक्षाप्रद"
          }
        } else g
      },
      { genre = it },
    )

    OutlinedTextField(
      value = characterName,
      onValueChange = { characterName = it },
      label = { Text(bi(language, "Main Character Name (Optional)", "मुख्य पात्र का नाम (वैकल्पिक)")) },
      placeholder = { Text(bi(language, "e.g., Milo the Fox", "उदा: चिंटू या मीरा")) },
      singleLine = true,
      modifier = Modifier.fillMaxWidth(),
    )

    OutlinedTextField(
      value = theme,
      onValueChange = {
        theme = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Story Theme or Lesson", "कहानी का विषय या सीख")) },
      placeholder = { Text(bi(language, "e.g., Saving time with smart planning", "उदा: समय की कद्र और मेहनत")) },
      trailingIcon = {
        if (theme.isNotEmpty()) {
          IconButton(onClick = { theme = "" }) {
            Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
          }
        }
      },
      isError = errorText != null,
      supportingText = errorText?.let { { Text(it) } },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("cartoon_theme_input"),
    )

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Button(
        onClick = {
          if (theme.trim().length < 3) {
            errorText = AppStrings.errorTopicRequired(language)
          } else {
            errorText = null
            scope.launch {
              isGenerating = true
              delay(220)
              story =
                CreatorGenerators.generateCartoonStory(style, genre, theme, characterName, language)
              isGenerating = false
            }
          }
        },
        enabled = !isGenerating,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("cartoon_generate_btn"),
      ) {
        Text(bi(language, "Build Cartoon Story", "कार्टून कहानी बनाएं"), maxLines = 1)
      }
      val currentStory = story
      if (currentStory != null) {
        OutlinedButton(
          onClick = {
            val all =
              buildString {
                appendLine(currentStory.title)
                appendLine("${currentStory.styleLabel} • ${currentStory.genreLabel}")
                appendLine(currentStory.moral)
                appendLine()
                currentStory.scenes.forEach { s ->
                  appendLine("${bi(language, "Scene", "सीन")} ${s.sceneNumber} (${s.setting}): ${s.dialogue}")
                  appendLine("${bi(language, "Prompt", "प्रॉम्प्ट")}: ${s.animationPrompt}")
                  appendLine()
                }
              }
            copyTextToClipboard(context, "Cartoon Story", all, onMessage, language)
          },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(AppStrings.copyAll(language), maxLines = 1)
        }
        OutlinedButton(
          onClick = {
            characterName = ""
            theme = ""
            story = null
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

    val current = story
    SuccessStatusBanner(
      visible = !isGenerating && current != null,
      message = bi(language, "4-scene animated story & prompts ready!", "4-सीन की कार्टून कहानी और प्रॉम्प्ट तैयार हैं!"),
    )

    if (!isGenerating && current == null) {
      EmptyStateCard(
        title = bi(language, "2D/3D Story & Scene Prompts", "2D/3D कहानी और सीन प्रॉम्प्ट"),
        subtitle = bi(language, "Choose 2D or 3D, pick a mood, and enter a theme.", "2D या 3D चुनें, श्रेणी चुनें और विषय लिखें।"),
      )
    } else if (!isGenerating && current != null) {
      Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(current.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
          Text("${current.styleLabel} • ${current.genreLabel}", style = MaterialTheme.typography.labelMedium)
          Spacer(modifier = Modifier.height(6.dp))
          Text(current.moral, style = MaterialTheme.typography.bodySmall)
        }
      }
      current.scenes.forEach { scene ->
        val body =
          "${bi(language, "Setting", "स्थान")}: ${scene.setting}\n\n" +
            "${bi(language, "Narration / Dialogue", "संवाद")}: ${scene.dialogue}\n\n" +
            "${bi(language, "Visual Scene Prompt", "विज़ुअल प्रॉम्प्ट")}:\n${scene.animationPrompt}"
        CopyableResultCard(
          title = bi(language, "Scene ${scene.sceneNumber}", "सीन ${scene.sceneNumber}"),
          content = body,
          language = language,
          onCopied = onMessage,
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VideoPromptMakerView(language: AppLanguage, onMessage: (String) -> Unit) {
  val scope = rememberCoroutineScope()
  val angles = listOf("Medium Close-Up", "Wide Establishing", "Over-the-Shoulder", "Low Angle Hero")
  val movements = listOf("Slow Dolly In", "Smooth Tracking", "Gentle Pan Left", "Static Tripod")
  val lightings = listOf("Warm Golden Hour", "Clean Soft Studio", "Cool Neon Night", "Natural Window Light")

  var character by remember { mutableStateOf("") }
  var scene by remember { mutableStateOf("") }
  var angle by remember { mutableStateOf(angles.first()) }
  var movement by remember { mutableStateOf(movements.first()) }
  var lighting by remember { mutableStateOf(lightings.first()) }
  var errorText by remember { mutableStateOf<String?>(null) }
  var isGenerating by remember { mutableStateOf(false) }
  var output by remember { mutableStateOf<VideoPromptOutput?>(null) }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    OutlinedTextField(
      value = character,
      onValueChange = {
        character = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Character / Subject", "पात्र या मुख्य विषय")) },
      placeholder = { Text(bi(language, "e.g., Young creator filming at a tidy desk", "उदा: साफ डेस्क पर वीडियो रिकॉर्ड करता युवा क्रिएटर")) },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("video_prompt_character"),
    )

    OutlinedTextField(
      value = scene,
      onValueChange = {
        scene = it
        if (errorText != null) errorText = null
      },
      label = { Text(bi(language, "Scene / Environment", "दृश्य या वातावरण")) },
      placeholder = { Text(bi(language, "e.g., Modern sunlit home studio with bookshelf", "उदा: किताबों की शेल्फ वाला रोशन होम स्टूडियो")) },
      isError = errorText != null,
      supportingText = errorText?.let { { Text(it) } },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("video_prompt_scene"),
    )

    Text(bi(language, "Camera Framing", "कैमरा फ्रेमिंग"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(angles, angle, { CreatorGenerators.localizeCameraAngle(it, language) }, { angle = it })

    Text(bi(language, "Camera Movement", "कैमरा मूवमेंट"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(movements, movement, { CreatorGenerators.localizeMovement(it, language) }, { movement = it })

    Text(bi(language, "Lighting & Mood", "लाइटिंग और माहौल"), style = MaterialTheme.typography.labelLarge)
    ChoiceChipRow(lightings, lighting, { CreatorGenerators.localizeLighting(it, language) }, { lighting = it })

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Button(
        onClick = {
          if (character.trim().length < 2 || scene.trim().length < 2) {
            errorText =
              bi(
                language,
                "Please enter both character and scene details.",
                "कृपया पात्र और दृश्य दोनों का विवरण दर्ज करें।",
              )
          } else {
            errorText = null
            scope.launch {
              isGenerating = true
              delay(220)
              output =
                CreatorGenerators.generateVideoPrompt(character, scene, angle, movement, lighting, language)
              isGenerating = false
            }
          }
        },
        enabled = !isGenerating,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("video_prompt_generate_btn"),
      ) {
        Text(bi(language, "Build Video Prompt", "वीडियो प्रॉम्प्ट तैयार करें"), maxLines = 1)
      }
      if (output != null) {
        OutlinedButton(
          onClick = {
            character = ""
            scene = ""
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
      message = bi(language, "Structured video prompt ready!", "वीडियो प्रॉम्प्ट तैयार है!"),
    )

    if (!isGenerating && current == null) {
      EmptyStateCard(
        title = bi(language, "Structured Video Prompt", "संरचित वीडियो प्रॉम्प्ट"),
        subtitle = bi(language, "Describe character & scene, then pick camera and lighting.", "पात्र व दृश्य लिखें और कैमरा व लाइटिंग चुनें।"),
      )
    } else if (!isGenerating && current != null) {
      CopyableResultCard(
        title = bi(language, "Ready Video Prompt", "तैयार वीडियो प्रॉम्प्ट"),
        content = current.mainPrompt,
        language = language,
        onCopied = onMessage,
      )
      CopyableResultCard(
        title = bi(language, "Camera & Negative Guidance", "कैमरा और तकनीकी सुझाव"),
        content = "${current.cameraNotes}\n\n${current.negativeTips}",
        language = language,
        onCopied = onMessage,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ContentIdeasView(
  language: AppLanguage,
  onMessage: (String) -> Unit,
  onScheduleIdea: (PlannerItemEntity) -> Unit,
) {
  val context = LocalContext.current
  val platforms = listOf("All", "YouTube", "Instagram", "Facebook")
  val categories = listOf("All", "Tech", "Education", "Shorts & Reels", "Storytelling", "Productivity", "Finance")

  var search by remember { mutableStateOf("") }
  var selectedPlatform by remember { mutableStateOf("All") }
  var selectedCategory by remember { mutableStateOf("All") }

  val filtered =
    remember(search, selectedPlatform, selectedCategory) {
      val q = search.trim().lowercase()
      CatalogData.contentIdeas.filter { idea ->
        val pOk = selectedPlatform == "All" || idea.platform == selectedPlatform
        val cOk = selectedCategory == "All" || idea.categoryEn == selectedCategory
        val qOk =
          q.isEmpty() ||
            idea.titleEn.lowercase().contains(q) ||
            idea.titleHi.lowercase().contains(q) ||
            idea.hookEn.lowercase().contains(q) ||
            idea.hookHi.lowercase().contains(q)
        pOk && cOk && qOk
      }
    }

  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    OutlinedTextField(
      value = search,
      onValueChange = { search = it },
      placeholder = { Text(bi(language, "Search content ideas...", "कंटेंट आइडिया खोजें...")) },
      leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
      trailingIcon = {
        if (search.isNotEmpty()) {
          IconButton(onClick = { search = "" }) {
            Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
          }
        }
      },
      singleLine = true,
      modifier = Modifier.fillMaxWidth().testTag("ideas_search_input"),
    )

    ChoiceChipRow(
      platforms,
      selectedPlatform,
      { if (it == "All") bi(language, "All Platforms", "सभी प्लेटफॉर्म") else CreatorGenerators.localizePlatform(it, language) },
      { selectedPlatform = it },
    )
    ChoiceChipRow(
      categories,
      selectedCategory,
      { cat ->
        when (cat) {
          "All" -> bi(language, "All Categories", "सभी श्रेणियां")
          "Tech" -> bi(language, "Tech", "टेक")
          "Education" -> bi(language, "Education", "शिक्षा")
          "Shorts & Reels" -> bi(language, "Shorts & Reels", "शॉर्ट्स और रील्स")
          "Storytelling" -> bi(language, "Storytelling", "कहानी")
          "Productivity" -> bi(language, "Productivity", "उत्पादकता")
          "Finance" -> bi(language, "Finance", "वित्त")
          else -> cat
        }
      },
      { selectedCategory = it },
    )

    if (filtered.isEmpty()) {
      EmptyStateCard(
        title = AppStrings.noResultsTitle(language),
        subtitle = AppStrings.noResultsHint(language),
      )
    } else {
      filtered.forEach { idea ->
        val title = bi(language, idea.titleEn, idea.titleHi)
        val hook = bi(language, idea.hookEn, idea.hookHi)
        val format = bi(language, idea.formatEn, idea.formatHi)
        val cat = bi(language, idea.categoryEn, idea.categoryHi)
        val plat = CreatorGenerators.localizePlatform(idea.platform, language)

        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Text(
              text = "$plat • $cat • $format",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = "${bi(language, "Hook", "हुक")}: $hook",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              OutlinedButton(
                onClick = {
                  copyTextToClipboard(
                    context,
                    title,
                    "$title\n${bi(language, "Hook", "हुक")}: $hook",
                    onMessage,
                    language,
                  )
                },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(AppStrings.copy(language), maxLines = 1)
              }
              Button(
                onClick = {
                  onScheduleIdea(
                    PlannerItemEntity(
                      title = title,
                      platform = idea.platform,
                      dayOfWeek = 0,
                      timeSlot = "06:30 PM",
                      status = PlannerStatus.IDEA.name,
                      notes = hook,
                    )
                  )
                },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(bi(language, "Add to Planner", "प्लानर में जोड़ें"), maxLines = 1)
              }
            }
          }
        }
      }
    }
  }
}
