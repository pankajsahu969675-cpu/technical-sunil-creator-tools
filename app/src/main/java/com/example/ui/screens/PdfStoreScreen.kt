package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.AppLanguage
import com.example.data.local.ConfiguredLinks
import com.example.domain.CatalogData
import com.example.domain.PdfGuide
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.components.CheckBulletRow
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.PolicyNoticePill
import com.example.ui.components.openSafeExternalUrl

@Composable
fun PdfStoreScreen(
  language: AppLanguage,
  configuredLinks: ConfiguredLinks,
  onSaveLinks: (ConfiguredLinks) -> Unit,
  onMessage: (String) -> Unit,
) {
  val context = LocalContext.current
  var query by remember { mutableStateOf("") }
  var previewGuide by remember { mutableStateOf<PdfGuide?>(null) }
  var showConfigDialog by remember { mutableStateOf(false) }

  val filteredGuides =
    remember(query) {
      val q = query.trim().lowercase()
      if (q.isEmpty()) CatalogData.pdfGuides
      else {
        CatalogData.pdfGuides.filter {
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
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Surface(
          shape = MaterialTheme.shapes.large,
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
          Column {
            Image(
              painter = painterResource(id = R.drawable.img_pdf_guides),
              contentDescription = bi(language, "Digital PDF Creator Guides", "डिजिटल पीडीएफ गाइडबुक"),
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxWidth().height(130.dp).clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp)),
            )
            Column(modifier = Modifier.padding(14.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = bi(language, "Creator PDF Store", "क्रिएटर पीडीएफ स्टोर"),
                  style = MaterialTheme.typography.titleLarge,
                  modifier = Modifier.weight(1f).padding(end = 8.dp),
                )
                OutlinedButton(
                  onClick = { showConfigDialog = true },
                  modifier = Modifier.minimumInteractiveComponentSize().testTag("configure_links_btn"),
                ) {
                  Icon(Icons.Rounded.Settings, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(bi(language, "Link Setup", "लिंक सेटअप"), maxLines = 1)
                }
              }
              Spacer(modifier = Modifier.height(8.dp))
              PolicyNoticePill(
                text =
                  bi(
                    language,
                    "Payments are disabled until a genuine HTTPS checkout URL is configured in Link Setup. Sample previews are always free.",
                    "जब तक लिंक सेटअप में वैध HTTPS चेकआउट लिंक न जोड़ा जाए, भुगतान बटन छिपा रहता है। सैंपल प्रीव्यू हमेशा मुफ्त है।",
                  ),
                icon = Icons.Rounded.Lock,
              )
            }
          }
        }
      }

      item {
        OutlinedTextField(
          value = query,
          onValueChange = { query = it },
          placeholder = { Text(bi(language, "Search PDF guides...", "पीडीएफ गाइड खोजें...")) },
          leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
          trailingIcon = {
            if (query.isNotEmpty()) {
              IconButton(onClick = { query = "" }) {
                Icon(Icons.Rounded.Close, contentDescription = AppStrings.clear(language))
              }
            }
          },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("pdf_search_input"),
        )
      }

      if (filteredGuides.isEmpty()) {
        item {
          EmptyStateCard(
            title = AppStrings.noResultsTitle(language),
            subtitle = AppStrings.noResultsHint(language),
          )
        }
      } else {
        items(filteredGuides, key = { it.id }) { guide ->
          val checkoutUrl = configuredLinks.validPdfLink(guide.id)
          Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(
                  color = MaterialTheme.colorScheme.primaryContainer,
                  shape = RoundedCornerShape(8.dp),
                ) {
                  Text(
                    text = "${guide.pageCount} ${bi(language, "Pages", "पेज")} • ${guide.formatLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  )
                }
                Text(
                  text = guide.priceLabel,
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.Bold,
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
                text = bi(language, guide.subtitleEn, guide.subtitleHi),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Spacer(modifier = Modifier.height(12.dp))
              Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                  onClick = { previewGuide = guide },
                  modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("pdf_preview_${guide.id}"),
                ) {
                  Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(bi(language, "Preview Sample", "सैंपल प्रीव्यू"), maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                if (checkoutUrl != null) {
                  Button(
                    onClick = { openSafeExternalUrl(context, checkoutUrl, onMessage, language) },
                    modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("pdf_buy_${guide.id}"),
                  ) {
                    Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(bi(language, "Buy Guide", "खरीदें"), maxLines = 1, overflow = TextOverflow.Ellipsis)
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  val activePreview = previewGuide
  if (activePreview != null) {
    val toc = if (language == AppLanguage.HI) activePreview.tocHi else activePreview.tocEn
    val excerpt = bi(language, activePreview.previewExcerptEn, activePreview.previewExcerptHi)
    AlertDialog(
      onDismissRequest = { previewGuide = null },
      title = { Text(bi(language, activePreview.titleEn, activePreview.titleHi)) },
      text = {
        Column(
          modifier = Modifier.verticalScroll(rememberScrollState()),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Text(
            bi(language, "Table of Contents", "विषय सूची"),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
          )
          toc.forEach { chapter -> CheckBulletRow(chapter) }
          Spacer(modifier = Modifier.height(6.dp))
          Surface(
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = excerpt,
              style = MaterialTheme.typography.bodySmall,
              modifier = Modifier.padding(12.dp),
            )
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { previewGuide = null }) {
          Text(bi(language, "Close", "बंद करें"))
        }
      },
    )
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
fun ConfigureGenuineLinksDialog(
  language: AppLanguage,
  initialLinks: ConfiguredLinks,
  onDismiss: () -> Unit,
  onSave: (ConfiguredLinks) -> Unit,
) {
  var hookUrl by remember { mutableStateOf(initialLinks.pdfCheckoutLinks["guide_hooks"].orEmpty()) }
  var reelUrl by remember { mutableStateOf(initialLinks.pdfCheckoutLinks["guide_reels"].orEmpty()) }
  var seoUrl by remember { mutableStateOf(initialLinks.pdfCheckoutLinks["guide_yt_seo"].orEmpty()) }
  var brandUrl by remember { mutableStateOf(initialLinks.pdfCheckoutLinks["guide_brand_kit"].orEmpty()) }
  var bookingUrl by remember { mutableStateOf(initialLinks.serviceBookingUrl) }
  var whatsappUrl by remember { mutableStateOf(initialLinks.contactWhatsAppUrl) }
  var email by remember { mutableStateOf(initialLinks.contactEmail) }
  var errorText by remember { mutableStateOf<String?>(null) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(bi(language, "Configure Genuine Links", "असली लिंक कॉन्फ़िगर करें")) },
    text = {
      Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Text(
          bi(
            language,
            "Leave fields blank to hide unconfigured purchase/contact buttons. Only valid https:// URLs are accepted.",
            "खरीद/संपर्क बटन छिपाए रखने के लिए खाली छोड़ें। केवल मान्य https:// लिंक ही स्वीकार किए जाएंगे।",
          ),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (errorText != null) {
          Text(errorText.orEmpty(), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
        }
        OutlinedTextField(
          value = hookUrl,
          onValueChange = { hookUrl = it },
          label = { Text(bi(language, "Hooks PDF URL (https://)", "हुक्स पीडीएफ लिंक (https://)")) },
          singleLine = true,
        )
        OutlinedTextField(
          value = reelUrl,
          onValueChange = { reelUrl = it },
          label = { Text(bi(language, "Reels PDF URL (https://)", "रील्स पीडीएफ लिंक (https://)")) },
          singleLine = true,
        )
        OutlinedTextField(
          value = seoUrl,
          onValueChange = { seoUrl = it },
          label = { Text(bi(language, "YouTube SEO PDF URL (https://)", "यूट्यूब SEO पीडीएफ लिंक (https://)")) },
          singleLine = true,
        )
        OutlinedTextField(
          value = brandUrl,
          onValueChange = { brandUrl = it },
          label = { Text(bi(language, "Media Kit PDF URL (https://)", "मीडिया किट पीडीएफ लिंक (https://)")) },
          singleLine = true,
        )
        OutlinedTextField(
          value = bookingUrl,
          onValueChange = { bookingUrl = it },
          label = { Text(bi(language, "Service Booking URL (https://)", "सर्विस बुकिंग लिंक (https://)")) },
          singleLine = true,
        )
        OutlinedTextField(
          value = whatsappUrl,
          onValueChange = { whatsappUrl = it },
          label = { Text(bi(language, "WhatsApp Contact URL (https://)", "व्हाट्सएप संपर्क लिंक (https://)")) },
          singleLine = true,
        )
        OutlinedTextField(
          value = email,
          onValueChange = { email = it },
          label = { Text(bi(language, "Contact Email", "संपर्क ईमेल")) },
          singleLine = true,
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          val urls = listOf(hookUrl, reelUrl, seoUrl, brandUrl, bookingUrl, whatsappUrl)
          val badUrl = urls.any { it.isNotBlank() && !ConfiguredLinks.isValidHttpsUrl(it) }
          val badEmail = email.isNotBlank() && !ConfiguredLinks.isValidEmail(email)
          when {
            badUrl -> errorText = AppStrings.errorInvalidUrl(language)
            badEmail -> errorText = AppStrings.errorInvalidEmail(language)
            else -> {
              onSave(
                ConfiguredLinks(
                  pdfCheckoutLinks =
                    mapOf(
                      "guide_hooks" to hookUrl.trim(),
                      "guide_reels" to reelUrl.trim(),
                      "guide_yt_seo" to seoUrl.trim(),
                      "guide_brand_kit" to brandUrl.trim(),
                    ).filterValues { it.isNotBlank() },
                  serviceBookingUrl = bookingUrl.trim(),
                  contactWhatsAppUrl = whatsappUrl.trim(),
                  contactEmail = email.trim(),
                )
              )
            }
          }
        }
      ) {
        Text(bi(language, "Save Links", "लिंक सहेजें"))
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text(bi(language, "Cancel", "रद्द करें"))
      }
    },
  )
}
