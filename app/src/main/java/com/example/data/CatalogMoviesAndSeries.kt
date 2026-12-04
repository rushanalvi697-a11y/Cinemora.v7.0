package com.example.data

import com.example.R
import com.example.model.EpisodeItem
import com.example.model.MediaItem
import com.example.model.TimedCaption
import com.example.model.ContentType

internal object StreamUrls {
    const val TEARS_OF_STEEL = "https://demo.unified-streaming.com/k8s/features/stable/video/tears-of-steel/tears-of-steel.ism/.m3u8"
    const val SINTEL = "https://download.blender.org/durian/trailer/sintel_trailer-720p.mp4"
    const val SINTEL_W3C = "https://media.w3.org/2010/05/sintel/trailer.mp4"
    const val BIG_BUCK_BUNNY = "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4"
    const val BIG_BUCK_BUNNY_HLS = "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"
    const val ELEPHANTS_DREAM = "https://storage.googleapis.com/shaka-demo-assets/angel-one-hls/hls.m3u8"
    const val FOR_BIGGER_BLAZES = "https://storage.googleapis.com/shaka-demo-assets/bbb-dark-truths-hls/hls.m3u8"
    const val FOR_BIGGER_ESCAPES = "https://storage.googleapis.com/shaka-demo-assets/angel-one-hls/hls.m3u8"
    const val FOR_BIGGER_FUN = "https://media.w3.org/2010/05/bunny/trailer.mp4"
    const val FOR_BIGGER_JOY = "https://media.w3.org/2010/05/sintel/trailer.mp4"
    const val FOR_BIGGER_MELTDOWNS = "https://storage.googleapis.com/shaka-demo-assets/bbb-dark-truths-hls/hls.m3u8"
    const val SUBARU_ADVENTURE = "https://download.blender.org/durian/trailer/sintel_trailer-720p.mp4"
    const val BULLRUN = "https://demo.unified-streaming.com/k8s/features/stable/video/tears-of-steel/tears-of-steel.ism/.m3u8"

    const val IMG_TEARS = "https://mango.blender.org/wp-content/uploads/2013/05/01_thom_celia_bridge.jpg"
    const val IMG_SINTEL = "https://durian.blender.org/wp-content/uploads/2010/06/05.8b_comp_000272.jpg"
    const val IMG_BBB = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg"
    const val IMG_ELEPHANTS = "https://media.w3.org/2010/05/sintel/poster.png"
    const val IMG_BLAZES = "https://mango.blender.org/wp-content/uploads/2013/05/01_thom_celia_bridge.jpg"
    const val IMG_ESCAPES = "https://durian.blender.org/wp-content/uploads/2010/06/05.8b_comp_000272.jpg"
    const val IMG_FUN = "https://media.w3.org/2010/05/bunny/poster.png"
    const val IMG_JOY = "https://media.w3.org/2010/05/sintel/poster.png"
    const val IMG_MELTDOWNS = "https://peach.blender.org/wp-content/uploads/title_anouncement.jpg"
    const val IMG_SUBARU = "https://durian.blender.org/wp-content/uploads/2010/06/05.8b_comp_000272.jpg"
    const val IMG_BULLRUN = "https://mango.blender.org/wp-content/uploads/2013/05/01_thom_celia_bridge.jpg"
}

internal fun defaultCaptions(englishLead: String, hindiLead: String): List<TimedCaption> = listOf(
    TimedCaption(0L, 6_000L, englishLead, hindiLead),
    TimedCaption(6_000L, 14_000L, "CINEMORA • Licensed Open Cinema Stream", "सिनेमोरा • लाइसेंस प्राप्त ओपन सिनेमा स्ट्रीम"),
    TimedCaption(14_000L, 24_000L, "The night holds secrets only the brave can uncover.", "रात उन राज़ों को छुपाए है जिन्हें केवल बहादुर ही जान सकते हैं।"),
    TimedCaption(24_000L, 38_000L, "Every choice echoes through time.", "हर फैसला समय के पार गूंजता है।"),
    TimedCaption(38_000L, 55_000L, "Stay sharp—our mission begins now.", "सावधान रहें—हमारा मिशन अब शुरू होता है।")
)

internal val moviesAndSeriesCatalog: List<MediaItem> = listOf(
    MediaItem(
        id = "mov_tears_of_steel",
        title = "Tears of Steel: Mumbai 2088",
        hindiTitle = "टियर्स ऑफ़ स्टील: मुंबई 2088",
        tagline = "Humanity's final stand against rogue neural machines.",
        description = "In a neon-drenched future skyline, a tactical unit of engineers and cyber-warriors unites to reclaim the city core from an awakened AI.",
        hindiDescription = "भविष्य के नीयॉन शहर में, इंजीनियरों और योद्धाओं की एक टीम जागृत हो चुकी एआई से शहर को बचाने के लिए अंतिम युद्ध लड़ती है।",
        contentType = ContentType.MOVIE,
        categories = listOf("Hollywood Hindi Dubbed", "Sci-Fi", "Action"),
        genres = listOf("Sci-Fi", "Action", "Cyberpunk"),
        searchKeywords = listOf("tears of steel", "sci fi", "robot", "mumbai", "hindi dubbed", "cyberpunk", "एक्शन", "साइंस फिक्शन", "हिंदी डब्ड"),
        releaseYear = 2024,
        durationLabel = "12m • 4K HDR",
        durationMs = 734_000L,
        maturityRating = "UA 13+",
        rating = 9.1f,
        matchPercent = 98,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Derek de Lint", "Sergio Hasselbaink", "Vanja Rukavina"),
        director = "Ian Hubert",
        posterUrl = StreamUrls.IMG_TEARS,
        backdropUrl = StreamUrls.IMG_TEARS,
        fallbackDrawable = R.drawable.img_hero_featured,
        videoUrl = StreamUrls.TEARS_OF_STEEL,
        isTrending = true,
        isRecentlyAdded = true,
        isRecommended = true,
        isFeatured = true,
        captions = defaultCaptions(
            "Sector 7 perimeter breached. Hold the bridge!",
            "सेक्टर 7 की सीमा टूट चुकी है। पुल को संभालो!"
        )
    ),
    MediaItem(
        id = "mov_mahal_rahasya",
        title = "Haveli of Shadows",
        hindiTitle = "सायों की हवेली",
        tagline = "A royal palace hides a century-old betrayal.",
        description = "When an investigative journalist arrives at a mist-covered Rajasthan fort, ancient lanterns reveal clues someone killed to bury.",
        hindiDescription = "जब एक खोजी पत्रकार राजस्थान के धुंध भरे किले में पहुँचती है, तो पुरानी लालटेनों की रोशनी में सदियों पुराना राज़ खुलने लगता है।",
        contentType = ContentType.MOVIE,
        categories = listOf("Bollywood", "Thriller", "Horror"),
        genres = listOf("Bollywood", "Mystery", "Horror", "Thriller"),
        searchKeywords = listOf("bollywood", "haveli", "bhoot", "rahasya", "palace", "hindi movie", "बॉलीवुड", "रहस्य", "हॉरर", "भूत"),
        releaseYear = 2025,
        durationLabel = "10m • HD",
        durationMs = 653_000L,
        maturityRating = "UA 16+",
        rating = 8.8f,
        matchPercent = 96,
        isHindiDubbed = false,
        audioLanguages = listOf("Hindi", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Vikramaditya Sen", "Meera Kapoor", "Raghav Joshi"),
        director = "Kabir Malhotra",
        posterUrl = StreamUrls.IMG_ELEPHANTS,
        backdropUrl = StreamUrls.IMG_ELEPHANTS,
        fallbackDrawable = R.drawable.img_banner_bollywood,
        videoUrl = StreamUrls.ELEPHANTS_DREAM,
        isTrending = true,
        isRecommended = true,
        captions = defaultCaptions(
            "Do not step past the eastern courtyard after dusk.",
            "शाम ढलने के बाद पूर्वी आंगन के पार कदम मत रखना।"
        )
    ),
    MediaItem(
        id = "mov_bullrun_south",
        title = "Deccan Storm",
        hindiTitle = "डेक्कन तूफ़ान",
        tagline = "One highway. Zero brakes. Full throttle.",
        description = "A fearless stunt driver takes on a cross-state syndicate in a relentless high-speed South Indian action spectacle dubbed in Hindi.",
        hindiDescription = "एक निडर ड्राइवर पूरे राज्य के सिंडिकेट से अकेले भिड़ जाता है—रफ्तार और एक्शन से भरपूर साउथ इंडियन धमाका।",
        contentType = ContentType.MOVIE,
        categories = listOf("South Indian Hindi Dubbed", "Action", "Thriller"),
        genres = listOf("Action", "South Indian", "Thriller"),
        searchKeywords = listOf("south indian", "hindi dubbed", "deccan", "mass action", "car chase", "साउथ इंडियन", "एक्शन", "हिंदी"),
        releaseYear = 2025,
        durationLabel = "8m • Full HD",
        durationMs = 47_000L,
        maturityRating = "UA 16+",
        rating = 8.9f,
        matchPercent = 95,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "Telugu", "Tamil"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Arjun Verma", "Keerthi Nair", "Prakash Rao"),
        director = "S. Karthikeya",
        posterUrl = StreamUrls.IMG_BULLRUN,
        backdropUrl = StreamUrls.IMG_BULLRUN,
        fallbackDrawable = R.drawable.img_hero_featured,
        videoUrl = StreamUrls.BULLRUN,
        isTrending = true,
        isRecentlyAdded = true,
        captions = defaultCaptions(
            "Check the horizon—they're closing in fast!",
            "सामने देखो—दुश्मन तेज़ी से करीब आ रहे हैं!"
        )
    ),
    MediaItem(
        id = "mov_bunny_comedy",
        title = "Forest Pranksters",
        hindiTitle = "जंगल के नटखट",
        tagline = "Big heart. Bigger trouble.",
        description = "A gentle giant rabbit teaches three mischievous woodland bullies an unforgettable lesson in this hilarious family comedy.",
        hindiDescription = "एक भोला-भाला विशाल खरगोश जंगल के तीन शरारती बदमाशों को मज़ेदार सबक सिखाता है।",
        contentType = ContentType.MOVIE,
        categories = listOf("Comedy", "Hollywood Hindi Dubbed"),
        genres = listOf("Comedy", "Animation", "Family"),
        searchKeywords = listOf("comedy", "bunny", "big buck bunny", "funny", "family", "कॉमेडी", "हंसी", "मज़ाक"),
        releaseYear = 2023,
        durationLabel = "10m • HLS Adaptive",
        durationMs = 596_000L,
        maturityRating = "U",
        rating = 8.6f,
        matchPercent = 92,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Sacha Goedegebure", "Ensemble Voice Cast"),
        director = "Sacha Goedegebure",
        posterUrl = StreamUrls.IMG_BBB,
        backdropUrl = StreamUrls.IMG_BBB,
        fallbackDrawable = R.drawable.img_banner_anime,
        videoUrl = StreamUrls.BIG_BUCK_BUNNY_HLS,
        isRecommended = true,
        captions = defaultCaptions(
            "Quiet morning in the meadow—until the acorns fly!",
            "मैदान में शांत सुबह—जब तक कि शरारत शुरू न हो!"
        )
    ),
    MediaItem(
        id = "mov_inferno_escape",
        title = "Agni Protocol",
        hindiTitle = "अग्नि प्रोटोकॉल",
        tagline = "Escape the blast radius before midnight.",
        description = "An undercover operative races against collapsing tunnels and rogue firestorms to deliver encrypted intelligence.",
        hindiDescription = "एक गुप्त एजेंट एन्क्रिप्टेड जानकारी पहुंचाने के लिए आग और समय के खिलाफ दौड़ लगाता है।",
        contentType = ContentType.MOVIE,
        categories = listOf("Bollywood", "Action", "Thriller"),
        genres = listOf("Action", "Espionage", "Thriller"),
        searchKeywords = listOf("agni", "action", "thriller", "bollywood", "spy", "अग्नि", "थ्रिलर", "जासूसी"),
        releaseYear = 2025,
        durationLabel = "1m • HD",
        durationMs = 15_000L,
        maturityRating = "UA 16+",
        rating = 8.4f,
        matchPercent = 91,
        isHindiDubbed = false,
        audioLanguages = listOf("Hindi", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Rohan Deshmukh", "Tara Gill"),
        director = "Neeraj Sinha",
        posterUrl = StreamUrls.IMG_BLAZES,
        backdropUrl = StreamUrls.IMG_BLAZES,
        fallbackDrawable = R.drawable.img_banner_bollywood,
        videoUrl = StreamUrls.FOR_BIGGER_BLAZES,
        isRecentlyAdded = true,
        captions = defaultCaptions(
            "Detonation countdown active—move to extraction point!",
            "काउंटडाउन शुरू हो गया है—बाहर निकलने के रास्ते पर बढ़ो!"
        )
    ),
    MediaItem(
        id = "mov_midnight_meltdown",
        title = "Raat Ka Raaz",
        hindiTitle = "रात का राज़",
        tagline = "Fear has no signal out here.",
        description = "Stranded inside a locked alpine observatory, three friends discover their own voices echoing from a closed frequency.",
        hindiDescription = "एक बंद वेधशाला में फंसे तीन दोस्तों को एक रहस्यमयी आवाज़ सुनाई देती है जो किसी अनहोनी का संकेत देती है।",
        contentType = ContentType.MOVIE,
        categories = listOf("Horror", "Thriller", "Bollywood"),
        genres = listOf("Horror", "Thriller", "Mystery"),
        searchKeywords = listOf("horror", "raat", "bhoot", "suspense", "darawna", "हॉरर", "डर", "सस्पेंस"),
        releaseYear = 2024,
        durationLabel = "1m • HD",
        durationMs = 15_000L,
        maturityRating = "A 18+",
        rating = 8.3f,
        matchPercent = 89,
        isHindiDubbed = false,
        audioLanguages = listOf("Hindi", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Ananya Roy", "Devansh Kulkarni"),
        director = "Priya Nair",
        posterUrl = StreamUrls.IMG_MELTDOWNS,
        backdropUrl = StreamUrls.IMG_MELTDOWNS,
        fallbackDrawable = R.drawable.img_banner_kdrama,
        videoUrl = StreamUrls.FOR_BIGGER_MELTDOWNS,
        isRecentlyAdded = true,
        captions = defaultCaptions(
            "Wait... did you hear that whisper in the static?",
            "रुको... क्या तुमने उस आवाज़ में फुसफुसाहट सुनी?"
        )
    ),
    MediaItem(
        id = "ser_dilli_kaal",
        title = "Dilli Kaal: Case Files",
        hindiTitle = "दिल्ली काल: केस फ़ाइल्स",
        tagline = "Every clue leads back to the metro tunnels.",
        description = "Inspector Samar Rathore untangles a web of vanished whistleblowers and encrypted ledgers across Old Delhi.",
        hindiDescription = "इंस्पेक्टर समर राठौड़ पुरानी दिल्ली की गलियों और मेट्रो सुरंगों के पीछे छिपे एक गहरे षड्यंत्र का पर्दाफाश करते हैं।",
        contentType = ContentType.WEB_SERIES,
        categories = listOf("Hindi Web Series", "Mystery & Suspense"),
        genres = listOf("Crime", "Mystery", "Suspense", "Hindi"),
        searchKeywords = listOf("hindi web series", "dilli", "crime", "mystery", "suspense", "police", "वेब सीरीज", "सस्पेंस", "क्राइम"),
        releaseYear = 2025,
        durationLabel = "4 Episodes • Hindi",
        durationMs = 734_000L,
        maturityRating = "UA 16+",
        rating = 9.2f,
        matchPercent = 97,
        isHindiDubbed = false,
        audioLanguages = listOf("Hindi", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Manoj Sengupta", "Radhika Apte-Sen", "Zeeshan Khan"),
        director = "Vikramaditya Bose",
        posterUrl = StreamUrls.IMG_ESCAPES,
        backdropUrl = StreamUrls.IMG_ESCAPES,
        fallbackDrawable = R.drawable.img_banner_bollywood,
        videoUrl = StreamUrls.FOR_BIGGER_ESCAPES,
        isTrending = true,
        isRecentlyAdded = true,
        isRecommended = true,
        episodes = listOf(
            EpisodeItem(
                1, "Episode 1: Red Signal", "एपिसोड 1: लाल सिग्नल", "12m", 734_000L,
                "A midnight derailment uncovers a locked titanium briefcase.",
                StreamUrls.TEARS_OF_STEEL, StreamUrls.IMG_TEARS
            ),
            EpisodeItem(
                2, "Episode 2: Blind Alley", "एपिसोड 2: अंधी गली", "10m", 653_000L,
                "Samar tracks the courier's signal to an abandoned clocktower.",
                StreamUrls.ELEPHANTS_DREAM, StreamUrls.IMG_ELEPHANTS
            ),
            EpisodeItem(
                3, "Episode 3: Double Cross", "एपिसोड 3: दोहरी चाल", "1m", 15_000L,
                "An informant inside the bureau leaks the raid schedule.",
                StreamUrls.FOR_BIGGER_ESCAPES, StreamUrls.IMG_ESCAPES
            ),
            EpisodeItem(
                4, "Episode 4: Zero Hour", "एपिसोड 4: अंतिम प्रहार", "1m", 15_000L,
                "The final confrontation beneath Yamuna Bank Station.",
                StreamUrls.FOR_BIGGER_BLAZES, StreamUrls.IMG_BLAZES
            )
        ),
        captions = defaultCaptions(
            "Trace the burner phone to Chandni Chowk tower.",
            "इस गुप्त फ़ोन का सिग्नल चांदनी चौक टावर तक ट्रेस करो।"
        )
    ),
    MediaItem(
        id = "ser_astral_gate",
        title = "The Astral Gate",
        hindiTitle = "मायावी द्वार",
        tagline = "Two worlds separated by a forgotten eclipse.",
        description = "An international supernatural mystery series following linguists who decode ancient runes opening doorways between realms.",
        hindiDescription = "एक अंतरराष्ट्रीय फैंटेसी सीरीज जहाँ प्राचीन शिलालेखों का रहस्य दो अलग दुनियाओं के बीच का द्वार खोल देता है।",
        contentType = ContentType.WEB_SERIES,
        categories = listOf("International Series", "Supernatural & Fantasy", "Mystery & Suspense"),
        genres = listOf("Supernatural", "Fantasy", "Mystery"),
        searchKeywords = listOf("web series", "supernatural", "fantasy", "international", "hindi dubbed", "फैंटेसी", "अलौकिक"),
        releaseYear = 2024,
        durationLabel = "3 Episodes • Hindi Dub",
        durationMs = 888_000L,
        maturityRating = "UA 13+",
        rating = 8.9f,
        matchPercent = 94,
        isHindiDubbed = true,
        audioLanguages = listOf("Hindi (Dubbed)", "English"),
        subtitleLanguages = listOf("English", "Hindi"),
        cast = listOf("Elena Vance", "Marcus Lindqvist", "Sana Verma"),
        director = "Colin Levy",
        posterUrl = StreamUrls.IMG_SUBARU,
        backdropUrl = StreamUrls.IMG_SUBARU,
        fallbackDrawable = R.drawable.img_hero_featured,
        videoUrl = StreamUrls.SINTEL,
        isRecentlyAdded = true,
        isRecommended = true,
        episodes = listOf(
            EpisodeItem(
                1, "Episode 1: The Rune Stone", "एपिसोड 1: रहस्यमयी शिला", "15m", 888_000L,
                "A storm reveals a glowing monolith in the northern valley.",
                StreamUrls.SINTEL, StreamUrls.IMG_SINTEL
            ),
            EpisodeItem(
                2, "Episode 2: Echoes in Fog", "एपिसोड 2: धुंध की गूंज", "11m", 653_000L,
                "Dr. Vance hears voices from inside the sealed chamber.",
                StreamUrls.ELEPHANTS_DREAM, StreamUrls.IMG_ELEPHANTS
            ),
            EpisodeItem(
                3, "Episode 3: Eclipse Rising", "एपिसोड 3: ग्रहण का उदय", "1m", 15_000L,
                "The portal stabilizes as the twin moons align.",
                StreamUrls.SUBARU_ADVENTURE, StreamUrls.IMG_SUBARU
            )
        ),
        captions = defaultCaptions(
            "The glyphs are shifting—the gate is opening!",
            "ये प्राचीन अक्षर बदल रहे हैं—द्वार खुल रहा है!"
        )
    )
)
