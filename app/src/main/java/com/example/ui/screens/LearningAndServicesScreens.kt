package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.data.local.ConfiguredLinks
import com.example.domain.CatalogData
import com.example.domain.bi
import com.example.ui.components.CheckBulletRow
import com.example.ui.components.PolicyNoticePill
import com.example.ui.components.copyTextToClipboard
import com.example.ui.components.openSafeExternalUrl

@Composable
fun CreatorLearningScreen(
  language: AppLanguage,
  onMessage: (String) -> Unit,
) {
  val context = LocalContext.current

  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        PolicyNoticePill(
          text =
            bi(
              language,
              "Responsible creator education only — no fake earnings claims or shortcuts.",
              "केवल जिम्मेदार क्रिएटर शिक्षा — कोई नकली कमाई का दावा या शॉर्टकट नहीं।",
            ),
          icon = Icons.Rounded.School,
        )
      }

      items(CatalogData.learningGuides, key = { it.id }) { guide ->
        val points = if (language == AppLanguage.HI) guide.keyPointsHi else guide.keyPointsEn
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Surface(
              color = MaterialTheme.colorScheme.primaryContainer,
              shape = RoundedCornerShape(8.dp),
            ) {
              Text(
                text = bi(language, guide.tagEn, guide.tagHi),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = bi(language, guide.titleEn, guide.titleHi),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = bi(language, guide.summaryEn, guide.summaryHi),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(10.dp))
            points.forEach { pt -> CheckBulletRow(pt) }
          }
        }
      }

      item {
        Text(
          text = bi(language, "Official Platform Help Centers", "आधिकारिक प्लेटफॉर्म सहायता केंद्र"),
          style = MaterialTheme.typography.titleLarge,
        )
      }

      items(CatalogData.officialHelpLinks, key = { it.id }) { link ->
        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(modifier = Modifier.weight(1f).padding(end = 10.dp)) {
              Text(
                text = link.platformName,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = bi(language, link.titleEn, link.titleHi),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
              )
              Text(
                text = bi(language, link.descriptionEn, link.descriptionHi),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            OutlinedButton(
              onClick = { openSafeExternalUrl(context, link.url, onMessage, language) },
              modifier = Modifier.minimumInteractiveComponentSize().testTag("help_link_${link.id}"),
            ) {
              Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text(bi(language, "Open", "खोलें"), maxLines = 1)
            }
          }
        }
      }
    }
  }
}

@Composable
fun PremiumServicesScreen(
  language: AppLanguage,
  configuredLinks: ConfiguredLinks,
  onSaveLinks: (ConfiguredLinks) -> Unit,
  onMessage: (String) -> Unit,
) {
  val context = LocalContext.current
  var showConfigDialog by remember { mutableStateOf(false) }

  val bookingUrl = configuredLinks.validBookingUrl()
  val whatsAppUrl = configuredLinks.validWhatsAppUrl()
  val contactEmail = configuredLinks.validEmail()
  val activeContactUrl = bookingUrl ?: whatsAppUrl ?: contactEmail?.let { "mailto:$it" }

  Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
    LazyColumn(
      modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = bi(language, "Creator Services", "क्रिएटर सेवाएं"),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.weight(1f).padding(end = 8.dp),
          )
          OutlinedButton(
            onClick = { showConfigDialog = true },
            modifier = Modifier.minimumInteractiveComponentSize(),
          ) {
            Icon(Icons.Rounded.Settings, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(bi(language, "Contact Setup", "संपर्क सेटअप"), maxLines = 1)
          }
        }
        Spacer(modifier = Modifier.height(8.dp))
        PolicyNoticePill(
          text =
            if (activeContactUrl == null) {
              bi(
                language,
                "Direct booking button stays hidden until a genuine HTTPS booking, WhatsApp, or email contact is configured in Contact Setup. You can copy any service brief right now.",
                "जब तक संपर्क सेटअप में वैध बुकिंग, व्हाट्सएप या ईमेल न जोड़ा जाए, सीधा संपर्क बटन छिपा रहता है। आप सेवा ब्रीफ अभी कॉपी कर सकते हैं।",
              )
            } else {
              bi(
                language,
                "Configured contact channel is active. Tap Contact on any service package below.",
                "कॉन्फ़िगर किया गया संपर्क लिंक सक्रिय है। नीचे किसी भी सेवा पैकेज से संपर्क करें।",
              )
            },
          icon = Icons.Rounded.Lock,
        )
      }

      items(CatalogData.premiumServices, key = { it.id }) { srv ->
        val deliverables = if (language == AppLanguage.HI) srv.deliverablesHi else srv.deliverablesEn
        val title = bi(language, srv.titleEn, srv.titleHi)
        val turnaround = bi(language, srv.turnaroundEn, srv.turnaroundHi)

        Surface(
          shape = MaterialTheme.shapes.medium,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Surface(
              color = MaterialTheme.colorScheme.primaryContainer,
              shape = RoundedCornerShape(8.dp),
            ) {
              Text(
                text = "${bi(language, "Turnaround", "अवधि")}: $turnaround",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = bi(language, srv.subtitleEn, srv.subtitleHi),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(10.dp))
            deliverables.forEach { d -> CheckBulletRow(d) }
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              OutlinedButton(
                onClick = {
                  val brief =
                    if (language == AppLanguage.HI) {
                      "सेवा अनुरोध: $title\nमेरा चैनल/पेज लिंक:\nमेरा विषय:\nपसंदीदा भाषा (हिंदी/अंग्रेज़ी):"
                    } else {
                      "Service Inquiry: $title\nChannel/Page URL:\nNiche/Topic:\nPreferred Language (EN/HI):"
                    }
                  copyTextToClipboard(context, title, brief, onMessage, language)
                },
                modifier = Modifier.weight(1f).minimumInteractiveComponentSize(),
              ) {
                Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(bi(language, "Copy Brief", "ब्रीफ कॉपी"), maxLines = 1, overflow = TextOverflow.Ellipsis)
              }
              if (activeContactUrl != null) {
                Button(
                  onClick = { openSafeExternalUrl(context, activeContactUrl, onMessage, language) },
                  modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("service_contact_${srv.id}"),
                ) {
                  Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(bi(language, "Contact", "संपर्क करें"), maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
              }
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
