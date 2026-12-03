package com.example.localization

import com.example.data.local.AppLanguage
import com.example.domain.bi

object AppStrings {
  fun brandName(lang: AppLanguage) = bi(lang, "Technical Sunil", "टेक्निकल सुनील")

  fun tagline(lang: AppLanguage) =
    bi(lang, "All Creator Tools in One Place", "सभी क्रिएटर टूल्स एक ही जगह पर")

  fun independentBadge(lang: AppLanguage) =
    bi(
      lang,
      "Independent Creator Toolkit • Not affiliated with YouTube, Instagram, or Facebook",
      "स्वतंत्र क्रिएटर टूलकिट • यूट्यूब, इंस्टाग्राम या फेसबुक से संबद्ध नहीं",
    )

  fun navHome(lang: AppLanguage) = bi(lang, "Home", "होम")
  fun navAllTools(lang: AppLanguage) = bi(lang, "All Tools", "सभी टूल्स")
  fun navPlanner(lang: AppLanguage) = bi(lang, "Planner", "प्लानर")
  fun navStore(lang: AppLanguage) = bi(lang, "PDF Store", "पीडीएफ स्टोर")
  fun navMore(lang: AppLanguage) = bi(lang, "More", "और जानें")

  fun pageLearning(lang: AppLanguage) = bi(lang, "Creator Learning", "क्रिएटर लर्निंग")
  fun pageServices(lang: AppLanguage) = bi(lang, "Premium Services", "प्रीमियम सेवाएं")
  fun pageAbout(lang: AppLanguage) = bi(lang, "About Us", "हमारे बारे में")
  fun pageContact(lang: AppLanguage) = bi(lang, "Contact Us", "संपर्क करें")
  fun pagePrivacy(lang: AppLanguage) = bi(lang, "Privacy Policy", "गोपनीयता नीति")
  fun pageTerms(lang: AppLanguage) = bi(lang, "Terms & Conditions", "नियम और शर्तें")
  fun pageDisclaimer(lang: AppLanguage) = bi(lang, "Disclaimer", "अस्वीकरण")

  fun copy(lang: AppLanguage) = bi(lang, "Copy", "कॉपी करें")
  fun copyAll(lang: AppLanguage) = bi(lang, "Copy All", "सभी कॉपी करें")
  fun copiedMessage(lang: AppLanguage) =
    bi(lang, "Copied to clipboard", "क्लिपबोर्ड पर कॉपी हो गया")
  fun generate(lang: AppLanguage) = bi(lang, "Generate", "तैयार करें")
  fun clear(lang: AppLanguage) = bi(lang, "Clear", "साफ़ करें")
  fun searchPlaceholder(lang: AppLanguage) =
    bi(lang, "Search tools, ideas, or guides...", "टूल्स, आइडिया या गाइड खोजें...")

  fun errorTopicRequired(lang: AppLanguage) =
    bi(lang, "Please enter a topic or keyword (at least 3 characters).", "कृपया कम से कम 3 अक्षरों का विषय या कीवर्ड दर्ज करें।")

  fun errorTitleRequired(lang: AppLanguage) =
    bi(lang, "Please enter a post title.", "कृपया पोस्ट का शीर्षक दर्ज करें।")

  fun errorFieldRequired(lang: AppLanguage, fieldEn: String, fieldHi: String) =
    bi(lang, "Please fill in $fieldEn.", "कृपया $fieldHi भरें।")

  fun errorInvalidUrl(lang: AppLanguage) =
    bi(lang, "Enter a valid https:// URL or leave blank to disable.", "मान्य https:// लिंक दर्ज करें या अक्षम रखने के लिए खाली छोड़ें।")

  fun errorInvalidEmail(lang: AppLanguage) =
    bi(lang, "Enter a valid email address or leave blank.", "मान्य ईमेल पता दर्ज करें या खाली छोड़ें।")

  fun noResultsTitle(lang: AppLanguage) =
    bi(lang, "No matching results", "कोई मिलान नहीं मिला")

  fun noResultsHint(lang: AppLanguage) =
    bi(lang, "Try another keyword or reset your filters.", "कोई अन्य शब्द आज़माएं या फ़िल्टर रीसेट करें।")

  fun dayNames(lang: AppLanguage): List<String> =
    if (lang == AppLanguage.HI) {
      listOf("सोमवार", "मंगलवार", "बुधवार", "गुरुवार", "शुक्रवार", "शनिवार", "रविवार")
    } else {
      listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    }

  fun fullDayNames(lang: AppLanguage): List<String> =
    if (lang == AppLanguage.HI) {
      listOf("सोमवार", "मंगलवार", "बुधवार", "गुरुवार", "शुक्रवार", "शनिवार", "रविवार")
    } else {
      listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    }

  fun aboutSections(lang: AppLanguage): List<Pair<String, String>> =
    if (lang == AppLanguage.HI) {
      listOf(
        "हमारा उद्देश्य" to
          "टेक्निकल सुनील एक व्यावहारिक, ऑफ़लाइन-सक्षम क्रिएटर टूलकिट है जिसे यूट्यूब, इंस्टाग्राम और फेसबुक क्रिएटर्स को रोज़ाना बेहतर स्क्रिप्ट, कैप्शन, टाइटल और कंटेंट प्लान तैयार करने में मदद करने के लिए बनाया गया है।",
        "पारदर्शिता का वादा" to
          "हम कभी भी नकली एनालिटिक्स, फर्जी कमाई के स्क्रीनशॉट या वायरल होने की गारंटी नहीं देते। यह ऐप आपका पासवर्ड या सोशल लॉगिन कभी नहीं मांगता।",
        "ऑफ़लाइन और तेज़" to
          "सभी 12 कोर टूल्स और आपका साप्ताहिक कंटेंट प्लानर सीधे आपके डिवाइस पर सुरक्षित रूप से काम करते हैं — बिना किसी अनिवार्य लॉगिन या पेड एपीआई के।",
      )
    } else {
      listOf(
        "Our Mission" to
          "Technical Sunil is a practical, offline-ready creator toolkit built to help YouTube, Instagram, and Facebook creators draft clearer captions, structured scripts, titles, and weekly content calendars every day.",
        "Transparency Pledge" to
          "We never display fake analytics, fabricated earnings, or viral growth promises. This app never asks for your Facebook, Instagram, or Google passwords.",
        "Local-First & Fast" to
          "All 12 core tools and your weekly Content Planner run cleanly on your device with no mandatory sign-in and no paid third-party AI APIs required.",
      )
    }

  fun privacySections(lang: AppLanguage): List<Pair<String, String>> =
    if (lang == AppLanguage.HI) {
      listOf(
        "1. डेटा संग्रहण और स्थानीय स्टोरेज" to
          "आपका साप्ताहिक कंटेंट प्लानर, भाषा प्राथमिकता (हिन्दी/अंग्रेज़ी) और कॉन्फ़िगर किए गए लिंक केवल आपके डिवाइस के स्थानीय डेटाबेस (Room और DataStore) में सहेजे जाते हैं।",
        "2. कोई पासवर्ड या लॉगिन नहीं" to
          "टेक्निकल सुनील कभी भी आपका फेसबुक, इंस्टाग्राम या यूट्यूब पासवर्ड, एक्सेस टोकन या निजी खाता विवरण एकत्र नहीं करता है।",
        "3. बाहरी लिंक" to
          "आधिकारिक सहायता केंद्र या कॉन्फ़िगर किए गए खरीद/संपर्क लिंक खोलने पर आप आपके डिवाइस के ब्राउज़र का उपयोग करके बाहरी वेबसाइट पर जाते हैं। उनकी गोपनीयता नीतियां अलग होती हैं।",
      )
    } else {
      listOf(
        "1. Local Storage Only" to
          "Your weekly Content Planner entries, language selection (English/Hindi), and any configured checkout or contact URLs are stored locally on your device using Android Room and DataStore.",
        "2. Zero Passwords Collected" to
          "Technical Sunil never asks for, collects, or stores Facebook, Instagram, or YouTube passwords, OAuth tokens, or private account credentials.",
        "3. External Links" to
          "Opening official platform help links or configured checkout/contact URLs launches your device browser. External websites operate under their own privacy policies.",
      )
    }

  fun termsSections(lang: AppLanguage): List<Pair<String, String>> =
    if (lang == AppLanguage.HI) {
      listOf(
        "1. टेम्पलेट उपयोग के अधिकार" to
          "इस ऐप के भीतर जेनरेट किए गए कैप्शन, हैशटैग, टाइटल, स्क्रिप्ट और वीडियो प्रॉम्प्ट को आप अपने व्यक्तिगत या व्यावसायिक सोशल मीडिया चैनलों के लिए संपादित और प्रकाशित कर सकते हैं।",
        "2. कोई परिणाम गारंटी नहीं" to
          "व्यूज, सब्सक्राइबर, फॉलोअर्स या कमाई क्रिएटर की निरंतरता, गुणवत्ता और दर्शकों की रुचि पर निर्भर करते हैं। यह टूल केवल लेखन और योजना बनाने में सहायता करता है।",
        "3. भुगतान और सेवाएं" to
          "डिजिटल पीडीएफ गाइड या प्रीमियम सेवाओं के लिए भुगतान केवल तभी सक्षम होता है जब ऐप मालिक द्वारा वैध HTTPS चेकआउट या संपर्क लिंक कॉन्फ़िगर किया गया हो। कोई नकली भुगतान प्रक्रिया नहीं की जाती है।",
      )
    } else {
      listOf(
        "1. Template Usage" to
          "Captions, hashtags, titles, reel scripts, cartoon stories, and video prompts generated by the local templates may be freely edited and adapted for your channels.",
        "2. No Performance Guarantees" to
          "Reach, views, follower growth, and monetization depend on originality, audience value, and platform policies. Tools in this app assist drafting and planning only.",
        "3. Payments & External Links" to
          "Checkout and booking buttons remain disabled until genuine HTTPS links are configured. This app never simulates payment transactions.",
      )
    }

  fun disclaimerSections(lang: AppLanguage): List<Pair<String, String>> =
    if (lang == AppLanguage.HI) {
      listOf(
        "स्वतंत्र सेवा अस्वीकरण" to
          "टेक्निकल सुनील एक स्वतंत्र क्रिएटर टूलकिट है। यह Meta Platforms, Inc., Facebook, Instagram, Google LLC, या YouTube से संबद्ध, प्रायोजित, या आधिकारिक रूप से जुड़ा हुआ नहीं है।",
        "ब्रांड नामों का उल्लेख" to
          "ऐप के भीतर 'YouTube', 'Instagram' और 'Facebook' जैसे नाम केवल क्रिएटर्स को सही प्रारूप चुनने में मदद करने के लिए वर्णनात्मक संदर्भ के रूप में उपयोग किए जाते हैं।",
        "जिम्मेदार मोनेटाइजेशन" to
          "क्रिएटर लर्निंग अनुभाग में दी गई जानकारी शैक्षिक है। नवीनतम मोनेटाइजेशन नियमों के लिए हमेशा संबंधित प्लेटफॉर्म के आधिकारिक सहायता केंद्र देखें।",
      )
    } else {
      listOf(
        "Independent Service Notice" to
          "Technical Sunil is an independent creator productivity toolkit. It is not affiliated with, endorsed by, sponsored by, or officially connected to Meta Platforms, Inc., Facebook, Instagram, Google LLC, or YouTube.",
        "Descriptive References" to
          "Platform names such as YouTube, Instagram, and Facebook appear solely to help creators format titles, captions, and scripts appropriately for each destination.",
        "Responsible Education" to
          "Monetization guidance in Creator Learning is educational only. Always verify current eligibility rules on the official Help Center links provided.",
      )
    }
}
