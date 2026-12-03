package com.example.domain

import com.example.data.local.AppLanguage

object CreatorGenerators {

  fun localizePlatform(platform: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (platform) {
        "Instagram" -> "इंस्टाग्राम"
        "Facebook" -> "फेसबुक"
        "YouTube" -> "यूट्यूब"
        else -> platform
      }
    } else platform

  fun localizeCategory(category: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (category) {
        "Tech & Tips" -> "टेक और टिप्स"
        "Motivation" -> "प्रेरणा"
        "Business" -> "बिज़नेस"
        "Lifestyle" -> "लाइफस्टाइल"
        "Education" -> "शिक्षा"
        "Comedy" -> "कॉमेडी"
        else -> category
      }
    } else category

  fun localizeAudience(audience: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (audience) {
        "India" -> "इंडिया"
        "USA" -> "USA"
        "Global" -> "ग्लोबल"
        else -> audience
      }
    } else audience

  fun localizeTitleStyle(style: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (style) {
        "How-To / Tutorial" -> "स्टेप-बाय-स्टेप ट्यूटोरियल"
        "Listicle" -> "लिस्ट / मुख्य बिंदु"
        "Review / Case Study" -> "ईमानदार समीक्षा / केस स्टडी"
        "Beginners Guide" -> "शुरुआती गाइड"
        else -> style
      }
    } else style

  fun localizeHookStyle(hook: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (hook) {
        "Problem-First" -> "समस्या से शुरुआत"
        "Myth-Buster" -> "मिथक तोड़ने वाला"
        "Direct Value" -> "सीधी उपयोगी बात"
        else -> hook
      }
    } else hook

  fun localizeCameraAngle(angle: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (angle) {
        "Medium Close-Up" -> "मीडियम क्लोज़-अप"
        "Wide Establishing" -> "वाइड एस्टैब्लिशिंग शॉट"
        "Over-the-Shoulder" -> "ओवर-द-शोल्डर शॉट"
        "Low Angle Hero" -> "लो-एंगल शॉट"
        else -> angle
      }
    } else angle

  fun localizeMovement(movement: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (movement) {
        "Slow Dolly In" -> "धीमा डॉली-इन ज़ूम"
        "Smooth Tracking" -> "स्मूथ ट्रैकिंग शॉट"
        "Gentle Pan Left" -> "हल्का बाएं पैन"
        "Static Tripod" -> "स्थिर ट्राइपॉड शॉट"
        else -> movement
      }
    } else movement

  fun localizeLighting(lighting: String, lang: AppLanguage): String =
    if (lang == AppLanguage.HI) {
      when (lighting) {
        "Warm Golden Hour" -> "सुनहरी गोल्डन ऑवर रोशनी"
        "Clean Soft Studio" -> "साफ सॉफ्ट स्टूडियो लाइटिंग"
        "Cool Neon Night" -> "कूल नियॉन नाइट लुक"
        "Natural Window Light" -> "प्राकृतिक खिड़की की रोशनी"
        else -> lighting
      }
    } else lighting

  fun generateCaptions(
    platform: String,
    category: String,
    topic: String,
    lang: AppLanguage,
  ): List<String> {
    val cleanTopic = topic.trim()
    val catLabel = localizeCategory(category, lang)
    val tagBase = cleanTopic.replace(Regex("[^A-Za-z0-9]"), "").take(18).ifBlank { "CreatorTips" }
    return if (lang == AppLanguage.HI) {
      when (platform) {
        "Instagram" ->
          listOf(
            "1) हुक: क्या आप भी $cleanTopic को आसान तरीके से समझना चाहते हैं? 💡\n\nइस पोस्ट को सेव करें ताकि आप बाद में इसे दोबारा देख सकें। आपकी सबसे बड़ी चुनौती क्या है? कमेंट में बताएं! 👇\n\n#$tagBase #CreatorHindi #InstagramTips",
            "2) $catLabel अपडेट: $cleanTopic पर काम करते समय ये 3 बातें हमेशा याद रखें:\n✅ साफ़ शुरुआत करें\n✅ एक मुख्य बिंदु पर फोकस रखें\n✅ दर्शकों से सवाल पूछें\n\nअपने किसी क्रिएटर दोस्त के साथ शेयर करें! 🔁",
            "3) सच बताएं — $cleanTopic में सबसे ज़्यादा समय किस चीज़ में लगता है? 🤔\nमेरा अनुभव नीचे पढ़ें और अपनी राय कमेंट करें। 👇",
            "4) छोटे कदम, बड़ा फर्क। आज का $catLabel टिप: $cleanTopic को रोज़ सिर्फ 15 मिनट अभ्यास के साथ बेहतर बनाएं। 📌\n\nअगर यह उपयोगी लगा तो ❤️ दबाएं और फॉलो करें!",
            "5) मिनी चेकलिस्ट ($cleanTopic):\n• स्पष्ट लक्ष्य तय करें\n• आसान भाषा में समझाएं\n• अंत में अगला कदम बताएं\n\nक्या आप पार्ट-2 चाहते हैं? 'YES' लिखें! 💬",
          )
        "Facebook" ->
          listOf(
            "1) दोस्तों, आज बात करते हैं $cleanTopic के बारे में। 👇\nअगर आप $catLabel से जुड़े हैं, तो यह एक छोटा सा तरीका आपका काफी समय बचा सकता है। पोस्ट को सेव करें और बताएं कि अगला टॉपिक क्या होना चाहिए?",
            "2) क्या आपने कभी सोचा है कि $cleanTopic में निरंतरता क्यों ज़रूरी है?\nक्योंकि छोटे-छोटे सुधार ही लंबे समय में मजबूत कम्युनिटी बनाते हैं। आपकी क्या राय है? कमेंट में लिखें।",
            "3) $catLabel गाइड: $cleanTopic शुरू करने के 3 व्यावहारिक नियम — बिना किसी झंझट के! पोस्ट पूरा पढ़ें और अपने दोस्तों के साथ शेयर करें।",
            "4) आज का सवाल: $cleanTopic के लिए आप कौन सा तरीका अपनाते हैं? नीचे कमेंट करके बताएं! 💬",
            "5) नई शुरुआत करने वालों के लिए संदेश: $cleanTopic में परफेक्शन का इंतज़ार न करें, आज ही पहला कदम बढ़ाएं। उपयोगी लगे तो पेज को फॉलो जरूर करें। 👍",
          )
        else ->
          listOf(
            "1) आज के वीडियो में हम $cleanTopic को बिल्कुल शुरुआत से और आसान हिंदी में समझेंगे। पूरा वीडियो देखें और कमेंट में अपना सवाल लिखें!",
            "2) $catLabel सीरीज़ — एपिसोड: $cleanTopic। अगर यह जानकारी आपके काम आए तो वीडियो को लाइक और शेयर करना न भूलें।",
            "3) क्या आप $cleanTopic करते समय एक आम गलती कर रहे हैं? आइए इस वीडियो में इसे स्टेप-बाय-स्टेप सुधारते हैं। 👇",
            "4) बिना जटिल शब्दों के $cleanTopic सीखें। टाइमस्टैम्प और ज़रूरी जानकारी नीचे डिस्क्रिप्शन में दिए गए हैं।",
            "5) कम्युनिटी पोस्ट आइडिया: $cleanTopic पर आप अगला विस्तृत वीडियो किस विषय पर देखना चाहते हैं? नीचे कमेंट करें!",
          )
      }
    } else {
      when (platform) {
        "Instagram" ->
          listOf(
            "1) Quick reminder on $cleanTopic: clarity always beats complexity. Save this post for your next $catLabel session and tell me your biggest takeaway below! 👇\n\n#$tagBase #CreatorWorkflow #ContentTips",
            "2) Three habits that make $cleanTopic easier every week:\n• Start with a clear single point\n• Keep visuals uncluttered\n• End with one honest question\n\nShare this with a fellow creator! 🔁",
            "3) Let's be real — what is the hardest part of $cleanTopic for you right now? Drop your answer in the comments so we can cover it next. 💬",
            "4) Small daily progress adds up. Here is a simple $catLabel framework for $cleanTopic you can try today in under 15 minutes. 📌",
            "5) Mini Checklist for $cleanTopic:\n✅ Clear opening hook\n✅ Practical example\n✅ Simple next step\n\nWant Part 2? Comment 'PART 2' below!",
          )
        "Facebook" ->
          listOf(
            "1) Let's talk practically about $cleanTopic today. If you create in the $catLabel space, try simplifying your opening message first. What has worked best for your page lately?",
            "2) Consistency in $cleanTopic comes from a repeatable system, not guesswork. Save this post and share it with someone building their page this month.",
            "3) Beginner-friendly breakdown of $cleanTopic: focus on solving one real question per post and replying to every thoughtful comment.",
            "4) Quick community check-in: when working on $cleanTopic, do you prefer step-by-step checklists or short video demos? Let us know below!",
            "5) You don't need expensive gear to improve your $cleanTopic posts — good lighting, clear audio, and honest storytelling go a long way.",
          )
        else ->
          listOf(
            "1) In this video, we break down $cleanTopic step by step with practical examples for $catLabel creators. Drop your questions in the comments!",
            "2) Stop overcomplicating $cleanTopic — here is a clean workflow you can apply immediately. Check the chapters below to jump to any section.",
            "3) Community Poll / Post: What part of $cleanTopic should we cover in our next deep-dive video? Share your topic below!",
            "4) A realistic look at $cleanTopic: what works, what to avoid, and how to stay consistent without burning out.",
            "5) New $catLabel guide is live! Watch till the end for the full checklist on $cleanTopic.",
          )
      }
    }
  }

  fun generateHashtags(audience: String, topic: String, lang: AppLanguage): List<HashtagGroup> {
    val words =
      topic
        .trim()
        .split(Regex("\\s+"))
        .map { it.replace(Regex("[^A-Za-z0-9]"), "") }
        .filter { it.length >= 2 }
    val joined = words.joinToString("").ifBlank { "CreatorTips" }.take(24)
    val firstWord = words.firstOrNull()?.replaceFirstChar { it.uppercase() } ?: "Content"
    val audienceHi = localizeAudience(audience, AppLanguage.HI)

    val nicheTags =
      listOf(
        "#$joined",
        "#${firstWord}Tips",
        "#${firstWord}Guide",
        "#${firstWord}Ideas",
        "#Learn$firstWord",
        "#${firstWord}Workflow",
      ).distinct()

    val regionTags =
      when (audience) {
        "India" ->
          listOf(
            "#IndianCreators",
            "#HindiCreators",
            "#CreatorIndia",
            "#DigitalIndia",
            "#DesiCreators",
            "#TechHindi",
          )
        "USA" ->
          listOf(
            "#USCreators",
            "#CreatorEconomy",
            "#SmallCreator",
            "#ContentStrategy",
            "#VideoCreators",
            "#DigitalMarketingTips",
          )
        else ->
          listOf(
            "#GlobalCreators",
            "#ContentCreator",
            "#CreatorCommunity",
            "#VideoProduction",
            "#SocialMediaTips",
            "#CreatorToolkit",
          )
      }

    val formatTags =
      listOf(
        "#ReelsAndShorts",
        "#VideoEditingTips",
        "#Storytelling",
        "#CreatorLife",
        "#ConsistentCreator",
        "#DailyLearning",
      )

    return listOf(
      HashtagGroup(
        groupTitleEn = "1. Primary Niche Tags ($joined)",
        groupTitleHi = "1. मुख्य विषय हैशटैग ($joined)",
        tags = nicheTags,
      ),
      HashtagGroup(
        groupTitleEn = "2. Audience Region Tags ($audience)",
        groupTitleHi = "2. दर्शक क्षेत्र हैशटैग ($audienceHi)",
        tags = regionTags,
      ),
      HashtagGroup(
        groupTitleEn = "3. Format & Discovery Tags",
        groupTitleHi = "3. फ़ॉर्मेट और डिस्कवरी हैशटैग",
        tags = formatTags,
      ),
    )
  }

  fun generateYouTubeTitles(
    topic: String,
    style: String,
    lang: AppLanguage,
  ): YouTubeTitleOutput {
    val t = topic.trim()
    val titles =
      if (lang == AppLanguage.HI) {
        when (style) {
          "Listicle" ->
            listOf(
              "$t के 5 आसान नियम जो हर क्रिएटर को जानने चाहिए",
              "$t में की जाने वाली 7 आम गलतियां (और उनके सही समाधान)",
              "2026 में $t शुरू करने के 5 व्यावहारिक तरीके",
              "$t के लिए 3 ज़रूरी टूल्स जो आपका समय बचाएंगे",
              "शुरुआती लोगों के लिए $t: 5 स्टेप चेकलिस्ट",
            )
          "Review / Case Study" ->
            listOf(
              "$t का ईमानदार विश्लेषण: क्या यह सच में काम करता है?",
              "मैंने $t को 30 दिन आज़माया — पूरा अनुभव और सीख",
              "$t की पूरी सच्चाई: फायदे, नुकसान और मेरा निष्कर्ष",
              "नए क्रिएटर्स के लिए $t कितना उपयोगी है? पूरी समीक्षा",
              "$t बनाम पारंपरिक तरीका — कौन सा बेहतर है?",
            )
          "Beginners Guide" ->
            listOf(
              "$t क्या है? बिल्कुल शुरुआत से पूरी जानकारी (हिंदी में)",
              "नए क्रिएटर्स के लिए $t गाइड: पहला कदम कैसे उठाएं",
              "$t सीखें आसान भाषा में — स्टेप बाय स्टेप ट्यूटोरियल",
              "ज़ीरो से $t की शुरुआत कैसे करें? संपूर्ण मार्गदर्शन",
              "$t समझने का सबसे सरल तरीका — शुरुआती कोर्स",
            )
          else ->
            listOf(
              "$t कैसे करें? आसान स्टेप-बाय-स्टेप तरीका (2026 गाइड)",
              "कम समय में $t को बेहतर बनाने की पूरी प्रक्रिया",
              "$t का सही तरीका: बिना गलती किए पूरा सेटअप सीखें",
              "प्रोफेशनल क्वालिटी के साथ $t कैसे बनाएं?",
              "$t करने से पहले ये बातें ज़रूर समझ लें — पूरी जानकारी",
            )
        }
      } else {
        when (style) {
          "Listicle" ->
            listOf(
              "5 Practical $t Habits Every Creator Should Build",
              "7 Common $t Mistakes (And How to Fix Them Simply)",
              "Top 5 Workflows to Make $t Faster This Week",
              "3 Simple $t Checklists Before You Hit Publish",
              "5 Honest Lessons Learned After Practicing $t",
            )
          "Review / Case Study" ->
            listOf(
              "Honest Breakdown of $t: Pros, Cons & Real Workflow",
              "I Tested This $t System for 30 Days — Here Is What Changed",
              "Is $t Worth Your Time as a Solo Creator?",
              "$t vs Traditional Workflow: Which Fits Beginners Better?",
              "What Nobody Tells You About $t (Practical Review)",
            )
          "Beginners Guide" ->
            listOf(
              "$t for Complete Beginners: Step-by-Step Guide",
              "How to Start $t From Scratch Without Overwhelm",
              "$t Explained Simply: Everything You Need on Day One",
              "Beginner Roadmap for $t (Clear & Practical)",
              "The Simple Setup Guide to $t in 2026",
            )
          else ->
            listOf(
              "How to Do $t Step by Step (Clean & Practical Tutorial)",
              "How I Plan and Execute $t Without Burnout",
              "Build a Repeatable $t Workflow in Under 20 Minutes",
              "How to Improve Your $t Quality With Zero Extra Gear",
              "Complete $t Walkthrough From Idea to Final Post",
            )
        }
      }

    val baseLower = t.lowercase()
    val keywords =
      if (lang == AppLanguage.HI) {
        listOf(
          "$t हिंदी में",
          "$t कैसे करें",
          "$t ट्यूटोरियल",
          "$t गाइड 2026",
          "क्रिएटर टिप्स हिंदी",
          "$t शुरुआती गाइड",
          "टेक्निकल सुनील टिप्स",
          "$t चेकलिस्ट",
        )
      } else {
        listOf(
          "$baseLower tutorial",
          "how to $baseLower",
          "$baseLower for beginners",
          "$baseLower workflow 2026",
          "$baseLower tips",
          "content creator guide",
          "$baseLower checklist",
          "$baseLower step by step",
        )
      }

    return YouTubeTitleOutput(titles = titles, keywords = keywords)
  }

  fun generateDescription(
    platform: String,
    topic: String,
    includeCta: Boolean,
    customCta: String,
    lang: AppLanguage,
  ): String {
    val t = topic.trim()
    val platLabel = localizePlatform(platform, lang)
    val ctaLine =
      if (!includeCta) {
        ""
      } else {
        val cleaned = customCta.trim()
        if (lang == AppLanguage.HI) {
          "\n\n👉 अगला कदम: " +
            (if (cleaned.isNotEmpty()) cleaned else "अगर यह जानकारी उपयोगी लगी हो तो फॉलो/सब्सक्राइब करें और कमेंट में अपना सवाल पूछें।")
        } else {
          "\n\n👉 Next Step: " +
            (if (cleaned.isNotEmpty()) cleaned else "If this helped you, subscribe or follow for weekly practical breakdowns and leave your questions below.")
        }
      }

    return if (lang == AppLanguage.HI) {
      when (platform) {
        "YouTube" ->
          """
          इस वीडियो में हम "$t" को सरल, व्यावहारिक और चरण-दर-चरण तरीके से समझेंगे।

          📌 इस वीडियो में आप सीखेंगे:
          • $t की सही शुरुआत कैसे करें
          • आम गलतियों से कैसे बचें
          • बेहतर क्वालिटी के लिए एक आसान चेकलिस्ट

          ⏱️ टाइमस्टैम्प:
          00:00 परिचय
          00:45 मुख्य समस्या और संदर्भ
          02:10 स्टेप-बाय-स्टेप तरीका
          05:00 सारांश और चेकलिस्ट$ctaLine

          ℹ️ नोट: यह सामग्री केवल शैक्षिक और जानकारी के उद्देश्य से है।
          """.trimIndent()
        else ->
          """
          विषय: $t ($platLabel पोस्ट)

          आज की पोस्ट में हमने "$t" के सबसे ज़रूरी बिंदुओं को संक्षेप में समझाया है ताकि आप तुरंत अभ्यास शुरू कर सकें।

          मुख्य बिंदु:
          1) एक स्पष्ट संदेश से शुरुआत करें
          2) दर्शकों के काम की जानकारी पहले दें
          3) नियमित अभ्यास और सुधार जारी रखें$ctaLine
          """.trimIndent()
      }
    } else {
      when (platform) {
        "YouTube" ->
          """
          In this video, we walk through "$t" in a clear, step-by-step format so you can apply it right away.

          📌 What You Will Learn:
          • How to structure $t from the start
          • Common mistakes to avoid while creating
          • A repeatable checklist you can reuse every week

          ⏱️ Chapters:
          00:00 Introduction
          00:45 Context & Common Pitfalls
          02:10 Step-by-Step Walkthrough
          05:00 Summary & Checklist$ctaLine

          ℹ️ Educational notice: Results vary with consistency and audience fit.
          """.trimIndent()
        else ->
          """
          Topic: $t ($platLabel Post)

          Here is a focused breakdown of "$t" designed for busy creators who want practical clarity without fluff.

          Key Takeaways:
          1) Lead with one clear idea
          2) Keep examples relatable and specific
          3) Stay consistent with your weekly schedule$ctaLine
          """.trimIndent()
      }
    }
  }

  fun generateReelScript(
    durationSec: Int,
    topic: String,
    hookStyle: String,
    lang: AppLanguage,
  ): List<ReelScene> {
    val t = topic.trim()
    val hookHi = localizeHookStyle(hookStyle, AppLanguage.HI)
    return if (lang == AppLanguage.HI) {
      when (durationSec) {
        15 ->
          listOf(
            ReelScene(
              "00–03s",
              "Hook ($hookStyle)",
              "हुक ($hookHi)",
              "कैमरे की ओर सीधे देखते हुए तेज़ ऊर्जा से बोलें, हाथ से संकेत करें।",
              "अगर आप $t कर रहे हैं, तो अगले 10 सेकंड में यह एक गलती सुधार लें!",
              "$t: 1 बड़ी गलती",
            ),
            ReelScene(
              "03–11s",
              "Core Tip",
              "मुख्य टिप",
              "स्क्रीन पर सरल उदाहरण या पॉइंट दिखाएं (क्लोज़-अप कट)।",
              "ज़्यादातर क्रिएटर्स शुरुआत में ही उलझ जाते हैं। इसकी जगह पहले मुख्य परिणाम दिखाएं और फिर 1 छोटा स्टेप समझाएं।",
              "पहले नतीजा, फिर स्टेप",
            ),
            ReelScene(
              "11–15s",
              "CTA Outro",
              "CTA / समापन",
              "मुस्कुराते हुए नोटबुक या स्क्रीन की ओर इशारा करें।",
              "इसे सेव करें और पार्ट-2 के लिए फॉलो बटन दबाएं!",
              "सेव करें • फॉलो करें",
            ),
          )
        30 ->
          listOf(
            ReelScene(
              "00–04s",
              "Hook ($hookStyle)",
              "हुक ($hookHi)",
              "डायनामिक ज़ूम-इन शॉट, बोल्ड टेक्स्ट ऊपर।",
              "$t को आसान बनाने का सबसे सरल तरीका जो कोई शुरुआत में नहीं बताता।",
              "$t आसान तरीका",
            ),
            ReelScene(
              "04–12s",
              "Problem",
              "समस्या",
              "B-roll या स्क्रीन रिकॉर्डिंग दिखाएं।",
              "हम अक्सर बिना प्लान के शुरू कर देते हैं, जिससे समय बर्बाद होता है और संदेश अस्पष्ट रहता है।",
              "बिना प्लान = समय की बर्बादी",
            ),
            ReelScene(
              "12–24s",
              "Solution",
              "समाधान (3 बिंदु)",
              "उंगलियों पर 1, 2, 3 गिनते हुए तेज़ कट्स।",
              "नंबर 1: एक साफ़ हुक लिखें। नंबर 2: हर सीन छोटा रखें। नंबर 3: अंत में स्पष्ट सवाल पूछें।",
              "1. हुक  2. छोटे सीन  3. सवाल",
            ),
            ReelScene(
              "24–30s",
              "CTA",
              "CTA",
              "आरामदायक क्लोज़-अप।",
              "अगला विषय किस पर चाहते हैं? कमेंट में लिखें और इस रील को सेव करें।",
              "कमेंट में विषय बताएं 👇",
            ),
          )
        else ->
          listOf(
            ReelScene(
              "00–05s",
              "Hook ($hookStyle)",
              "हुक ($hookHi)",
              "फ्रेम में तेज़ एंट्री या प्रॉप्स के साथ ध्यान खींचें।",
              "$t सीखने में घंटों लगाने की ज़रूरत नहीं — अगले 60 सेकंड में पूरा रोडमैप समझें।",
              "60s में $t रोडमैप",
            ),
            ReelScene(
              "05–18s",
              "Context",
              "संदर्भ और गलती",
              "डेस्क सेटअप या वर्कफ़्लो का वाइड शॉट।",
              "अधिकांश लोग सिर्फ़ टूल्स के पीछे भागते हैं, जबकि असली फर्क साफ़ स्क्रिप्ट और स्थिरता से आता है।",
              "साफ़ स्क्रिप्ट > महंगे टूल्स",
            ),
            ReelScene(
              "18–45s",
              "Breakdown",
              "स्टेप-बाय-स्टेप तरीका",
              "3 अलग-अलग एंगल से 3 स्टेप्स दिखाएं।",
              "स्टेप 1: दर्शकों की एक समस्या चुनें। स्टेप 2: 20 सेकंड में उदाहरण दें। स्टेप 3: हर क्लिप में सबटाइटल जोड़ें ताकि बिना आवाज़ के भी समझ आए।",
              "स्टेप 1 • स्टेप 2 • स्टेप 3",
            ),
            ReelScene(
              "45–60s",
              "CTA",
              "निष्कर्ष और CTA",
              "कैमरे के पास आकर आत्मीयता से बोलें।",
              "आज से एक छोटा प्रयोग शुरू करें। यह वीडियो सेव करें और अपने क्रिएटर दोस्त को भेजें!",
              "सेव और शेयर करें 🔁",
            ),
          )
      }
    } else {
      when (durationSec) {
        15 ->
          listOf(
            ReelScene(
              "00–03s",
              "Hook ($hookStyle)",
              "हुक",
              "Direct eye contact, tight framing, crisp gesture.",
              "If you are creating content on $t, fix this one habit in the next 10 seconds.",
              "$t: 1 Quick Fix",
            ),
            ReelScene(
              "03–11s",
              "Core Tip",
              "मुख्य टिप",
              "Cut to screen demo or clean visual card.",
              "Lead with the clear takeaway first instead of a long intro, then show one quick example.",
              "Takeaway First",
            ),
            ReelScene(
              "11–15s",
              "CTA Outro",
              "CTA",
              "Smile and point gently to save icon.",
              "Save this for your next shoot and follow for daily creator tips!",
              "Save • Follow",
            ),
          )
        30 ->
          listOf(
            ReelScene(
              "00–04s",
              "Hook ($hookStyle)",
              "हुक",
              "Subtle push-in shot with bold top caption.",
              "Here is the simplest way to structure $t without overthinking.",
              "Simple $t Flow",
            ),
            ReelScene(
              "04–12s",
              "The Problem",
              "समस्या",
              "Over-the-shoulder B-roll of editing or writing.",
              "Most creators stall because they try to explain five ideas in a single short video.",
              "1 Video = 1 Idea",
            ),
            ReelScene(
              "12–24s",
              "3-Step Solution",
              "समाधान",
              "Fast cuts counting 1-2-3 with clean text overlays.",
              "One: state the problem. Two: give one actionable step. Three: close with an honest question.",
              "1. Hook  2. Action  3. Ask",
            ),
            ReelScene(
              "24–30s",
              "CTA",
              "CTA",
              "Friendly close-up shot.",
              "Which step are you trying today? Comment below and save this reel!",
              "Comment Your Step 👇",
            ),
          )
        else ->
          listOf(
            ReelScene(
              "00–05s",
              "Hook ($hookStyle)",
              "हुक",
              "High-energy opening frame in workspace.",
              "You don't need hours to master $t — here is the complete 60-second blueprint.",
              "60s $t Blueprint",
            ),
            ReelScene(
              "05–18s",
              "Context",
              "संदर्भ",
              "Wide shot showing setup and notebook.",
              "Many creators chase fancy effects before nailing clarity, pacing, and clean audio.",
              "Clarity Over Effects",
            ),
            ReelScene(
              "18–45s",
              "Step-by-Step Breakdown",
              "विस्तार",
              "Alternate talking head and screen B-roll every 5 seconds.",
              "Step 1: pick one audience question. Step 2: show a real example in 20 seconds. Step 3: add readable captions so silent viewers stay engaged.",
              "Step 1 • Step 2 • Step 3",
            ),
            ReelScene(
              "45–60s",
              "Wrap-Up & CTA",
              "CTA",
              "Warm medium close-up.",
              "Try this structure on your very next upload. Save this reel and share it with a creator friend!",
              "Save & Share 🔁",
            ),
          )
      }
    }
  }

  fun generateCartoonStory(
    style2d3d: String,
    genre: String,
    theme: String,
    characterName: String,
    lang: AppLanguage,
  ): CartoonStoryOutput {
    val hero = characterName.trim().ifBlank { if (lang == AppLanguage.HI) "चिंटू" else "Milo" }
    val t = theme.trim()
    val styleTag = if (style2d3d == "3D") "3D stylized animated cinema look" else "2D vibrant flat vector storybook animation"

    return if (lang == AppLanguage.HI) {
      val genreHi =
        when (genre) {
          "Funny" -> "मज़ेदार (कॉमेडी)"
          "Emotional" -> "भावुक (इमोशनल)"
          else -> "शिक्षाप्रद (एजुकेशनल)"
        }
      CartoonStoryOutput(
        title = "$hero और $t की कहानी",
        styleLabel = "$style2d3d एनिमेशन",
        genreLabel = genreHi,
        moral = "सीख: धैर्य, सही योजना और ईमानदार मेहनत से हर मुश्किल आसान हो जाती है।",
        scenes =
          listOf(
            CartoonScene(
              1,
              "सुबह का गाँव / रंगीन कमरा",
              "$hero उत्साह से कहता है: 'आज मैं $t को सबसे अनोखे तरीके से पूरा करूंगा!'",
              "$styleTag, $hero character looking excited in a bright morning room, warm sunlight, expressive face, clean framing, no text.",
            ),
            CartoonScene(
              2,
              "छोटी सी मुसीबत",
              "$hero जल्दबाज़ी में सामान गिरा देता है और सिर खुजाते हुए बोलता है: 'अरे! लगता है मुझे पहले सोचना चाहिए था।'",
              "$styleTag, $hero surrounded by playful messy props looking surprised and comical, soft depth of field, vibrant colors.",
            ),
            CartoonScene(
              3,
              "समझदारी भरा प्रयास",
              "$hero गहरी सांस लेता है, डायरी खोलता है और एक-एक करके $t का हर हिस्सा शांत मन से जोड़ता है।",
              "$styleTag, $hero focused happily at a tidy desk sketching notes, glowing lightbulb moment above head, cozy lighting.",
            ),
            CartoonScene(
              4,
              "सफल समापन",
              "सभी दोस्त ताली बजाते हैं। $hero मुस्कुराता है: 'जल्दबाज़ी नहीं, सही तरीका ही जीत दिलाता है!'",
              "$styleTag, $hero celebrating with friendly cartoon companions in a cheerful sunset park, uplifting atmosphere.",
            ),
          ),
      )
    } else {
      CartoonStoryOutput(
        title = "$hero and the Lesson of $t",
        styleLabel = "$style2d3d Animation",
        genreLabel = genre,
        moral = "Takeaway: Patience, thoughtful planning, and steady effort beat rushing every time.",
        scenes =
          listOf(
            CartoonScene(
              1,
              "Bright Morning Workshop",
              "$hero beams with energy: 'Today is the day I finally master $t in record time!'",
              "$styleTag, $hero character smiling enthusiastically in a colorful morning workshop, soft volumetric light, clean composition.",
            ),
            CartoonScene(
              2,
              "The Unexpected Twist",
              "In a rush, $hero mixes up the steps and freezes: 'Whoa—maybe skipping the plan wasn't so smart!'",
              "$styleTag, $hero looking comically puzzled surrounded by floating papers and props, expressive cartoon eyes, dynamic angle.",
            ),
            CartoonScene(
              3,
              "Calm Turnaround",
              "$hero pauses, takes a deep breath, writes a three-step checklist for $t, and works carefully.",
              "$styleTag, $hero calmly organizing colorful blocks and notes at a wooden desk, warm focused lamp glow, inspiring mood.",
            ),
            CartoonScene(
              4,
              "Heartwarming Finale",
              "Friends gather and cheer as $hero smiles: 'Turns out small, steady steps get you there faster!'",
              "$styleTag, $hero celebrating with cheerful cartoon friends under golden hour sky, joyful expression, crisp detail.",
            ),
          ),
      )
    }
  }

  fun generateVideoPrompt(
    character: String,
    scene: String,
    cameraAngle: String,
    movement: String,
    lighting: String,
    lang: AppLanguage,
  ): VideoPromptOutput {
    val c = character.trim()
    val s = scene.trim()
    val angleHi = localizeCameraAngle(cameraAngle, AppLanguage.HI)
    val moveHi = localizeMovement(movement, AppLanguage.HI)
    val lightHi = localizeLighting(lighting, AppLanguage.HI)
    return if (lang == AppLanguage.HI) {
      VideoPromptOutput(
        mainPrompt =
          "सिनेमैटिक वीडियो सीन: $c, स्थान: $s। कैमरा फ्रेमिंग: $angleHi, कैमरा मूवमेंट: $moveHi। रोशनी और माहौल: $lightHi। यथार्थवादी बनावट, स्वाभाविक गति, हाई डिटेल, स्थिर फोकस, 24fps फिल्म लुक।",
        cameraNotes = "फ़ॉर्मेट सुझाव: 9:16 (रील्स/शॉर्ट्स) या 16:9 (यूट्यूब), शटर स्पीड स्मूथ मोशन के लिए संतुलित रखें।",
        negativeTips = "बचने योग्य तत्व (Negative Tips): धुंधला चेहरा, अत्यधिक तेज़ कट्स, विकृत हाथ, वॉटरमार्क या अतिरिक्त टेक्स्ट ओवरले न जोड़ें।",
      )
    } else {
      VideoPromptOutput(
        mainPrompt =
          "Cinematic shot of $c in $s. Framing: $cameraAngle. Camera motion: $movement. Lighting & atmosphere: $lighting. Crisp natural textures, smooth organic motion, clean color grading, sharp subject focus, 24fps filmic feel.",
        cameraNotes = "Aspect ratio tip: Use 9:16 vertical for Reels/Shorts or 16:9 widescreen for YouTube scenes.",
        negativeTips = "Negative guidance: Avoid blurry faces, jittery motion, distorted hands, harsh flicker, watermarks, or embedded text overlays.",
      )
    }
  }
}
