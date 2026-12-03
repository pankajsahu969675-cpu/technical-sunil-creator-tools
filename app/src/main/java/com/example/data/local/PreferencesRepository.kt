package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

enum class AppLanguage(val code: String, val displayLabel: String) {
  EN("en", "English"),
  HI("hi", "हिन्दी"),
}

data class ConfiguredLinks(
  val pdfCheckoutLinks: Map<String, String> = emptyMap(),
  val serviceBookingUrl: String = "",
  val contactWhatsAppUrl: String = "",
  val contactEmail: String = "",
) {
  fun validPdfLink(guideId: String): String? =
    pdfCheckoutLinks[guideId]?.takeIf { isValidHttpsUrl(it) }

  fun validBookingUrl(): String? = serviceBookingUrl.takeIf { isValidHttpsUrl(it) }

  fun validWhatsAppUrl(): String? = contactWhatsAppUrl.takeIf { isValidHttpsUrl(it) }

  fun validEmail(): String? = contactEmail.takeIf { isValidEmail(it) }

  companion object {
    fun isValidHttpsUrl(url: String): Boolean {
      val trimmed = url.trim()
      return trimmed.startsWith("https://") && trimmed.length > 10 && !trimmed.contains(" ")
    }

    fun isValidEmail(email: String): Boolean {
      val trimmed = email.trim()
      return trimmed.contains("@") && trimmed.contains(".") && !trimmed.contains(" ") && trimmed.length >= 6
    }
  }
}

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "creator_prefs")

class PreferencesRepository(private val context: Context) {

  private object Keys {
    val LANGUAGE = stringPreferencesKey("app_language")
    val BOOKING_URL = stringPreferencesKey("service_booking_url")
    val WHATSAPP_URL = stringPreferencesKey("contact_whatsapp_url")
    val CONTACT_EMAIL = stringPreferencesKey("contact_email")
    fun pdfKey(id: String) = stringPreferencesKey("pdf_link_$id")
  }

  val language: Flow<AppLanguage> =
    context.dataStore.data.map { prefs ->
      if (prefs[Keys.LANGUAGE] == AppLanguage.HI.code) AppLanguage.HI else AppLanguage.EN
    }

  val configuredLinks: Flow<ConfiguredLinks> =
    context.dataStore.data.map { prefs ->
      val pdfIds = listOf("guide_hooks", "guide_reels", "guide_yt_seo", "guide_brand_kit")
      val pdfMap =
        pdfIds.associateWith { id -> prefs[Keys.pdfKey(id)].orEmpty() }.filterValues { it.isNotBlank() }
      ConfiguredLinks(
        pdfCheckoutLinks = pdfMap,
        serviceBookingUrl = prefs[Keys.BOOKING_URL].orEmpty(),
        contactWhatsAppUrl = prefs[Keys.WHATSAPP_URL].orEmpty(),
        contactEmail = prefs[Keys.CONTACT_EMAIL].orEmpty(),
      )
    }

  suspend fun setLanguage(lang: AppLanguage) {
    context.dataStore.edit { prefs -> prefs[Keys.LANGUAGE] = lang.code }
  }

  suspend fun saveConfiguredLinks(links: ConfiguredLinks) {
    context.dataStore.edit { prefs ->
      prefs[Keys.BOOKING_URL] = links.serviceBookingUrl.trim()
      prefs[Keys.WHATSAPP_URL] = links.contactWhatsAppUrl.trim()
      prefs[Keys.CONTACT_EMAIL] = links.contactEmail.trim()
      val pdfIds = listOf("guide_hooks", "guide_reels", "guide_yt_seo", "guide_brand_kit")
      pdfIds.forEach { id ->
        val value = links.pdfCheckoutLinks[id]?.trim().orEmpty()
        prefs[Keys.pdfKey(id)] = value
      }
    }
  }
}
