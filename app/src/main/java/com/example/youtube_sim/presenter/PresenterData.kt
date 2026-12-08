package com.example.youtube_sim.presenter

import com.example.youtube_sim.model.HeaderAction
import com.example.youtube_sim.model.ChannelProfile
import com.example.youtube_sim.model.FeedItem
import com.example.youtube_sim.model.HistoryEntry
import com.example.youtube_sim.model.HistoryPreview
import com.example.youtube_sim.model.HistorySection
import com.example.youtube_sim.model.HomeChip
import com.example.youtube_sim.model.HomeTabContent
import com.example.youtube_sim.model.OverflowMenuAction
import com.example.youtube_sim.model.PlaylistDetail
import com.example.youtube_sim.model.PlaylistPreview
import com.example.youtube_sim.model.SubscriptionChannel
import com.example.youtube_sim.model.SubscriptionGroup
import com.example.youtube_sim.model.VideoComment
import com.example.youtube_sim.model.YouMenuEntry

internal val homeChips = listOf(
    HomeChip(key = "all", label = "All", implemented = true),
    HomeChip(key = "podcasts", label = "Podcasts", implemented = false),
    HomeChip(key = "music", label = "Music", implemented = true),
    HomeChip(key = "apple", label = "Apple", implemented = true),
    HomeChip(key = "live", label = "Live", implemented = true)
)

internal val headerActions = listOf(
    HeaderAction(key = "cast", emoji = "Cast", label = "Cast"),
    HeaderAction(key = "notifications", emoji = "Bell", label = "Notifications"),
    HeaderAction(key = "search", emoji = "Find", label = "Search")
)

internal val youEntries = listOf(
    YouMenuEntry(key = "history", label = "History", subtitle = "Recent watched videos", emoji = "His"),
    YouMenuEntry(key = "playlists", label = "Playlists", subtitle = "Saved collections and queues", emoji = "List"),
    YouMenuEntry(key = "settings", label = "Settings", subtitle = "Account and app preferences", emoji = "Set"),
    YouMenuEntry(key = "your-videos", label = "Your videos", subtitle = "Creator tools entry", emoji = "Vid"),
    YouMenuEntry(key = "movies", label = "Movies", subtitle = "Purchases and rentals", emoji = "Mov")
)

internal val subscriptionGroups = listOf(
    SubscriptionGroup(
        title = "Beauty & Fashion",
        channels = listOf(
            SubscriptionChannel("Jeffreestar", true),
            SubscriptionChannel("Courtney W", false),
            SubscriptionChannel("Miaaaw Love", false)
        )
    ),
    SubscriptionGroup(
        title = "Comedy",
        channels = listOf(
            SubscriptionChannel("Dropout", true),
            SubscriptionChannel("A.I. Games", false),
            SubscriptionChannel("Alan Chikin", true)
        )
    ),
    SubscriptionGroup(
        title = "Music",
        channels = listOf(
            SubscriptionChannel("Jay Chou", true),
            SubscriptionChannel("Neko Music", false),
            SubscriptionChannel("Post Malone", true)
        )
    ),
    SubscriptionGroup(
        title = "Tech",
        channels = listOf(
            SubscriptionChannel("MKBHD", true),
            SubscriptionChannel("Tech YES City", true),
            SubscriptionChannel("Hardware Canucks", true)
        )
    )
)

internal val historyPreviews = listOf(
    HistoryPreview("DIY PC builds", "#0F172A", "#2563EB"),
    HistoryPreview("Jay Chou replay", "#312E81", "#9333EA"),
    HistoryPreview("Apple quick clips", "#374151", "#9CA3AF")
)

internal val historySections = listOf(
    HistorySection(
        title = "Today",
        entries = listOf(
            HistoryEntry("shorts-unboxing-mac-desktop"),
            HistoryEntry("apple-macbook-neo"),
            HistoryEntry("all-screenshot-to-code", note = "Removed from watch history")
        )
    ),
    HistorySection(
        title = "Yesterday",
        entries = listOf(
            HistoryEntry("music-jay-chou-i-do"),
            HistoryEntry("apple-airpods-pro-3")
        )
    ),
    HistorySection(
        title = "Wednesday",
        entries = listOf(
            HistoryEntry("shorts-overkill-mini-pc"),
            HistoryEntry("all-mini-lunchbox-pc")
        )
    ),
    HistorySection(
        title = "Oct 7, 2024",
        entries = listOf(
            HistoryEntry("music-blue-porcelain"),
            HistoryEntry("music-jay-chou-nocturne")
        )
    )
)

internal val playlistDetails = listOf(
    PlaylistDetail(
        key = "watch_later",
        title = "Watch later",
        metadata = "Playlist - Private - 3 videos - No views",
        description = "Saved videos you want to revisit from the new asset library.",
        itemIds = listOf("all-build-itx-too-late", "apple-esim-travel", "all-screenshot-to-code")
    ),
    PlaylistDetail(
        key = "liked_videos",
        title = "Liked videos",
        metadata = "Playlist - Private - 3 videos - No views",
        description = "Videos you have already marked with a like.",
        itemIds = listOf("music-taylor-ophelia", "shorts-unboxing-mac-desktop", "music-jay-chou-i-do")
    )
)

internal val historyOverflowActions = listOf(
    OverflowMenuAction("queue", "Play next in queue"),
    OverflowMenuAction("watch_later", "Save to Watch later"),
    OverflowMenuAction("playlist", "Save to playlist"),
    OverflowMenuAction("download", "Download video"),
    OverflowMenuAction("share", "Share"),
    OverflowMenuAction("remove_history", "Remove from watch history")
)

internal val playlistOverflowActions = listOf(
    OverflowMenuAction("queue", "Play next in queue"),
    OverflowMenuAction("watch_later", "Save to Watch later"),
    OverflowMenuAction("playlist", "Save to playlist"),
    OverflowMenuAction("download", "Download video"),
    OverflowMenuAction("share", "Share")
)

internal fun canonicalVideoId(itemId: String): String {
    return when (itemId) {
        "all-jay-chou-i-do" -> "music-jay-chou-i-do"
        "all-macbook-neo" -> "apple-macbook-neo"
        "all-taylor-ophelia" -> "music-taylor-ophelia"
        else -> itemId
    }
}

internal val comments = listOf(
    VideoComment(
        author = "TechFan42",
        handle = "@techfan42",
        text = "This is one of the clearest beginner breakdowns I have watched this month.",
        likes = "53",
        timeAgo = "2 days ago",
        replyCount = "4 replies"
    ),
    VideoComment(
        author = "AI Learner",
        handle = "@ai_learner",
        text = "Could you make a follow-up about prompt evaluation and tool calling?",
        likes = "21",
        timeAgo = "1 day ago"
    ),
    VideoComment(
        author = "CodeNewbie",
        handle = "@codenewbie",
        text = "Finally a tutorial that explains what the API pieces are doing instead of jumping straight to code.",
        likes = "15",
        timeAgo = "5 hours ago",
        replyCount = "1 reply"
    ),
    VideoComment(
        author = "StreamWatcher",
        handle = "@streamwatcher",
        text = "The examples around real app flows are the best part of this video.",
        likes = "8",
        timeAgo = "3 hours ago"
    )
)

internal val commentsByCanonicalVideoId: Map<String, List<VideoComment>> = mapOf(
    // Retains @techfan42 for legacy I1 compatibility
    "all-build-itx-too-late" to listOf(
        VideoComment(
            author = "SFF Builder",
            handle = "@sff_builder",
            text = "Compact case airflow looks way better than last gen, great cable management.",
            likes = "194",
            timeAgo = "1 day ago",
            replyCount = "5 replies"
        ),
        VideoComment(
            author = "TechFan42",
            handle = "@techfan42",
            text = "This is one of the clearest beginner breakdowns I have watched this month.",
            likes = "53",
            timeAgo = "2 days ago",
            replyCount = "4 replies"
        ),
        VideoComment(
            author = "GPU Hunter",
            handle = "@gpu_hunter",
            text = "Glad you tested thermals with a full-length dual-slot card inside.",
            likes = "31",
            timeAgo = "14 hours ago"
        ),
        VideoComment(
            author = "Quiet Fan",
            handle = "@quiet_fan",
            text = "Did you set a custom fan curve on the SFX power supply?",
            likes = "12",
            timeAgo = "4 hours ago"
        )
    ),
    // Retains @ai_learner for legacy I2 compatibility
    "apple-iphone-17-pro" to listOf(
        VideoComment(
            author = "Pro Shooter",
            handle = "@pro_shooter",
            text = "The new telephoto sensor and ProRes workflow look insane for mobile creators.",
            likes = "486",
            timeAgo = "2 days ago",
            replyCount = "12 replies"
        ),
        VideoComment(
            author = "Mobile Dev",
            handle = "@mobile_dev",
            text = "Battery endurance on 120Hz ProMotion looks noticeably stronger this generation.",
            likes = "142",
            timeAgo = "1 day ago",
            replyCount = "3 replies"
        ),
        VideoComment(
            author = "AI Learner",
            handle = "@ai_learner",
            text = "Could you make a follow-up about prompt evaluation and tool calling?",
            likes = "21",
            timeAgo = "1 day ago"
        ),
        VideoComment(
            author = "Case Collector",
            handle = "@case_collector",
            text = "The brushed titanium finish hides fingerprints much better in daylight.",
            likes = "14",
            timeAgo = "6 hours ago"
        )
    ),
    // Retains @codenewbie for legacy I3 compatibility
    "music-blue-porcelain" to listOf(
        VideoComment(
            author = "Guofeng Fan",
            handle = "@guofeng_fan",
            text = "Still the pinnacle of Chinese-style pop instrumentation and lyrics.",
            likes = "512",
            timeAgo = "3 days ago",
            replyCount = "9 replies"
        ),
        VideoComment(
            author = "Lyric Lover",
            handle = "@lyric_lover",
            text = "Vincent Fang's imagery paired with the guzheng bridge is timeless.",
            likes = "188",
            timeAgo = "1 day ago",
            replyCount = "2 replies"
        ),
        VideoComment(
            author = "CodeNewbie",
            handle = "@codenewbie",
            text = "Finally a tutorial that explains what the API pieces are doing instead of jumping straight to code.",
            likes = "15",
            timeAgo = "5 hours ago",
            replyCount = "1 reply"
        ),
        VideoComment(
            author = "Nostalgia Loop",
            handle = "@nostalgia_loop",
            text = "Coming back to this restored MV every autumn never gets old.",
            likes = "11",
            timeAgo = "3 hours ago"
        )
    ),
    // Retains @streamwatcher for legacy I4 compatibility (and keeps max likes < 500 with no Android mention for Q4 NOOP)
    "apple-esim-travel" to listOf(
        VideoComment(
            author = "Frequent Flyer",
            handle = "@frequent_flyer",
            text = "Saved me hours at Narita airport, dual eSIM switching is super smooth.",
            likes = "94",
            timeAgo = "2 days ago",
            replyCount = "2 replies"
        ),
        VideoComment(
            author = "Roaming Tips",
            handle = "@roaming_tips",
            text = "Remember to keep Wi-Fi Calling enabled on your primary line before boarding.",
            likes = "41",
            timeAgo = "1 day ago"
        ),
        VideoComment(
            author = "StreamWatcher",
            handle = "@streamwatcher",
            text = "The examples around real app flows are the best part of this video.",
            likes = "8",
            timeAgo = "3 hours ago"
        ),
        VideoComment(
            author = "Tokyo Trip",
            handle = "@tokyo_trip",
            text = "Turning off data roaming on the home SIM avoided every surprise fee.",
            likes = "5",
            timeAgo = "1 hour ago"
        )
    ),
    "apple-macbook-neo" to listOf(
        VideoComment(
            author = "Design Nerd",
            handle = "@design_nerd",
            text = "Curious how the ultra-thin chassis handles sustained thermal cooling under heavy builds.",
            likes = "312",
            timeAgo = "1 day ago",
            replyCount = "6 replies"
        ),
        VideoComment(
            author = "Mac Switcher",
            handle = "@mac_switcher",
            text = "The hinge machining and anodized finish look like a single sculpted block.",
            likes = "124",
            timeAgo = "2 days ago",
            replyCount = "2 replies"
        ),
        VideoComment(
            author = "Industrial UI",
            handle = "@industrial_ui",
            text = "Keyboard key-travel tweaks make long coding sessions feel effortless.",
            likes = "67",
            timeAgo = "6 hours ago"
        ),
        VideoComment(
            author = "Minimal Desk",
            handle = "@minimal_desk",
            text = "Sub-1kg weight with all-day battery is honestly the sweet spot.",
            likes = "19",
            timeAgo = "3 hours ago"
        )
    ),
    "all-mini-lunchbox-pc" to listOf(
        VideoComment(
            author = "Compact Rig",
            handle = "@compact_rig",
            text = "Fitting full desktop power in a lunchbox footprint with quiet fans is wild.",
            likes = "278",
            timeAgo = "2 days ago",
            replyCount = "7 replies"
        ),
        VideoComment(
            author = "Desk Setup",
            handle = "@desk_setup",
            text = "That custom brushed front panel matches the monitor stand so cleanly.",
            likes = "95",
            timeAgo = "1 day ago",
            replyCount = "1 reply"
        ),
        VideoComment(
            author = "PSU Geek",
            handle = "@psu_geek",
            text = "Routing custom silicone cables saved so much clearance near the exhaust.",
            likes = "44",
            timeAgo = "8 hours ago"
        ),
        VideoComment(
            author = "Budget ITX",
            handle = "@budget_itx",
            text = "Awesome thermals without needing an external radiator brick.",
            likes = "17",
            timeAgo = "4 hours ago"
        )
    ),
    "music-jay-chou-nocturne" to listOf(
        VideoComment(
            author = "Melody 2005",
            handle = "@melody_2005",
            text = "That opening piano melody and chorus still give me chills twenty years later.",
            likes = "640",
            timeAgo = "2 days ago",
            replyCount = "18 replies"
        ),
        VideoComment(
            author = "Midnight FM",
            handle = "@midnight_fm",
            text = "November's Chopin remains unmatched from the very first track.",
            likes = "235",
            timeAgo = "1 day ago",
            replyCount = "4 replies"
        ),
        VideoComment(
            author = "Vinyl Collector",
            handle = "@vinyl_collector",
            text = "The acoustic guitar layers underneath the verse sound crisp here.",
            likes = "89",
            timeAgo = "9 hours ago"
        ),
        VideoComment(
            author = "Classic Mandopop",
            handle = "@classic_mandopop",
            text = "My go-to late night replay whenever it rains outside.",
            likes = "34",
            timeAgo = "5 hours ago"
        )
    ),
    "music-taylor-ophelia" to listOf(
        VideoComment(
            author = "Swiftie Era",
            handle = "@swiftie_era",
            text = "The storytelling and staging in this video are pure cinema from start to finish.",
            likes = "825",
            timeAgo = "1 day ago",
            replyCount = "24 replies"
        ),
        VideoComment(
            author = "Pop Critic",
            handle = "@pop_critic",
            text = "Every set transition matches the bridge modulation seamlessly.",
            likes = "290",
            timeAgo = "2 days ago",
            replyCount = "5 replies"
        ),
        VideoComment(
            author = "Chorus Loop",
            handle = "@chorus_loop",
            text = "Cannot stop replaying the final orchestral outro.",
            likes = "112",
            timeAgo = "7 hours ago"
        ),
        VideoComment(
            author = "Late Listener",
            handle = "@late_listener",
            text = "Color grading on the stage lighting looks straight out of a film.",
            likes = "28",
            timeAgo = "2 hours ago"
        )
    ),
    "apple-airpods-pro-3" to listOf(
        VideoComment(
            author = "Audio Commuter",
            handle = "@audio_commuter",
            text = "Active noise cancellation on the subway is noticeably quieter than Pro 2.",
            likes = "165",
            timeAgo = "2 days ago",
            replyCount = "3 replies"
        ),
        VideoComment(
            author = "Spatial Mix",
            handle = "@spatial_mix",
            text = "Transparency mode feels completely natural during quick coffee orders.",
            likes = "72",
            timeAgo = "1 day ago"
        ),
        VideoComment(
            author = "Ear Fit",
            handle = "@ear_fit",
            text = "The updated XS ear tips seal much better on runs.",
            likes = "29",
            timeAgo = "6 hours ago"
        )
    ),
    "music-jay-chou-i-do" to listOf(
        VideoComment(
            author = "Wedding Playlist",
            handle = "@wedding_playlist",
            text = "Warmest ballad arrangement Jay has released in years.",
            likes = "390",
            timeAgo = "3 days ago",
            replyCount = "8 replies"
        ),
        VideoComment(
            author = "Chord Fan",
            handle = "@chord_fan",
            text = "The string swell in the final chorus hits every single time.",
            likes = "118",
            timeAgo = "1 day ago"
        ),
        VideoComment(
            author = "Late Night Tea",
            handle = "@late_night_tea",
            text = "Instant comfort track for a quiet evening walk.",
            likes = "46",
            timeAgo = "7 hours ago"
        )
    ),
    "all-screenshot-to-code" to listOf(
        VideoComment(
            author = "Frontend Craft",
            handle = "@frontend_craft",
            text = "Converting layout screenshots straight into clean Tailwind sections saves tons of scaffolding time.",
            likes = "158",
            timeAgo = "2 days ago",
            replyCount = "4 replies"
        ),
        VideoComment(
            author = "OpenSource Watch",
            handle = "@opensource_watch",
            text = "The live diff preview step makes iterating on spacing super fast.",
            likes = "64",
            timeAgo = "1 day ago"
        ),
        VideoComment(
            author = "UX Builder",
            handle = "@ux_builder",
            text = "Tested this on a dashboard mockup and the responsive grid held up well.",
            likes = "22",
            timeAgo = "5 hours ago"
        )
    ),
    "shorts-overkill-mini-pc" to listOf(
        VideoComment(
            author = "Tiny Bench",
            handle = "@tiny_bench",
            text = "Packing that wattage into under 4 liters is pure engineering flex.",
            likes = "224",
            timeAgo = "2 days ago",
            replyCount = "5 replies"
        ),
        VideoComment(
            author = "Frame Counter",
            handle = "@frame_counter",
            text = "Zero thermal throttling in 4K benchmarks blew my expectations.",
            likes = "76",
            timeAgo = "1 day ago"
        ),
        VideoComment(
            author = "Cable Tidy",
            handle = "@cable_tidy",
            text = "Cleanest custom length harness on a mini rig.",
            likes = "18",
            timeAgo = "4 hours ago"
        )
    ),
    "shorts-powerful-mini-pc" to listOf(
        VideoComment(
            author = "Mini Rig Lab",
            handle = "@mini_rig_lab",
            text = "5070 fitment inside a backpack-sized chassis is super impressive.",
            likes = "147",
            timeAgo = "1 day ago",
            replyCount = "3 replies"
        ),
        VideoComment(
            author = "LAN Party",
            handle = "@lan_party",
            text = "Finally a travel build that does not compromise on 1440p frame rates.",
            likes = "52",
            timeAgo = "10 hours ago"
        )
    ),
    "shorts-unboxing-mac-desktop" to listOf(
        VideoComment(
            author = "Studio Desk",
            handle = "@studio_desk",
            text = "That packaging pull-tab reveal for a workstation rig is oddly satisfying.",
            likes = "305",
            timeAgo = "2 days ago",
            replyCount = "6 replies"
        ),
        VideoComment(
            author = "Render Farm",
            handle = "@render_farm",
            text = "Unified memory bandwidth at this tier eats 8K timelines for breakfast.",
            likes = "91",
            timeAgo = "1 day ago"
        )
    ),
    "shorts-huawei-stopwatch" to listOf(
        VideoComment(
            author = "Track Runner",
            handle = "@track_runner",
            text = "Lap split precision on the crown button is super responsive during intervals.",
            likes = "88",
            timeAgo = "2 days ago",
            replyCount = "2 replies"
        ),
        VideoComment(
            author = "Watch Spec",
            handle = "@watch_spec",
            text = "AOD legibility in bright sun looks crisp on that sapphire dial.",
            likes = "33",
            timeAgo = "9 hours ago"
        )
    )
)

internal fun initialCommentsFor(itemId: String): List<VideoComment> {
    return commentsByCanonicalVideoId[canonicalVideoId(itemId)] ?: comments
}

internal fun buildPlaylistPreviews(details: List<PlaylistDetail>): List<PlaylistPreview> {
    return details.map { detail ->
        PlaylistPreview(
            key = detail.key,
            title = detail.title,
            privacy = "Private",
            count = detail.itemIds.size.toString()
        )
    }
}

internal fun buildChannelProfiles(tabs: List<HomeTabContent>): List<ChannelProfile> {
    val items = tabs.filter { it.key != "live" }.flatMap { it.items }
    val groups = items.groupBy { normalizeCreatorKey(it.creator) }
    return groups.mapNotNull { (key, videos) ->
        val primary = videos.firstOrNull() ?: return@mapNotNull null
        val title = preferredChannelTitle(key, primary.creator)
        val featured = preferredFeaturedItem(key, videos)
        val hero = preferredHeroItem(key, videos, featured)
        ChannelProfile(
            key = key,
            title = title,
            handle = "@${key.replace("_", "")}",
            subscribers = subscriberLabelFor(key),
            heroItemId = hero.id,
            featuredItemId = featured.id,
            videoItemIds = videos.distinctBy(FeedItem::id).map(FeedItem::id),
            description = channelDescriptionFor(key, title)
        )
    }.sortedBy(ChannelProfile::title)
}

private fun normalizeCreatorKey(creator: String): String {
    val lowercase = creator.lowercase()
    return when {
        "jay chou" in lowercase -> "jay_chou"
        else -> creator.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
    }
}

private fun preferredChannelTitle(key: String, fallback: String): String {
    return when (key) {
        "jay_chou" -> "Jay Chou"
        else -> fallback
    }
}

private fun preferredHeroItem(key: String, videos: List<FeedItem>, featured: FeedItem): FeedItem {
    return when (key) {
        "jay_chou" -> videos.firstOrNull { it.id.contains("blue-porcelain") } ?: featured
        else -> videos.first()
    }
}

private fun preferredFeaturedItem(key: String, videos: List<FeedItem>): FeedItem {
    return when (key) {
        "jay_chou" -> videos.firstOrNull { it.id.contains("i-do") } ?: videos.first()
        else -> videos.first()
    }
}

private fun subscriberLabelFor(key: String): String {
    return when (key) {
        "jay_chou" -> "3.36M subscribers"
        "apple" -> "18.4M subscribers"
        "apple_design" -> "1.8M subscribers"
        "apple_support" -> "1.3M subscribers"
        "taylor_swift" -> "58.1M subscribers"
        "tech_yes_city" -> "685K subscribers"
        else -> "Local creator"
    }
}

private fun channelDescriptionFor(key: String, title: String): String {
    return when (key) {
        "jay_chou" -> "Mandopop classics, restored music videos, and signature cinematic releases."
        "apple" -> "Product launches and polished teaser videos from the local asset set."
        "apple_design" -> "Design-driven hardware stories and behind-the-scenes product breakdowns."
        "apple_support" -> "Practical iPhone walkthroughs and support-focused quick guides."
        "tech_yes_city" -> "PC building advice, benchmark talk, and compact desktop experiments."
        else -> "$title videos collected from the local library."
    }
}
