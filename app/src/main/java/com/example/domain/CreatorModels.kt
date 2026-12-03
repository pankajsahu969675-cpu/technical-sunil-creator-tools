package com.example.domain

import com.example.data.local.AppLanguage

enum class CreatorToolId {
  CAPTION_GENERATOR,
  HASHTAG_GENERATOR,
  YOUTUBE_TITLE_GENERATOR,
  DESCRIPTION_GENERATOR,
  REEL_SCRIPT_MAKER,
  CARTOON_STORY_MAKER,
  VIDEO_PROMPT_MAKER,
  CONTENT_IDEAS,
  CONTENT_PLANNER,
  PDF_GUIDES,
  CREATOR_LEARNING,
  PREMIUM_SERVICES,
}

enum class ToolCategory {
  WRITING,
  VIDEO_SCRIPT,
  PLANNING,
  RESOURCES,
}

data class CreatorToolMeta(
  val id: CreatorToolId,
  val titleEn: String,
  val titleHi: String,
  val subtitleEn: String,
  val subtitleHi: String,
  val category: ToolCategory,
  val isCoreGenerator: Boolean = true,
)

data class HashtagGroup(
  val groupTitleEn: String,
  val groupTitleHi: String,
  val tags: List<String>,
)

data class YouTubeTitleOutput(
  val titles: List<String>,
  val keywords: List<String>,
)

data class ReelScene(
  val timecode: String,
  val sectionLabelEn: String,
  val sectionLabelHi: String,
  val visualCue: String,
  val spokenLine: String,
  val onScreenText: String,
)

data class CartoonScene(
  val sceneNumber: Int,
  val setting: String,
  val dialogue: String,
  val animationPrompt: String,
)

data class CartoonStoryOutput(
  val title: String,
  val styleLabel: String,
  val genreLabel: String,
  val moral: String,
  val scenes: List<CartoonScene>,
)

data class VideoPromptOutput(
  val mainPrompt: String,
  val cameraNotes: String,
  val negativeTips: String,
)

data class ContentIdea(
  val id: String,
  val platform: String, // "YouTube", "Instagram", "Facebook"
  val categoryEn: String,
  val categoryHi: String,
  val titleEn: String,
  val titleHi: String,
  val hookEn: String,
  val hookHi: String,
  val formatEn: String,
  val formatHi: String,
)

data class PdfGuide(
  val id: String,
  val titleEn: String,
  val titleHi: String,
  val subtitleEn: String,
  val subtitleHi: String,
  val pageCount: Int,
  val priceLabel: String,
  val formatLabel: String,
  val tocEn: List<String>,
  val tocHi: List<String>,
  val previewExcerptEn: String,
  val previewExcerptHi: String,
)

data class LearningGuide(
  val id: String,
  val tagEn: String,
  val tagHi: String,
  val titleEn: String,
  val titleHi: String,
  val summaryEn: String,
  val summaryHi: String,
  val keyPointsEn: List<String>,
  val keyPointsHi: List<String>,
)

data class OfficialHelpLink(
  val id: String,
  val platformName: String,
  val titleEn: String,
  val titleHi: String,
  val descriptionEn: String,
  val descriptionHi: String,
  val url: String,
)

data class PremiumServiceItem(
  val id: String,
  val titleEn: String,
  val titleHi: String,
  val subtitleEn: String,
  val subtitleHi: String,
  val turnaroundEn: String,
  val turnaroundHi: String,
  val deliverablesEn: List<String>,
  val deliverablesHi: List<String>,
)

fun bi(lang: AppLanguage, en: String, hi: String): String =
  if (lang == AppLanguage.HI) hi else en
