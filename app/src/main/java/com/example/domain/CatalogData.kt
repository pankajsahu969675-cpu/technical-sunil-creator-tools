package com.example.domain

object CatalogData {

  val allTools: List<CreatorToolMeta> =
    listOf(
      CreatorToolMeta(
        CreatorToolId.CAPTION_GENERATOR,
        "Caption Generator",
        "कैप्शन जेनरेटर",
        "5 tailored captions for FB, IG & YT",
        "FB, IG और YT के लिए 5 बेहतरीन कैप्शन",
        ToolCategory.WRITING,
      ),
      CreatorToolMeta(
        CreatorToolId.HASHTAG_GENERATOR,
        "Hashtag Generator",
        "हैशटैग जेनरेटर",
        "USA, India & Global tag sets",
        "USA, इंडिया और ग्लोबल हैशटैग सेट",
        ToolCategory.WRITING,
      ),
      CreatorToolMeta(
        CreatorToolId.YOUTUBE_TITLE_GENERATOR,
        "YouTube Title Generator",
        "यूट्यूब टाइटल जेनरेटर",
        "5 titles + keyword suggestions",
        "5 आकर्षक टाइटल + कीवर्ड सुझाव",
        ToolCategory.WRITING,
      ),
      CreatorToolMeta(
        CreatorToolId.DESCRIPTION_GENERATOR,
        "Description Generator",
        "डिस्क्रिप्शन जेनरेटर",
        "Structured descriptions + optional CTA",
        "टाइमस्टैम्प और CTA के साथ डिस्क्रिप्शन",
        ToolCategory.WRITING,
      ),
      CreatorToolMeta(
        CreatorToolId.REEL_SCRIPT_MAKER,
        "Reel Script Maker",
        "रील स्क्रिप्ट मेकर",
        "15s, 30s & 60s scene-by-scene scripts",
        "15, 30 और 60 सेकंड की सीन-बाय-सीन स्क्रिप्ट",
        ToolCategory.VIDEO_SCRIPT,
      ),
      CreatorToolMeta(
        CreatorToolId.CARTOON_STORY_MAKER,
        "Cartoon Story Maker",
        "कार्टून स्टोरी मेकर",
        "2D/3D stories & visual scene prompts",
        "2D/3D कहानियां और सीन प्रॉम्प्ट",
        ToolCategory.VIDEO_SCRIPT,
      ),
      CreatorToolMeta(
        CreatorToolId.VIDEO_PROMPT_MAKER,
        "Video Prompt Maker",
        "वीडियो प्रॉम्प्ट मेकर",
        "Camera, motion, character & lighting",
        "कैमरा, मूवमेंट, पात्र और लाइटिंग प्रॉम्प्ट",
        ToolCategory.VIDEO_SCRIPT,
      ),
      CreatorToolMeta(
        CreatorToolId.CONTENT_IDEAS,
        "Content Ideas",
        "कंटेंट आइडियाज़",
        "Filterable topics by niche & platform",
        "कैटेगरी और प्लेटफॉर्म के अनुसार आइडिया",
        ToolCategory.PLANNING,
      ),
      CreatorToolMeta(
        CreatorToolId.CONTENT_PLANNER,
        "Content Planner",
        "कंटेंट प्लानर",
        "Offline weekly calendar (local storage)",
        "साप्ताहिक कैलेंडर (डिवाइस स्टोरेज)",
        ToolCategory.PLANNING,
      ),
      CreatorToolMeta(
        CreatorToolId.PDF_GUIDES,
        "PDF Guides",
        "पीडीएफ गाइड्स",
        "Creator playbooks & sample previews",
        "डिजिटल गाइडबुक और सैंपल प्रीव्यू",
        ToolCategory.RESOURCES,
        isCoreGenerator = false,
      ),
      CreatorToolMeta(
        CreatorToolId.CREATOR_LEARNING,
        "Creator Learning",
        "क्रिएटर लर्निंग",
        "Responsible monetization & official help",
        "सही मोनेटाइजेशन गाइड और आधिकारिक मदद",
        ToolCategory.RESOURCES,
        isCoreGenerator = false,
      ),
      CreatorToolMeta(
        CreatorToolId.PREMIUM_SERVICES,
        "Premium Services",
        "प्रीमियम सेवाएं",
        "Channel setup, caption packs & scripts",
        "चैनल सेटअप, कैप्शन पैक और कस्टम स्क्रिप्ट",
        ToolCategory.RESOURCES,
        isCoreGenerator = false,
      ),
    )

  val contentIdeas: List<ContentIdea> =
    listOf(
      ContentIdea(
        "idea_1",
        "YouTube",
        "Tech",
        "टेक",
        "3 Free Phone Settings That Improve Video Clarity",
        "वीडियो क्वालिटी बेहतर करने वाली 3 फ्री फोन सेटिंग्स",
        "Open with a side-by-side raw vs adjusted clip.",
        "शुरुआत में साधारण बनाम बेहतर सेटिंग का अंतर दिखाएं।",
        "8-Min Tutorial",
        "8-मिनट ट्यूटोरियल",
      ),
      ContentIdea(
        "idea_2",
        "Instagram",
        "Shorts & Reels",
        "शॉर्ट्स और रील्स",
        "My 15-Minute Morning Scripting Routine",
        "मेरा 15-मिनट का मॉर्निंग स्क्रिप्ट रूटीन",
        "Show a blank notebook turning into a 3-point reel hook.",
        "खाली नोटबुक से 3-पॉइंट हुक बनने की तेज़ झलक दिखाएं।",
        "30s Talking Reel",
        "30 सेकंड टॉकिंग रील",
      ),
      ContentIdea(
        "idea_3",
        "Facebook",
        "Education",
        "शिक्षा",
        "How Beginners Can Avoid Copyright Claims Safely",
        "नए क्रिएटर्स कॉपीराइट क्लेम से सुरक्षित कैसे रहें",
        "Ask: Have you ever received an unexpected audio mute?",
        "पूछें: क्या आपके वीडियो पर भी कभी ऑडियो म्यूट आया है?",
        "Carousel + Short Video",
        "कैरोसेल + शॉर्ट वीडियो",
      ),
      ContentIdea(
        "idea_4",
        "YouTube",
        "Productivity",
        "उत्पादकता",
        "Batch-Filming 4 Videos in One Sunday Afternoon",
        "रविवार की दोपहर में 4 वीडियो एक साथ कैसे शूट करें",
        "Show your simple desk timer and shirt-swap checklist.",
        "अपना टाइमर और आसान शूट चेकलिस्ट दिखाकर शुरू करें।",
        "Workflow Vlog",
        "वर्कफ़्लो व्लॉग",
      ),
      ContentIdea(
        "idea_5",
        "Instagram",
        "Storytelling",
        "कहानी",
        "Lesson From My First 10 Uploads (No Fluff)",
        "मेरे पहले 10 अपलोड से मिली असली सीख",
        "Show an honest screenshot of an early thumbnail you improved.",
        "अपने शुरुआती थंबनेल और नए सुधार की तुलना दिखाएं।",
        "45s Story Reel",
        "45 सेकंड स्टोरी रील",
      ),
      ContentIdea(
        "idea_6",
        "Facebook",
        "Finance",
        "वित्त",
        "Tracking Gear Expenses vs Creator Income Cleanly",
        "क्रिएटर खर्च और कमाई का सही हिसाब कैसे रखें",
        "Share a simple 3-column sheet for beginners.",
        "शुरुआती क्रिएटर्स के लिए 3-कॉलम वाला आसान हिसाब बताएं।",
        "Guide Post",
        "गाइड पोस्ट",
      ),
      ContentIdea(
        "idea_7",
        "YouTube",
        "Tech",
        "टेक",
        "Budget Mic Audio Test: Quiet Room vs Window Light",
        "बजट माइक ऑडियो टेस्ट: शांत कमरा बनाम बाहरी शोर",
        "Start speaking without background music so viewers hear the mic.",
        "बिना बैकग्राउंड म्यूजिक के साफ़ आवाज़ से वीडियो शुरू करें।",
        "Comparison Video",
        "तुलनात्मक वीडियो",
      ),
      ContentIdea(
        "idea_8",
        "Instagram",
        "Education",
        "शिक्षा",
        "3 Hook Formulas That Don't Feel Clickbaity",
        "बिना क्लिकबेट के 3 दमदार हुक फॉर्मूले",
        "Display all 3 formulas as crisp on-screen templates.",
        "स्क्रीन पर तीनों फॉर्मूले साफ़ कार्ड में दिखाएं।",
        "15s Carousel / Reel",
        "15 सेकंड रील",
      ),
      ContentIdea(
        "idea_9",
        "Facebook",
        "Storytelling",
        "कहानी",
        "Why Local Language Content Builds Deeper Trust",
        "अपनी भाषा में कंटेंट बनाने से गहरा भरोसा कैसे बनता है",
        "Tell a brief 2-line story about your first supportive comment.",
        "अपने पहले सकारात्मक कमेंट की छोटी कहानी से शुरुआत करें।",
        "Community Story",
        "कम्युनिटी स्टोरी",
      ),
      ContentIdea(
        "idea_10",
        "YouTube",
        "Shorts & Reels",
        "शॉर्ट्स और रील्स",
        "Thumbnail Text Test: 8 Words vs 3 Words",
        "थंबनेल टेक्स्ट टेस्ट: 8 शब्द बनाम 3 शब्द",
        "Show both thumbnail drafts side by side for 3 seconds.",
        "दोनों थंबनेल ड्राफ्ट 3 सेकंड तक पास-पास दिखाएं।",
        "YouTube Short",
        "यूट्यूब शॉर्ट",
      ),
      ContentIdea(
        "idea_11",
        "Instagram",
        "Productivity",
        "उत्पादकता",
        "Weekly Sunday Reset for Solo Creators",
        "अकेले काम करने वाले क्रिएटर्स का संडे रीसेट",
        "Time-lapse clearing desk + planning Monday to Friday.",
        "डेस्क साफ करने और हफ्ते की योजना बनाने का टाइम-लैप्स।",
        "30s Aesthetic Reel",
        "30 सेकंड रील",
      ),
      ContentIdea(
        "idea_12",
        "Facebook",
        "Tech",
        "टेक",
        "5 Free Editing Shortcuts Every Mobile Creator Needs",
        "मोबाइल एडिटिंग के 5 ज़रूरी शॉर्टकट जो समय बचाएं",
        "Demonstrate J-cut / split-cut directly on mobile screen.",
        "मोबाइल स्क्रीन पर कट और ट्रिम करके तुरंत दिखाएं।",
        "Screen Demo",
        "स्क्रीन डेमो",
      ),
    )

  val pdfGuides: List<PdfGuide> =
    listOf(
      PdfGuide(
        id = "guide_hooks",
        titleEn = "101 Honest Video Hooks Playbook",
        titleHi = "101 दमदार वीडियो हुक प्लेबुक",
        subtitleEn = "Open strong in the first 3 seconds without clickbait",
        subtitleHi = "बिना क्लिकबेट के शुरुआती 3 सेकंड में ध्यान खींचें",
        pageCount = 42,
        priceLabel = "₹199 / $4",
        formatLabel = "PDF • Hindi & English",
        tocEn =
          listOf(
            "Chapter 1: Why Viewers Scroll Past Weak Openings",
            "Chapter 2: 35 Problem-First Hook Templates",
            "Chapter 3: 33 Curiosity & Comparison Openers",
            "Chapter 4: 33 Story & Local-Language Hooks",
          ),
        tocHi =
          listOf(
            "अध्याय 1: दर्शक शुरुआती 3 सेकंड में क्यों स्क्रॉल करते हैं",
            "अध्याय 2: 35 समस्या-आधारित हुक टेम्पलेट",
            "अध्याय 3: 33 तुलना और जिज्ञासा वाले ओपनर",
            "अध्याय 4: 33 कहानी और हिंदी देसी हुक",
          ),
        previewExcerptEn =
          "SAMPLE PAGE 7 — The 'One Specific Outcome' Pattern:\nInstead of saying 'Today I will teach editing', open with: 'If your phone videos sound echoey, adjust these 2 mic settings before hitting record.' Notice how the viewer immediately knows who the video is for and what single problem it solves.",
        previewExcerptHi =
          "सैंपल पेज 7 — 'एक स्पष्ट परिणाम' फॉर्मूला:\n'आज मैं एडिटिंग सिखाऊंगा' कहने के बजाय कहें: 'अगर आपके फोन वीडियो में आवाज़ गूंजती है, तो रिकॉर्ड करने से पहले ये 2 सेटिंग बदल लें।' इससे दर्शक को तुरंत समझ आता है कि वीडियो उनके किस काम का है।",
      ),
      PdfGuide(
        id = "guide_reels",
        titleEn = "Bilingual Reel & Short Script Vault",
        titleHi = "द्विभाषी रील और शॉर्ट स्क्रिप्ट वॉल्ट",
        subtitleEn = "40 ready-to-shoot 15s, 30s & 60s script blueprints",
        subtitleHi = "शूट के लिए तैयार 40 हिंदी-अंग्रेज़ी स्क्रिप्ट खाके",
        pageCount = 58,
        priceLabel = "₹249 / $5",
        formatLabel = "PDF • Ready Scripts",
        tocEn =
          listOf(
            "Part 1: 15-Second Rapid Value Frameworks",
            "Part 2: 30-Second Tutorial & Myth-Buster Scripts",
            "Part 3: 60-Second Mini-Documentary Templates",
            "Bonus: B-Roll & Subtitle Checklist",
          ),
        tocHi =
          listOf(
            "भाग 1: 15-सेकंड तेज़ टिप स्क्रिप्ट",
            "भाग 2: 30-सेकंड ट्यूटोरियल और मिथक तोड़ने वाली स्क्रिप्ट",
            "भाग 3: 60-सेकंड मिनी स्टोरी टेम्पलेट",
            "बोनस: B-Roll और सबटाइटल चेकलिस्ट",
          ),
        previewExcerptEn =
          "SAMPLE PAGE 14 — 30s Tutorial Beat Sheet:\n[0-3s] Visual: Close-up holding notebook. Line: 'Stop scripting word-for-word if you freeze on camera.'\n[3-15s] Visual: Show 3 bullet points. Line: 'Write only Hook, 3 Bullets, and Outro.'\n[15-30s] Visual: Natural delivery. Line: 'Try bullet-scripting your next reel and check how natural it sounds.'",
        previewExcerptHi =
          "सैंपल पेज 14 — 30 सेकंड ट्यूटोरियल बीट शीट:\n[0-3s] दृश्य: हाथ में नोटबुक का क्लोज़-अप। लाइन: 'अगर कैमरे के सामने शब्द भूल जाते हैं, तो पूरा पैराग्राफ लिखना बंद करें।'\n[3-15s] दृश्य: सिर्फ 3 बुलेट पॉइंट दिखाएं। लाइन: 'केवल हुक, 3 मुख्य बिंदु और समापन लिखें।'",
      ),
      PdfGuide(
        id = "guide_yt_seo",
        titleEn = "YouTube Search & Packaging Checklist",
        titleHi = "यूट्यूब सर्च और पैकेजिंग चेकलिस्ट",
        subtitleEn = "Title clarity, thumbnail contrast & description structure",
        subtitleHi = "साफ़ टाइटल, थंबनेल कंट्रास्ट और सही डिस्क्रिप्शन संरचना",
        pageCount = 34,
        priceLabel = "₹149 / $3",
        formatLabel = "PDF • Action Checklist",
        tocEn =
          listOf(
            "1. Pre-Upload Keyword Research Without Paid Tools",
            "2. Thumbnail Contrast & 3-Word Readability Rule",
            "3. Chapter Timestamps & Retention Hygiene",
          ),
        tocHi =
          listOf(
            "1. बिना पेड टूल के कीवर्ड रिसर्च कैसे करें",
            "2. थंबनेल कंट्रास्ट और 3-शब्द नियम",
            "3. चैप्टर टाइमस्टैम्प और रिटेंशन चेकलिस्ट",
          ),
        previewExcerptEn =
          "SAMPLE PAGE 5 — The Mobile Thumbnail Squint Test:\nShrink your thumbnail draft down to 15% width on your phone. If you cannot read the text or identify the main subject in under 1 second, simplify the background and reduce text to 3 words.",
        previewExcerptHi =
          "सैंपल पेज 5 — मोबाइल थंबनेल टेस्ट:\nअपने थंबनेल को फोन स्क्रीन पर बहुत छोटा करके देखें। यदि 1 सेकंड में मुख्य विषय और टेक्स्ट साफ न दिखे, तो बैकग्राउंड सरल करें और टेक्स्ट 3 शब्दों तक सीमित रखें।",
      ),
      PdfGuide(
        id = "guide_brand_kit",
        titleEn = "Creator Media Kit & Ethical Collab Guide",
        titleHi = "क्रिएटर मीडिया किट और ब्रांड सहयोग गाइड",
        subtitleEn = "Pitch templates, deliverables list & disclosure rules",
        subtitleHi = "पेशेवर पिच टेम्पलेट और पारदर्शी विज्ञापन नियम",
        pageCount = 28,
        priceLabel = "₹199 / $4",
        formatLabel = "PDF • Templates",
        tocEn =
          listOf(
            "1. One-Page Media Kit Structure",
            "2. Honest Outreach Email Templates",
            "3. Paid Partnership Disclosure & Contract Basics",
          ),
        tocHi =
          listOf(
            "1. वन-पेज मीडिया किट की संरचना",
            "2. ईमानदार ब्रांड आउटरीच ईमेल टेम्पलेट",
            "3. पेड पार्टनरशिप डिस्क्लोज़र और अनुबंध की बुनियादी बातें",
          ),
        previewExcerptEn =
          "SAMPLE PAGE 9 — Ethical Sponsorship Checklist:\nAlways disclose paid collaborations clearly using platform Paid Promotion labels, test products honestly before recommending, and specify revision limits in writing before filming.",
        previewExcerptHi =
          "सैंपल पेज 9 — जिम्मेदार स्पॉन्सरशिप नियम:\nपेड प्रमोशन का स्पष्ट डिस्क्लोज़र हमेशा लगाएं, प्रचार से पहले उत्पाद की खुद जांच करें, और शूट से पहले डिलीवरेबल्स लिखित में तय करें।",
      ),
    )

  val learningGuides: List<LearningGuide> =
    listOf(
      LearningGuide(
        id = "learn_yt_monetization",
        tagEn = "YouTube Basics",
        tagHi = "यूट्यूब नीति",
        titleEn = "Understanding Responsible YouTube Monetization",
        titleHi = "जिम्मेदार यूट्यूब मोनेटाइजेशन को समझें",
        summaryEn =
          "Learn how the YouTube Partner Program evaluates original content, watch-time milestones, and advertiser-friendly guidelines.",
        summaryHi =
          "जानें कि यूट्यूब पार्टनर प्रोग्राम ओरिजिनल कंटेंट, वॉच-टाइम और विज्ञापन-अनुकूल नियमों का मूल्यांकन कैसे करता है।",
        keyPointsEn =
          listOf(
            "Focus on 100% original commentary, tutorials, or storytelling rather than re-uploaded clips.",
            "Track eligibility directly inside official YouTube Studio—avoid third-party 'watch-hour booster' services.",
            "Diversify responsibly: ad revenue, channel memberships, digital PDF guides, and ethical brand sponsorships.",
          ),
        keyPointsHi =
          listOf(
            "दूसरों के क्लिप दोबारा डालने के बजाय 100% ओरिजिनल कमेंट्री, ट्यूटोरियल या कहानी बनाएं।",
            "योग्यता की जांच केवल आधिकारिक YouTube Studio में करें — किसी नकली वॉच-आवर सर्विस का उपयोग न करें।",
            "कमाई के सुरक्षित स्रोत: विज्ञापन, मेंबरशिप, डिजिटल गाइड और ईमानदार ब्रांड कोलैबोरेशन।",
          ),
      ),
      LearningGuide(
        id = "learn_copyright",
        tagEn = "Copyright & Safety",
        tagHi = "कॉपीराइट सुरक्षा",
        titleEn = "Music, Clips & Originality Best Practices",
        titleHi = "म्यूजिक, क्लिप और ओरिजिनलिटी के सुरक्षित नियम",
        summaryEn =
          "Protect your channel and page from strikes or demonetization by using licensed audio and original visuals.",
        summaryHi =
          "लाइसेंस प्राप्त ऑडियो और अपने ओरिजिनल विज़ुअल्स का उपयोग करके अपने चैनल और पेज को स्ट्राइक से बचाएं।",
        keyPointsEn =
          listOf(
            "Use official platform audio libraries (e.g., YouTube Audio Library) for long-form videos.",
            "Keep receipts or license links for any stock footage or fonts used in client or sponsored work.",
            "Never buy views, subscribers, or engagement pods—platforms detect inorganic spikes and penalize reach.",
          ),
        keyPointsHi =
          listOf(
            "लंबे वीडियो के लिए आधिकारिक ऑडियो लाइब्रेरी (जैसे YouTube Audio Library) का ही उपयोग करें।",
            "इस्तेमाल किए गए स्टॉक फुटेज या फ़ॉन्ट के लाइसेंस की जानकारी सुरक्षित रखें।",
            "कभी भी व्यूज़ या फॉलोअर्स न खरीदें — प्लेटफॉर्म नकली एंगेजमेंट पकड़ लेते हैं।",
          ),
      ),
      LearningGuide(
        id = "learn_brand_trust",
        tagEn = "Audience & Ethics",
        tagHi = "भरोसा और नीति",
        titleEn = "Building Long-Term Audience Trust & Disclosures",
        titleHi = "दर्शकों का भरोसा और सही डिस्क्लोज़र नियम",
        summaryEn =
          "Sustainable creator businesses grow on honesty, clear sponsorships, and consistent value.",
        summaryHi =
          "स्थायी क्रिएटर करियर ईमानदारी, स्पष्ट स्पॉन्सरशिप डिस्क्लोज़र और लगातार उपयोगी कंटेंट से बनता है।",
        keyPointsEn =
          listOf(
            "Label sponsored posts clearly with platform Paid Partnership tools and local advertising rules.",
            "Avoid misleading thumbnails or fabricated income claims—trust takes months to build and seconds to lose.",
            "Build an email or community list gradually so you are not dependent on a single algorithm update.",
          ),
        keyPointsHi =
          listOf(
            "पेड स्पॉन्सरशिप को हमेशा प्लेटफॉर्म के आधिकारिक टूल और नियमों के अनुसार स्पष्ट रूप से दिखाएं।",
            "भ्रामक थंबनेल या नकली कमाई के दावों से बचें — दर्शकों का भरोसा आपकी सबसे बड़ी पूंजी है।",
            "धीरे-धीरे अपनी स्वतंत्र कम्युनिटी तैयार करें ताकि आप सिर्फ एक एल्गोरिदम पर निर्भर न रहें।",
          ),
      ),
      LearningGuide(
        id = "learn_fb_ig_safety",
        tagEn = "Account Security",
        tagHi = "खाता सुरक्षा",
        titleEn = "Protecting Your Social Accounts From Scams",
        titleHi = "अपने सोशल अकाउंट को धोखाधड़ी से बचाएं",
        summaryEn =
          "Essential account hygiene for Facebook, Instagram, and YouTube creators handling brand inquiries.",
        summaryHi =
          "ब्रांड ईमेल और कोलैबोरेशन संभालते समय अपने सोशल मीडिया अकाउंट सुरक्षित रखने के ज़रूरी नियम।",
        keyPointsEn =
          listOf(
            "Enable app-based Two-Factor Authentication (2FA) on every social and email account.",
            "Never enter your Facebook or Google password into third-party 'analytics' or 'verification' links.",
            "Verify brand emails carefully and never open unknown .exe or .apk attachments sent as 'contracts'.",
          ),
        keyPointsHi =
          listOf(
            "अपने हर सोशल मीडिया और ईमेल अकाउंट पर टू-फैक्टर ऑथेंटिकेशन (2FA) चालू रखें।",
            "किसी भी तीसरे पक्ष के टूल या 'वेरिफिकेशन' लिंक पर अपना फेसबुक या गूगल पासवर्ड कभी न डालें।",
            "ब्रांड के ईमेल ध्यान से जांचें और अनजान .exe या .apk फाइलें कभी डाउनलोड न करें।",
          ),
      ),
    )

  val officialHelpLinks: List<OfficialHelpLink> =
    listOf(
      OfficialHelpLink(
        "help_yt",
        "YouTube",
        "YouTube Partner & Monetization Help",
        "यूट्यूब पार्टनर और मोनेटाइजेशन सहायता",
        "Official Google Help Center documentation on eligibility and policies.",
        "पात्रता और नीतियों के लिए आधिकारिक गूगल सहायता केंद्र।",
        "https://support.google.com/youtube/answer/72851",
      ),
      OfficialHelpLink(
        "help_ig",
        "Instagram",
        "Instagram Creators Official Help",
        "इंस्टाग्राम क्रिएटर्स आधिकारिक सहायता",
        "Official guidance on creator accounts, monetization tools, and safety.",
        "क्रिएटर अकाउंट, टूल्स और सुरक्षा पर आधिकारिक जानकारी।",
        "https://help.instagram.com/",
      ),
      OfficialHelpLink(
        "help_fb",
        "Facebook",
        "Facebook Creators & Business Help",
        "फेसबुक क्रिएटर्स और बिज़नेस सहायता",
        "Official documentation for creator monetization policies and page security.",
        "क्रिएटर मोनेटाइजेशन नीतियों और पेज सुरक्षा के लिए आधिकारिक मदद।",
        "https://www.facebook.com/business/help",
      ),
    )

  val premiumServices: List<PremiumServiceItem> =
    listOf(
      PremiumServiceItem(
        id = "srv_setup",
        titleEn = "Creator Channel & Page Setup Audit",
        titleHi = "चैनल और पेज सेटअप ऑडिट",
        subtitleEn = "Complete profile optimization, bio, category & visual consistency review",
        subtitleHi = "प्रोफ़ाइल ऑप्टिमाइज़ेशन, बायो, कैटेगरी और ब्रांडिंग समीक्षा",
        turnaroundEn = "3–5 Business Days",
        turnaroundHi = "3–5 कार्य दिवस",
        deliverablesEn =
          listOf(
            "Detailed Hindi or English PDF audit checklist",
            "Bio, About section & keyword structure rewrite",
            "30-day content pillar roadmap tailored to your niche",
          ),
        deliverablesHi =
          listOf(
            "विस्तृत हिंदी या अंग्रेज़ी पीडीएफ ऑडिट चेकलिस्ट",
            "बायो, अबाउट सेक्शन और कीवर्ड संरचना का सुधार",
            "आपके विषय के अनुसार 30-दिन का कंटेंट रोडमैप",
          ),
      ),
      PremiumServiceItem(
        id = "srv_captions",
        titleEn = "Monthly Bilingual Caption Pack",
        titleHi = "मासिक द्विभाषी कैप्शन पैक",
        subtitleEn = "30 custom-written Hindi & English captions with clean hashtag sets",
        subtitleHi = "30 कस्टम हिंदी और अंग्रेज़ी कैप्शन व हैशटैग सेट",
        turnaroundEn = "4–6 Business Days",
        turnaroundHi = "4–6 कार्य दिवस",
        deliverablesEn =
          listOf(
            "30 platform-formatted captions (IG / FB / YT Community)",
            "Curated niche & regional hashtag groups",
            "1 revision round included",
          ),
        deliverablesHi =
          listOf(
            "30 प्लेटफॉर्म-तैयार कैप्शन (IG / FB / YT कम्युनिटी)",
            "विषय और क्षेत्र के अनुसार चुने हुए हैशटैग समूह",
            "1 संशोधन राउंड शामिल",
          ),
      ),
      PremiumServiceItem(
        id = "srv_scripts",
        titleEn = "Custom Reel & Video Scriptwriting",
        titleHi = "कस्टम रील और वीडियो स्क्रिप्ट लेखन",
        subtitleEn = "Scene-by-scene scripts with hooks, visual cues & spoken lines",
        subtitleHi = "हुक, विज़ुअल संकेत और संवाद के साथ सीन-बाय-सीन स्क्रिप्ट",
        turnaroundEn = "2–4 Business Days",
        turnaroundHi = "2–4 कार्य दिवस",
        deliverablesEn =
          listOf(
            "10 custom short-form scripts (15s–60s) or 2 long-form YouTube scripts",
            "On-screen text cues & B-roll suggestions",
            "Written in Hindi, English, or Hinglish per request",
          ),
        deliverablesHi =
          listOf(
            "10 कस्टम शॉर्ट स्क्रिप्ट (15–60 सेकंड) या 2 लंबी यूट्यूब स्क्रिप्ट",
            "ऑन-स्क्रीन टेक्स्ट और B-Roll सुझाव",
            "आपकी पसंद के अनुसार हिंदी, अंग्रेज़ी या हिंग्लिश में",
          ),
      ),
    )
}
