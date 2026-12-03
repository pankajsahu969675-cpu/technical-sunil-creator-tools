package com.example

import com.example.data.local.AppLanguage
import com.example.data.local.ConfiguredLinks
import com.example.data.local.PlannerItemEntity
import com.example.data.local.PlannerPlatform
import com.example.data.local.PlannerStatus
import com.example.domain.CatalogData
import com.example.domain.CreatorGenerators
import com.example.domain.CreatorToolId
import com.example.localization.AppStrings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun bilingualStrings_andLocalizationHelpers_coverAllOptions() {
    for (lang in AppLanguage.entries) {
      assertTrue(AppStrings.brandName(lang).isNotBlank())
      assertTrue(AppStrings.tagline(lang).isNotBlank())
      assertTrue(AppStrings.independentBadge(lang).isNotBlank())
      assertTrue(AppStrings.errorTopicRequired(lang).isNotBlank())
      assertTrue(AppStrings.errorTitleRequired(lang).isNotBlank())
      assertTrue(AppStrings.errorInvalidUrl(lang).isNotBlank())
      assertTrue(AppStrings.errorInvalidEmail(lang).isNotBlank())
      assertEquals(7, AppStrings.dayNames(lang).size)
      assertEquals(7, AppStrings.fullDayNames(lang).size)
      assertTrue(AppStrings.aboutSections(lang).size >= 3)
      assertTrue(AppStrings.privacySections(lang).size >= 3)
      assertTrue(AppStrings.termsSections(lang).size >= 3)
      assertTrue(AppStrings.disclaimerSections(lang).size >= 3)
    }

    assertNotEquals(
      CreatorGenerators.localizePlatform("Instagram", AppLanguage.EN),
      CreatorGenerators.localizePlatform("Instagram", AppLanguage.HI),
    )
    assertNotEquals(
      CreatorGenerators.localizeCategory("Education", AppLanguage.EN),
      CreatorGenerators.localizeCategory("Education", AppLanguage.HI),
    )
    assertNotEquals(
      CreatorGenerators.localizeHookStyle("Problem-First", AppLanguage.EN),
      CreatorGenerators.localizeHookStyle("Problem-First", AppLanguage.HI),
    )
    assertNotEquals(
      CreatorGenerators.localizeCameraAngle("Medium Close-Up", AppLanguage.EN),
      CreatorGenerators.localizeCameraAngle("Medium Close-Up", AppLanguage.HI),
    )
    assertNotEquals(
      CreatorGenerators.localizeMovement("Slow Dolly In", AppLanguage.EN),
      CreatorGenerators.localizeMovement("Slow Dolly In", AppLanguage.HI),
    )
    assertNotEquals(
      CreatorGenerators.localizeLighting("Warm Golden Hour", AppLanguage.EN),
      CreatorGenerators.localizeLighting("Warm Golden Hour", AppLanguage.HI),
    )
  }

  @Test
  fun allGeneratorTools_produceCompleteResultsInBothLanguages() {
    val platforms = listOf("Instagram", "Facebook", "YouTube")
    val audiences = listOf("India", "USA", "Global")
    val ytStyles = listOf("How-To / Tutorial", "Listicle", "Review / Case Study", "Beginners Guide")
    val genres = listOf("Funny", "Emotional", "Educational")

    for (lang in AppLanguage.entries) {
      for (plat in platforms) {
        val captions = CreatorGenerators.generateCaptions(plat, "Tech & Tips", "Smartphone Audio", lang)
        assertEquals(5, captions.size)
        assertTrue(captions.all { it.contains("Smartphone Audio") })

        val descWithCta = CreatorGenerators.generateDescription(plat, "Editing Guide", true, "Subscribe Now", lang)
        assertTrue(descWithCta.contains("Subscribe Now"))

        val descNoCta = CreatorGenerators.generateDescription(plat, "Editing Guide", false, "HiddenCTA", lang)
        assertFalse(descNoCta.contains("HiddenCTA"))
      }

      for (aud in audiences) {
        val hashtags = CreatorGenerators.generateHashtags(aud, "Mobile Photography", lang)
        assertEquals(3, hashtags.size)
        assertTrue(hashtags.all { it.tags.size >= 5 })
      }

      for (style in ytStyles) {
        val ytTitles = CreatorGenerators.generateYouTubeTitles("Home Studio", style, lang)
        assertEquals(5, ytTitles.titles.size)
        assertTrue(ytTitles.keywords.size == 8)
      }

      for (dur in listOf(15, 30, 60)) {
        val script = CreatorGenerators.generateReelScript(dur, "Camera Framing", "Myth-Buster", lang)
        assertTrue(script.size >= 3)
        assertTrue(script.all { it.spokenLine.isNotBlank() && it.visualCue.isNotBlank() && it.onScreenText.isNotBlank() })
      }

      for (genre in genres) {
        val cartoon = CreatorGenerators.generateCartoonStory("2D", genre, "Consistency", "Milo", lang)
        assertEquals(4, cartoon.scenes.size)
        assertTrue(cartoon.title.contains("Milo"))
        assertTrue(cartoon.scenes.all { it.animationPrompt.contains("2D") })
      }

      val prompt =
        CreatorGenerators.generateVideoPrompt(
          character = "Creator",
          scene = "Sunlit Desk",
          cameraAngle = "Wide Establishing",
          movement = "Smooth Tracking",
          lighting = "Natural Window Light",
          lang = lang,
        )
      assertTrue(prompt.mainPrompt.contains("Creator"))
      assertTrue(prompt.mainPrompt.contains("Sunlit Desk"))
      assertTrue(prompt.cameraNotes.isNotBlank())
      assertTrue(prompt.negativeTips.isNotBlank())
    }
  }

  @Test
  fun catalogPlannerModelsAndLinkValidation_areConsistentAndSafe() {
    assertEquals(12, CatalogData.allTools.size)
    assertEquals(CreatorToolId.entries.size, CatalogData.allTools.size)
    assertTrue(CatalogData.allTools.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() })
    assertTrue(CatalogData.contentIdeas.all { it.titleEn.isNotBlank() && it.titleHi.isNotBlank() && it.hookEn.isNotBlank() && it.hookHi.isNotBlank() })
    assertTrue(CatalogData.pdfGuides.all { it.tocEn.isNotEmpty() && it.tocHi.isNotEmpty() && it.previewExcerptEn.isNotBlank() && it.previewExcerptHi.isNotBlank() })
    assertTrue(CatalogData.learningGuides.all { it.keyPointsEn.isNotEmpty() && it.keyPointsHi.isNotEmpty() })
    assertTrue(CatalogData.officialHelpLinks.all { it.url.startsWith("https://") })
    assertTrue(CatalogData.premiumServices.all { it.deliverablesEn.isNotEmpty() && it.deliverablesHi.isNotEmpty() })

    val item =
      PlannerItemEntity(
        title = "Weekly Reel",
        platform = PlannerPlatform.INSTAGRAM.labelEn,
        dayOfWeek = 2,
        timeSlot = "06:30 PM",
        status = PlannerStatus.SCRIPTED.name,
        notes = "Test note",
      )
    assertEquals(2, item.dayOfWeek)
    assertEquals(PlannerStatus.SCRIPTED.name, item.status)

    val empty = ConfiguredLinks()
    assertNull(empty.validPdfLink("guide_hooks"))
    assertNull(empty.validBookingUrl())
    assertNull(empty.validWhatsAppUrl())
    assertNull(empty.validEmail())

    assertFalse(ConfiguredLinks.isValidHttpsUrl("http://insecure.example.com"))
    assertFalse(ConfiguredLinks.isValidHttpsUrl("javascript:alert(1)"))
    assertFalse(ConfiguredLinks.isValidHttpsUrl("https://bad url with spaces.com"))
    assertTrue(ConfiguredLinks.isValidHttpsUrl("https://checkout.example.com/guide"))
    assertFalse(ConfiguredLinks.isValidEmail("bad-email"))
    assertTrue(ConfiguredLinks.isValidEmail("hello@technicalsunil.example"))

    val valid =
      ConfiguredLinks(
        pdfCheckoutLinks = mapOf("guide_hooks" to "https://checkout.example.com/hooks"),
        serviceBookingUrl = "https://cal.example.com/book",
        contactWhatsAppUrl = "https://wa.me/910000000000",
        contactEmail = "hello@technicalsunil.example",
      )
    assertNotNull(valid.validPdfLink("guide_hooks"))
    assertNotNull(valid.validBookingUrl())
    assertNotNull(valid.validWhatsAppUrl())
    assertNotNull(valid.validEmail())
  }
}
