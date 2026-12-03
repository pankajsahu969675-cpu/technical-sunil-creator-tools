package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ContactMail
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.data.local.ConfiguredLinks
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.components.ChoiceChipRow
import com.example.ui.components.IndependentDisclaimerBanner
import com.example.ui.components.PolicyNoticePill
import com.example.ui.components.copyTextToClipboard
import com.example.ui.components.openSafeExternalUrl
import com.example.ui.navigation.Routes

private data class MoreMenuItem(
  val route: String,
  val title: String,
  val subtitle: String,
  val icon: ImageVector,
)

@Composable
fun MoreHubScreen(
  language: AppLanguage,
  configuredLinks: ConfiguredLinks,
  onSaveLinks: (ConfiguredLinks) -> Unit,
  onNavigateRoute: (String) -> Unit,
) {
  var showConfigDialog by remember { mutableStateOf(false) }

  val itemsList =
    listOf(
      MoreMenuItem(
        Routes.CREATOR_LEARNING,
        AppStrings.pageLearning(language),
        bi(language, "Responsible monetization & official help links", "जिम्मेदार मोनेटाइजेशन और आधिकारिक सहायता"),
        Icons.Rounded.School,
      ),
      MoreMenuItem(
        Routes.PREMIUM_SERVICES,
        AppStrings.pageServices(language),
        bi(language, "Channel setup, caption packs & custom scripts", "चैनल सेटअप, कैप्शन पैक और स्क्रिप्ट"),
        Icons.Rounded.SupportAgent,
      ),
      MoreMenuItem(
        Routes.ABOUT,
        AppStrings.pageAbout(language),
        bi(language, "About Technical Sunil & transparency pledge", "टेक्निकल सुनील और पारदर्शिता के बारे में"),
        Icons.Rounded.Info,
      ),
      MoreMenuItem(
        Routes.CONTACT,
        AppStrings.pageContact(language),
        bi(language, "Draft a message or open configured contact channels", "संदेश ड्राफ्ट करें या संपर्क लिंक खोलें"),
        Icons.Rounded.ContactMail,
      ),
      MoreMenuItem(
        Routes.PRIVACY,
        AppStrings.pagePrivacy(language),
        bi(language, "Local-only storage & zero password collection", "स्थानीय स्टोरेज और कोई पासवर्ड संग्रह नहीं"),
        Icons.Rounded.Policy,
      ),
      MoreMenuItem(
        Routes.TERMS,
        AppStrings.pageTerms(language),
        bi(language, "Template usage rights & external links", "टेम्पलेट उपयोग और बाहरी लिंक नियम"),
        Icons.Rounded.Gavel,
      ),
      MoreMenuItem(
        Routes.DISCLAIMER,
        AppStrings.pageDisclaimer(language),
        bi(language, "Independent service disclaimer", "स्वतंत्र सेवा अस्वीकरण"),
        Icons.Rounded.Description,
      ),
    )

  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      item {
        IndependentDisclaimerBanner(language = language) {
          onNavigateRoute(Routes.DISCLAIMER)
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(
          onClick = { showConfigDialog = true },
          modifier = Modifier.fillMaxWidth().minimumInteractiveComponentSize().testTag("more_configure_links_btn"),
        ) {
          Icon(Icons.Rounded.Settings, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            bi(language, "Configure Genuine Checkout & Contact Links", "खरीद और संपर्क लिंक कॉन्फ़िगर करें"),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      items(itemsList, key = { it.route }) { entry ->
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier =
            Modifier.fillMaxWidth()
              .clip(MaterialTheme.shapes.medium)
              .clickable { onNavigateRoute(entry.route) }
              .testTag("more_item_${entry.route}"),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(entry.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(entry.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
              Text(entry.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
          }
        }
      }
    }
  }

  if (showConfigDialog) {
    ConfigureGenuineLinksDialog(
      language = language,
      initialLinks = configuredLinks,
      onDismiss = { showConfigDialog = false },
      onSave = { updated ->
        onSaveLinks(updated)
        showConfigDialog = false
      },
    )
  }
}

@Composable
fun ContactUsScreen(
  language: AppLanguage,
  configuredLinks: ConfiguredLinks,
  onSaveLinks: (ConfiguredLinks) -> Unit,
  onMessage: (String) -> Unit,
) {
  val context = LocalContext.current
  val topics = listOf("Support", "PDF Guides", "Premium Service", "Feedback")
  var name by remember { mutableStateOf("") }
  var topic by remember { mutableStateOf(topics.first()) }
  var message by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }
  var showConfigDialog by remember { mutableStateOf(false) }

  val whatsAppUrl = configuredLinks.validWhatsAppUrl()
  val email = configuredLinks.validEmail()
  val bookingUrl = configuredLinks.validBookingUrl()
  val hasAnyChannel = whatsAppUrl != null || email != null || bookingUrl != null

  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        PolicyNoticePill(
          text =
            bi(
              language,
              "Never share your Facebook, Instagram, or Google password in any contact message.",
              "किसी भी संपर्क संदेश में कभी भी अपना फेसबुक, इंस्टाग्राम या गूगल पासवर्ड साझा न करें।",
            ),
          icon = Icons.Rounded.Lock,
        )
      }

      item {
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                bi(language, "Direct Contact Channels", "प्रत्यक्ष संपर्क माध्यम"),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f).padding(end = 8.dp),
              )
              OutlinedButton(
                onClick = { showConfigDialog = true },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Text(bi(language, "Setup", "सेटअप"), maxLines = 1)
              }
            }

            if (!hasAnyChannel) {
              Text(
                text =
                  bi(
                    language,
                    "No direct WhatsApp, Email, or Booking URL is configured yet. Tap Setup above to add genuine links, or draft and copy your inquiry message below.",
                    "अभी कोई व्हाट्सएप, ईमेल या बुकिंग लिंक कॉन्फ़िगर नहीं है। असली लिंक जोड़ने के लिए ऊपर सेटअप दबाएं, या नीचे अपना संदेश तैयार करके कॉपी करें।",
                  ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            } else {
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (whatsAppUrl != null) {
                  Button(
                    onClick = { openSafeExternalUrl(context, whatsAppUrl, onMessage, language) },
                    modifier = Modifier.weight(1f).minimumInteractiveComponentSize(),
                  ) {
                    Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(bi(language, "WhatsApp", "व्हाट्सएप"), maxLines = 1)
                  }
                }
                if (email != null) {
                  Button(
                    onClick = { openSafeExternalUrl(context, "mailto:$email", onMessage, language) },
                    modifier = Modifier.weight(1f).minimumInteractiveComponentSize(),
                  ) {
                    Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(bi(language, "Email", "ईमेल"), maxLines = 1)
                  }
                }
              }

              if (bookingUrl != null) {
                OutlinedButton(
                  onClick = { openSafeExternalUrl(context, bookingUrl, onMessage, language) },
                  modifier = Modifier.fillMaxWidth().minimumInteractiveComponentSize(),
                ) {
                  Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(bi(language, "Open Booking Calendar", "बुकिंग कैलेंडर खोलें"), maxLines = 1)
                }
              }
            }
          }
        }
      }

      item {
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
              bi(language, "Prepare Your Inquiry Message", "अपना संदेश तैयार करें"),
              style = MaterialTheme.typography.titleMedium,
            )
            ChoiceChipRow(
              items = topics,
              selected = topic,
              labelProvider = { t ->
                if (language == AppLanguage.HI) {
                  when (t) {
                    "Support" -> "सहायता"
                    "PDF Guides" -> "पीडीएफ गाइड"
                    "Premium Service" -> "प्रीमियम सेवा"
                    "Feedback" -> "सुझाव"
                    else -> t
                  }
                } else t
              },
              onSelect = { topic = it },
            )
            OutlinedTextField(
              value = name,
              onValueChange = {
                name = it
                errorText = null
              },
              label = { Text(bi(language, "Your Name *", "आपका नाम *")) },
              singleLine = true,
              modifier = Modifier.fillMaxWidth().testTag("contact_name_input"),
            )
            OutlinedTextField(
              value = message,
              onValueChange = {
                message = it
                errorText = null
              },
              label = { Text(bi(language, "Message Details *", "संदेश विवरण *")) },
              minLines = 3,
              isError = errorText != null,
              supportingText = errorText?.let { { Text(it) } },
              modifier = Modifier.fillMaxWidth().testTag("contact_message_input"),
            )
            Button(
              onClick = {
                if (name.trim().isEmpty() || message.trim().length < 5) {
                  errorText =
                    bi(
                      language,
                      "Please enter your name and a message (at least 5 characters).",
                      "कृपया अपना नाम और कम से कम 5 अक्षरों का संदेश लिखें।",
                    )
                } else {
                  val formatted =
                    if (language == AppLanguage.HI) {
                      "नाम: ${name.trim()}\nविषय: $topic\nसंदेश: ${message.trim()}"
                    } else {
                      "Name: ${name.trim()}\nTopic: $topic\nMessage: ${message.trim()}"
                    }
                  copyTextToClipboard(context, "Contact Draft", formatted, onMessage, language)
                }
              },
              modifier = Modifier.fillMaxWidth().minimumInteractiveComponentSize().testTag("contact_copy_btn"),
            ) {
              Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                bi(language, "Validate & Copy Inquiry Message", "संदेश जांचें और कॉपी करें"),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }
  }

  if (showConfigDialog) {
    ConfigureGenuineLinksDialog(
      language = language,
      initialLinks = configuredLinks,
      onDismiss = { showConfigDialog = false },
      onSave = { updated ->
        onSaveLinks(updated)
        showConfigDialog = false
      },
    )
  }
}

@Composable
fun InfoDocumentScreen(
  title: String,
  sections: List<Pair<String, String>>,
  language: AppLanguage,
) {
  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "${AppStrings.brandName(language)} — ${AppStrings.tagline(language)}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.primary,
        )
      }
      items(sections) { (heading, body) ->
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(heading, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }
        }
      }
    }
  }
}
