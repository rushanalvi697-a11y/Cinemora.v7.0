package com.example.data

import com.example.R
import com.example.model.ContentType
import com.example.model.EpisodeItem
import com.example.model.MediaItem

internal val animeAndKdramaCatalog: List<MediaItem> = listOf(
    MediaItem(
        id = "ani_sintel_eclipse",
        title = "Sintel: Blade of the Eclipse",
        hindiTitle = "सिंटेल: ग्रहण की तलवार",
        tagline = "A lone warrior crosses frozen peaks to rescue her dragon.",
        description = "In this acclaimed dark fantasy anime film dubbed in Hindi, a young swordswoman braves ancient temples and shadow beasts.",
        hindiDescription = "हिंदी डब में इस शानदार फैंटेसी एनिमे में एक युवा योद्धा अपने खोए हुए ड्रैगन साथी को बचाने के लिए खतरनाक यात्रा पर निकलती है।",
        contentType = ContentType.ANIME,
        categories = listOf("Hindi Dubbed Anime", "Fantasy Anime", "Action Anime", "Popular Anime"),
        genres = listOf("Anime", "Fantasy", "Action", "Adventure"),
        searchKeywords = listOf("anime", "hindi dubbed anime", "sintel", "dragon", "fantasy", "action", "एनिमे", "हिंदी डब्ड", "जादुई"),
        releaseYear = 2025,
        durationLabel = "15m • Hindi & Japanese",
        durationMs = 888_000L,
        maturityRating = "UA 13+",
        rating = 9.4f,
        matchPercent = 99,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "Japanese", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Halina Reijn", "Thom Hoffman"),
        director = "Colin Levy",
        posterUrl = StreamUrls.IMG_SINTEL,
        backdropUrl = StreamUrls.IMG_SINTEL,
        fallbackDrawable = R.drawable.img_banner_anime,
        videoUrl = StreamUrls.SINTEL,
        isTrending = true,
        isRecommended = true,
        isFeatured = true,
        episodes = listOf(
            EpisodeItem(
                1, "Ep 1: The Scales of Fire", "एपिसोड 1: आग के पंख", "15m", 888_000L,
                "Sintel begins her quest across the crimson desert.",
                StreamUrls.SINTEL, StreamUrls.IMG_SINTEL
            ),
            EpisodeItem(
                2, "Ep 2: Guardians of Stone", "एपिसोड 2: पत्थर के रक्षक", "12m", 734_000L,
                "An ancient guardian blocks the mountain citadel.",
                StreamUrls.TEARS_OF_STEEL, StreamUrls.IMG_TEARS
            ),
            EpisodeItem(
                3, "Ep 3: Crimson Sakura", "एपिसोड 3: लाल साकुरा", "10m", 596_000L,
                "Memories awaken beneath the eclipse.",
                StreamUrls.BIG_BUCK_BUNNY, StreamUrls.IMG_BBB
            )
        ),
        captions = defaultCaptions(
            "No matter how far, I will find Scales before nightfall.",
            "चाहे जितनी भी दूर जाना पड़े, मैं रात होने से पहले उसे ढूँढ लूँगी।"
        )
    ),
    MediaItem(
        id = "ani_kuro_chronicles",
        title = "Kuroblade: Shadow Ascension",
        hindiTitle = "कुरोब्लेड: छाया का उदय",
        tagline = "Awaken the violet flame within.",
        description = "When cursed eclipses tear open Tokyo's sky, a high-schooler wields a forbidden purple katana in full Hindi audio.",
        hindiDescription = "जब रहस्यमयी ग्रहण शहर के आसमान को चीर देता है, तो एक युवा योद्धा बैंगनी कटाना के साथ राक्षसों का सामना करता है।",
        contentType = ContentType.ANIME,
        categories = listOf("Action Anime", "Hindi Dubbed Anime", "Popular Anime"),
        genres = listOf("Anime", "Shonen", "Action", "Supernatural"),
        searchKeywords = listOf("anime", "action anime", "kuroblade", "shonen", "hindi dubbed", "katana", "एनिमे", "एक्शन"),
        releaseYear = 2025,
        durationLabel = "3 Episodes • Hindi Dub",
        durationMs = 596_000L,
        maturityRating = "UA 16+",
        rating = 9.3f,
        matchPercent = 97,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "Japanese"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Kenji Takahashi", "Aarav Mehta (Hindi)"),
        director = "Haruto Sato",
        posterUrl = StreamUrls.IMG_FUN,
        backdropUrl = StreamUrls.IMG_FUN,
        fallbackDrawable = R.drawable.img_banner_anime,
        videoUrl = StreamUrls.FOR_BIGGER_FUN,
        isTrending = true,
        isRecentlyAdded = true,
        episodes = listOf(
            EpisodeItem(
                1, "Ep 1: Violet Katana", "एपिसोड 1: बैंगनी तलवार", "1m", 60_000L,
                "The eclipse awakens dormant spirit energy.",
                StreamUrls.FOR_BIGGER_FUN, StreamUrls.IMG_FUN
            ),
            EpisodeItem(
                2, "Ep 2: Trial of Flames", "एपिसोड 2: अग्नि परीक्षा", "1m", 15_000L,
                "Facing the Third Division captain on the shrine steps.",
                StreamUrls.FOR_BIGGER_BLAZES, StreamUrls.IMG_BLAZES
            ),
            EpisodeItem(
                3, "Ep 3: Shattered Seal", "एपिसोड 3: टूटा हुआ बंधन", "15m", 888_000L,
                "The crimson sakura blooms as the seal shatters.",
                StreamUrls.SINTEL, StreamUrls.IMG_SINTEL
            )
        ),
        captions = defaultCaptions(
            "Draw your blade—the Eclipse Clan is here!",
            "अपनी तलवार निकालो—ग्रहण कुल आ चुका है!"
        )
    ),
    MediaItem(
        id = "ani_skyward_odyssey",
        title = "Skyward Horizon",
        hindiTitle = "आसमान के पार",
        tagline = "Chart the floating islands beyond the storm.",
        description = "A spirited crew of airship navigators embarks on an unforgettable adventure across floating continents.",
        hindiDescription = "हवाई जहाज़ के निडर नाविकों का एक दल तैरते हुए द्वीपों के पार एक रोमांचक साहसिक यात्रा पर निकलता है।",
        contentType = ContentType.ANIME,
        categories = listOf("Adventure Anime", "Fantasy Anime", "Hindi Dubbed Anime"),
        genres = listOf("Anime", "Adventure", "Fantasy"),
        searchKeywords = listOf("adventure anime", "skyward", "fantasy anime", "hindi anime", "रोमांच", "एनिमे"),
        releaseYear = 2024,
        durationLabel = "2 Episodes • Hindi & JP",
        durationMs = 596_000L,
        maturityRating = "U",
        rating = 8.8f,
        matchPercent = 93,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "Japanese", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Yuki Tanaka", "Riya Sen (Hindi)"),
        director = "Mina Fujimoto",
        posterUrl = StreamUrls.IMG_JOY,
        backdropUrl = StreamUrls.IMG_JOY,
        fallbackDrawable = R.drawable.img_banner_anime,
        videoUrl = StreamUrls.BIG_BUCK_BUNNY,
        isRecentlyAdded = true,
        isRecommended = true,
        episodes = listOf(
            EpisodeItem(
                1, "Ep 1: Wind Compass", "एपिसोड 1: हवा का कम्पास", "10m", 596_000L,
                "Setting sail from the lower cloud harbor.",
                StreamUrls.BIG_BUCK_BUNNY, StreamUrls.IMG_BBB
            ),
            EpisodeItem(
                2, "Ep 2: Emerald Archipelago", "एपिसोड 2: पन्ना द्वीप", "1m", 15_000L,
                "Discovering the forgotten sky ruins.",
                StreamUrls.FOR_BIGGER_JOY, StreamUrls.IMG_JOY
            )
        ),
        captions = defaultCaptions(
            "Raise the sails—we're crossing the cloud wall!",
            "पाल उठाओ—हम बादलों की दीवार पार करने वाले हैं!"
        )
    ),
    MediaItem(
        id = "kd_seoul_rain",
        title = "Midnight on Hangang Bridge",
        hindiTitle = "हैनगांग ब्रिज की आधी रात",
        tagline = "Two strangers. One umbrella. A deadly conspiracy.",
        description = "A prosecutor and a photojournalist cross paths on a rain-slicked Seoul bridge, uncovering secrets linking both their pasts.",
        hindiDescription = "सियोल के बारिश से भीगे पुल पर एक वकील और एक फोटोजर्नलिस्ट की मुलाकात उन्हें एक पुराने षड्यंत्र से जोड़ देती है।",
        contentType = ContentType.K_DRAMA,
        categories = listOf("Hindi Dubbed K-Dramas", "Romance", "Thriller", "Mystery"),
        genres = listOf("K-Drama", "Romance", "Thriller", "Mystery"),
        searchKeywords = listOf("kdrama", "k-drama", "korean drama", "seoul", "romance", "hindi dubbed kdrama", "कोरियाई ड्रामा", "रोमांस", "थ्रिलर"),
        releaseYear = 2025,
        durationLabel = "4 Episodes • Hindi Dub",
        durationMs = 734_000L,
        maturityRating = "UA 13+",
        rating = 9.5f,
        matchPercent = 98,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "Korean", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Park Seo-joon", "Han So-hee", "Lee Dong-wook"),
        director = "Kim Jin-min",
        posterUrl = StreamUrls.IMG_JOY,
        backdropUrl = StreamUrls.IMG_JOY,
        fallbackDrawable = R.drawable.img_banner_kdrama,
        videoUrl = StreamUrls.TEARS_OF_STEEL,
        isTrending = true,
        isRecommended = true,
        isFeatured = true,
        episodes = listOf(
            EpisodeItem(
                1, "Ep 1: Red Umbrella", "एपिसोड 1: लाल छाता", "12m", 734_000L,
                "A chance encounter during Seoul's heaviest monsoon night.",
                StreamUrls.TEARS_OF_STEEL, StreamUrls.IMG_TEARS
            ),
            EpisodeItem(
                2, "Ep 2: Silent Testimony", "एपिसोड 2: खामोश गवाही", "11m", 653_000L,
                "The missing camera roll surfaces at the district court.",
                StreamUrls.ELEPHANTS_DREAM, StreamUrls.IMG_ELEPHANTS
            ),
            EpisodeItem(
                3, "Ep 3: Neon Reflections", "एपिसोड 3: नीयॉन परछाइयाँ", "1m", 15_000L,
                "An anonymous caller warns them not to trust the chief.",
                StreamUrls.FOR_BIGGER_JOY, StreamUrls.IMG_JOY
            ),
            EpisodeItem(
                4, "Ep 4: Dawn Over Seoul", "एपिसोड 4: सियोल की सुबह", "1m", 15_000L,
                "Truth prevails as morning breaks over the river.",
                StreamUrls.FOR_BIGGER_ESCAPES, StreamUrls.IMG_ESCAPES
            )
        ),
        captions = defaultCaptions(
            "Stay under the umbrella—the rain won't stop tonight.",
            "छाते के नीचे रहो—आज रात यह बारिश नहीं थमेगी।"
        )
    ),
    MediaItem(
        id = "kd_viper_protocol",
        title = "Seoul Undercover: Viper",
        hindiTitle = "सियोल अंडरकवर: वाइपर",
        tagline = "Loyalty is fragile in the shadows of Gangnam.",
        description = "An elite Korean action drama in Hindi where a former special-forces agent infiltrates a cyber-cartel to avenge his brother.",
        hindiDescription = "हिंदी में उपलब्ध एक दमदार कोरियन एक्शन ड्रामा जहाँ एक पूर्व कमांडो अपने भाई के लिए अंडरवर्ल्ड से भिड़ जाता है।",
        contentType = ContentType.K_DRAMA,
        categories = listOf("Action", "Thriller", "Hindi Dubbed K-Dramas"),
        genres = listOf("K-Drama", "Action", "Thriller", "Crime"),
        searchKeywords = listOf("kdrama action", "korean action", "hindi dubbed kdrama", "thriller", "viper", "कोरियाई", "एक्शन"),
        releaseYear = 2025,
        durationLabel = "3 Episodes • Hindi & KR",
        durationMs = 47_000L,
        maturityRating = "UA 16+",
        rating = 9.0f,
        matchPercent = 95,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "Korean"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Jung Hae-in", "Kim Go-eun"),
        director = "Park Hoon-jung",
        posterUrl = StreamUrls.IMG_ESCAPES,
        backdropUrl = StreamUrls.IMG_ESCAPES,
        fallbackDrawable = R.drawable.img_banner_kdrama,
        videoUrl = StreamUrls.BULLRUN,
        isRecentlyAdded = true,
        isTrending = true,
        episodes = listOf(
            EpisodeItem(
                1, "Ep 1: Ghost Badge", "एपिसोड 1: भूतिया बैज", "1m", 47_000L,
                "Infiltrating the harbor warehouse under cover of fog.",
                StreamUrls.BULLRUN, StreamUrls.IMG_BULLRUN
            ),
            EpisodeItem(
                2, "Ep 2: Crossfire", "एपिसोड 2: क्रॉसफ़ायर", "1m", 15_000L,
                "A rooftop chase across neon billboards.",
                StreamUrls.FOR_BIGGER_BLAZES, StreamUrls.IMG_BLAZES
            ),
            EpisodeItem(
                3, "Ep 3: Checkmate", "एपिसोड 3: शह और मात", "1m", 15_000L,
                "Exposing the syndicate kingpin live on air.",
                StreamUrls.FOR_BIGGER_MELTDOWNS, StreamUrls.IMG_MELTDOWNS
            )
        ),
        captions = defaultCaptions(
            "Never blow your cover—even when cornered.",
            "चाहे चारों तरफ से घिर जाओ—अपनी पहचान मत खोलना।"
        )
    ),
    MediaItem(
        id = "kd_moonlit_letters",
        title = "Letters from Busan",
        hindiTitle = "बुसान से आई चिट्ठियाँ",
        tagline = "Love written across time and ocean tides.",
        description = "A heartwarming Hindi-dubbed Korean romance mystery where unsent letters found in a seaside café reunite two souls.",
        hindiDescription = "समुद्र किनारे एक कैफ़े में मिली पुरानी चिट्ठियाँ दो अजनबियों को प्यार और रहस्य के अनोखे सफ़र पर ले जाती हैं।",
        contentType = ContentType.K_DRAMA,
        categories = listOf("Romance", "Mystery", "Hindi Dubbed K-Dramas"),
        genres = listOf("K-Drama", "Romance", "Mystery"),
        searchKeywords = listOf("romance kdrama", "love", "busan", "korean romance", "hindi dubbed", "प्यार", "रोमांस", "कोरियाई"),
        releaseYear = 2024,
        durationLabel = "2 Episodes • Hindi Dub",
        durationMs = 596_000L,
        maturityRating = "U",
        rating = 8.9f,
        matchPercent = 94,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "Korean", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Song Kang", "Kim Yoo-jung"),
        director = "Yoon Seok-ho",
        posterUrl = StreamUrls.IMG_SUBARU,
        backdropUrl = StreamUrls.IMG_SUBARU,
        fallbackDrawable = R.drawable.img_banner_kdrama,
        videoUrl = StreamUrls.FOR_BIGGER_JOY,
        isRecommended = true,
        episodes = listOf(
            EpisodeItem(
                1, "Ep 1: First Postmark", "एपिसोड 1: पहली मोहर", "1m", 15_000L,
                "Discovering a box of letters dated 1998.",
                StreamUrls.FOR_BIGGER_JOY, StreamUrls.IMG_JOY
            ),
            EpisodeItem(
                2, "Ep 2: Seaside Promise", "एपिसोड 2: समंदर का वादा", "1m", 30_000L,
                "A reunion at the lighthouse pier.",
                StreamUrls.SUBARU_ADVENTURE, StreamUrls.IMG_SUBARU
            )
        ),
        captions = defaultCaptions(
            "Every envelope carried a promise waiting to be read.",
            "हर लिफ़ाफ़े में एक वादा था जो पढ़े जाने का इंतज़ार कर रहा था।"
        )
    )
)
