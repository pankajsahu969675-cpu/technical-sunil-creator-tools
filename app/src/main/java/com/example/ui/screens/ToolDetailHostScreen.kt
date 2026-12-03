package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.data.local.PlannerItemEntity
import com.example.domain.CreatorToolId

@Composable
fun ToolDetailHostScreen(
  toolId: CreatorToolId,
  language: AppLanguage,
  onMessage: (String) -> Unit,
  onScheduleIdea: (PlannerItemEntity) -> Unit,
) {
  Box(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth().padding(16.dp)
    ) {
      when (toolId) {
        CreatorToolId.CAPTION_GENERATOR -> CaptionGeneratorView(language, onMessage)
        CreatorToolId.HASHTAG_GENERATOR -> HashtagGeneratorView(language, onMessage)
        CreatorToolId.YOUTUBE_TITLE_GENERATOR -> YouTubeTitleGeneratorView(language, onMessage)
        CreatorToolId.DESCRIPTION_GENERATOR -> DescriptionGeneratorView(language, onMessage)
        CreatorToolId.REEL_SCRIPT_MAKER -> ReelScriptMakerView(language, onMessage)
        CreatorToolId.CARTOON_STORY_MAKER -> CartoonStoryMakerView(language, onMessage)
        CreatorToolId.VIDEO_PROMPT_MAKER -> VideoPromptMakerView(language, onMessage)
        CreatorToolId.CONTENT_IDEAS -> ContentIdeasView(language, onMessage, onScheduleIdea)
        else -> Unit
      }
    }
  }
}
