package com.example.data

import com.example.model.HomebrewGuide
import com.example.model.Region
import com.example.model.SdFolderStructure
import com.example.model.TitleCategory
import com.example.model.TitlePackage
import com.example.model.WiiUTitle

object TitleDatabase {

    val sampleTitles: List<WiiUTitle> = listOf(
        // 1. Zelda: Breath of the Wild
        WiiUTitle(
            id = "botw_usa",
            titleId = "00050000101C9400",
            name = "The Legend of Zelda: Breath of the Wild",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 10_920_000_000L,
            sizeFormatted = "10.17 GB",
            developer = "Nintendo EPD",
            releaseYear = "2017",
            description = "Step into a world of discovery, exploration, and adventure in The Legend of Zelda: Breath of the Wild. Travel across vast fields, through forests, and to mountain peaks as you discover what has become of the kingdom of Hyrule.",
            hasTicket = true,
            updateTitleId = "0005000E101C9400",
            updateVersion = "v208 (v1.5.0)",
            dlcTitleId = "0005000C101C9400",
            packages = listOf(
                TitlePackage("Base Game", "00050000101C9400", "v0", 10_920_000_000L, "10.17 GB", 0, 16),
                TitlePackage("Update (v208 / 1.5.0)", "0005000E101C9400", "v208", 2_450_000_000L, "2.28 GB", 208, 6),
                TitlePackage("DLC (The Master Trials & Champions' Ballad)", "0005000C101C9400", "v80", 2_310_000_000L, "2.15 GB", 80, 4)
            ),
            iconEmoji = "🗡️",
            tags = listOf("Action", "Open World", "Adventure", "GOTY", "Zelda"),
            downloadCount = 145200
        ),

        // 2. Mario Kart 8
        WiiUTitle(
            id = "mk8_usa",
            titleId = "000500001010EC00",
            name = "Mario Kart 8",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 4_950_000_000L,
            sizeFormatted = "4.61 GB",
            developer = "Nintendo",
            releaseYear = "2014",
            description = "Defy gravity and race upside-down and along walls on anti-gravity tracks. Includes 32 tracks, customizable karts and bikes, and unforgettable multiplayer battles.",
            hasTicket = true,
            updateTitleId = "0005000E1010EC00",
            updateVersion = "v64 (v4.1)",
            dlcTitleId = "0005000C1010EC00",
            packages = listOf(
                TitlePackage("Base Game", "000500001010EC00", "v0", 4_950_000_000L, "4.61 GB", 0, 11),
                TitlePackage("Update (v64 / 4.1.0)", "0005000E1010EC00", "v64", 1_490_000_000L, "1.39 GB", 64, 4),
                TitlePackage("DLC Pack 1 & 2 (Zelda + Animal Crossing)", "0005000C1010EC00", "v48", 1_980_000_000L, "1.84 GB", 48, 5)
            ),
            iconEmoji = "🏎️",
            tags = listOf("Racing", "Multiplayer", "Mario", "Family"),
            downloadCount = 129400
        ),

        // 3. Super Smash Bros. for Wii U
        WiiUTitle(
            id = "smash_usa",
            titleId = "0005000010144F00",
            name = "Super Smash Bros. for Wii U",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 12_100_000_000L,
            sizeFormatted = "11.27 GB",
            developer = "Bandai Namco / Sora Ltd.",
            releaseYear = "2014",
            description = "Famous gaming characters clash in high-octane battles! Featuring 8-player Smash, Smash Tour, Stage Builder, Special Orders, and an incredible roster of fighters.",
            hasTicket = true,
            updateTitleId = "0005000E10144F00",
            updateVersion = "v304 (v1.1.7)",
            dlcTitleId = "0005000C10144F00",
            packages = listOf(
                TitlePackage("Base Game", "0005000010144F00", "v0", 12_100_000_000L, "11.27 GB", 0, 24),
                TitlePackage("Update (v304 / 1.1.7)", "0005000E10144F00", "v304", 3_450_000_000L, "3.21 GB", 304, 8),
                TitlePackage("All DLC Characters & Costumes", "0005000C10144F00", "v112", 2_150_000_000L, "2.00 GB", 112, 12)
            ),
            iconEmoji = "🥊",
            tags = listOf("Fighting", "Multiplayer", "Smash", "Action"),
            downloadCount = 118300
        ),

        // 4. Super Mario 3D World
        WiiUTitle(
            id = "sm3dw_usa",
            titleId = "0005000010145D00",
            name = "Super Mario 3D World",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 1_700_000_000L,
            sizeFormatted = "1.58 GB",
            developer = "Nintendo EAD",
            releaseYear = "2013",
            description = "Join Mario, Luigi, Peach, and Toad on their quest to save the Sprixie Kingdom. Climb walls and pounce on enemies using the brand new Cat Suit power-up.",
            hasTicket = true,
            updateTitleId = "0005000E10145D00",
            updateVersion = "v16",
            packages = listOf(
                TitlePackage("Base Game", "0005000010145D00", "v0", 1_700_000_000L, "1.58 GB", 0, 5),
                TitlePackage("Update (v16)", "0005000E10145D00", "v16", 120_000_000L, "114 MB", 16, 2)
            ),
            iconEmoji = "🐱",
            tags = listOf("Platformer", "Co-op", "Mario", "Family"),
            downloadCount = 98700
        ),

        // 5. Xenoblade Chronicles X
        WiiUTitle(
            id = "xenobladex_usa",
            titleId = "00050000101C4D00",
            name = "Xenoblade Chronicles X",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 19_800_000_000L,
            sizeFormatted = "18.44 GB",
            developer = "Monolith Soft",
            releaseYear = "2015",
            description = "Fight for humanity's survival on the alien planet Mira. Pilot giant transformable mechs called Skells across five massive, seamless continents.",
            hasTicket = true,
            updateTitleId = "0005000E101C4D00",
            updateVersion = "v48 (v1.0.2)",
            dlcTitleId = "0005000C101C4D00",
            packages = listOf(
                TitlePackage("Base Game", "00050000101C4D00", "v0", 19_800_000_000L, "18.44 GB", 0, 32),
                TitlePackage("High-Speed Loading Data Packs", "0005000C101C4D00", "v16", 10_200_000_000L, "9.50 GB", 16, 8)
            ),
            iconEmoji = "🤖",
            tags = listOf("RPG", "Open World", "Sci-Fi", "Mecha"),
            downloadCount = 82400
        ),

        // 6. The Legend of Zelda: The Wind Waker HD
        WiiUTitle(
            id = "tww_hd_usa",
            titleId = "0005000010143500",
            name = "The Legend of Zelda: The Wind Waker HD",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 1_850_000_000L,
            sizeFormatted = "1.72 GB",
            developer = "Nintendo EAD",
            releaseYear = "2013",
            description = "Set sail upon the Great Sea in stunning 1080p visuals! Featuring the Swift Sail, streamlined Triforce quest, and enhanced Gamepad inventory management.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "0005000010143500", "v0", 1_850_000_000L, "1.72 GB", 0, 6)
            ),
            iconEmoji = "⛵",
            tags = listOf("Adventure", "Zelda", "HD Remaster", "Classic"),
            downloadCount = 91200
        ),

        // 7. The Legend of Zelda: Twilight Princess HD
        WiiUTitle(
            id = "tp_hd_usa",
            titleId = "000500001019E500",
            name = "The Legend of Zelda: Twilight Princess HD",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 4_500_000_000L,
            sizeFormatted = "4.19 GB",
            developer = "Tantalus Media / Nintendo",
            releaseYear = "2016",
            description = "A dark shadow has fallen over Hyrule. Transform into a divine beast and venture through the Twilight Realm with your mysterious companion Midna.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "000500001019E500", "v0", 4_500_000_000L, "4.19 GB", 0, 9)
            ),
            iconEmoji = "🐺",
            tags = listOf("Action", "Zelda", "HD Remaster", "Adventure"),
            downloadCount = 87900
        ),

        // 8. Donkey Kong Country: Tropical Freeze
        WiiUTitle(
            id = "dkc_tf_usa",
            titleId = "0005000010144700",
            name = "Donkey Kong Country: Tropical Freeze",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 11_300_000_000L,
            sizeFormatted = "10.52 GB",
            developer = "Retro Studios",
            releaseYear = "2014",
            description = "Barrel-blast into a critically acclaimed platforming masterpiece with Donkey Kong, Diddy Kong, Dixie Kong, and Cranky Kong. Features dynamic level design and soundtrack by David Wise.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "0005000010144700", "v0", 11_300_000_000L, "10.52 GB", 0, 18)
            ),
            iconEmoji = "🍌",
            tags = listOf("Platformer", "DK", "Challenging", "Retro Studios"),
            downloadCount = 65400
        ),

        // 9. Pikmin 3
        WiiUTitle(
            id = "pikmin3_usa",
            titleId = "000500001012BE00",
            name = "Pikmin 3",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 4_100_000_000L,
            sizeFormatted = "3.82 GB",
            developer = "Nintendo EAD",
            releaseYear = "2013",
            description = "Command tiny plant-like creatures named Pikmin to survive a mysterious alien planet, gather fruit, solve puzzles, and defeat formidable predators.",
            hasTicket = true,
            updateTitleId = "0005000E1012BE00",
            updateVersion = "v48",
            dlcTitleId = "0005000C1012BE00",
            packages = listOf(
                TitlePackage("Base Game", "000500001012BE00", "v0", 4_100_000_000L, "3.82 GB", 0, 8),
                TitlePackage("Update (v48)", "0005000E1012BE00", "v48", 450_000_000L, "429 MB", 48, 2),
                TitlePackage("All Mission Mode DLC Packs", "0005000C1012BE00", "v32", 680_000_000L, "648 MB", 32, 3)
            ),
            iconEmoji = "🌱",
            tags = listOf("Strategy", "Puzzle", "Pikmin", "Adventure"),
            downloadCount = 54300
        ),

        // 10. Bayonetta 2
        WiiUTitle(
            id = "bayonetta2_usa",
            titleId = "0005000010157A00",
            name = "Bayonetta 2",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 14_600_000_000L,
            sizeFormatted = "13.60 GB",
            developer = "PlatinumGames",
            releaseYear = "2014",
            description = "The Umbra Witch returns in breathtaking climax action! Unleash the Umbran Climax, battle angels and demons atop falling jets, and perform stylish Witch Time combos.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "0005000010157A00", "v0", 14_600_000_000L, "13.60 GB", 0, 22)
            ),
            iconEmoji = "👠",
            tags = listOf("Action", "Hack and Slash", "PlatinumGames"),
            downloadCount = 71200
        ),

        // 11. Splatoon
        WiiUTitle(
            id = "splatoon_usa",
            titleId = "0005000010176900",
            name = "Splatoon",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 1_850_000_000L,
            sizeFormatted = "1.72 GB",
            developer = "Nintendo EAD",
            releaseYear = "2015",
            description = "Ink your turf and splat your rivals! Morph into a squid to swim through ink, refill ammo, and outmaneuver opponents in 4v4 Turf War battles.",
            hasTicket = true,
            updateTitleId = "0005000E10176900",
            updateVersion = "v272 (v2.12.0)",
            packages = listOf(
                TitlePackage("Base Game", "0005000010176900", "v0", 1_850_000_000L, "1.72 GB", 0, 5),
                TitlePackage("Update (v272 / 2.12.0)", "0005000E10176900", "v272", 720_000_000L, "686 MB", 272, 3)
            ),
            iconEmoji = "🦑",
            tags = listOf("Shooter", "Multiplayer", "Online", "Splatoon"),
            downloadCount = 89300
        ),

        // 12. Captain Toad: Treasure Tracker
        WiiUTitle(
            id = "captain_toad_usa",
            titleId = "0005000010171200",
            name = "Captain Toad: Treasure Tracker",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 1_350_000_000L,
            sizeFormatted = "1.26 GB",
            developer = "Nintendo EAD Tokyo",
            releaseYear = "2014",
            description = "Explore over 70 puzzle-box course dioramas as Captain Toad and Toadette. Rotate the camera, dodge enemies, and unearth hidden power stars!",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "0005000010171200", "v0", 1_350_000_000L, "1.26 GB", 0, 4)
            ),
            iconEmoji = "🎒",
            tags = listOf("Puzzle", "Mario", "Family"),
            downloadCount = 43200
        ),

        // 13. Paper Mario: Color Splash
        WiiUTitle(
            id = "pm_cs_usa",
            titleId = "00050000101E6000",
            name = "Paper Mario: Color Splash",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 8_200_000_000L,
            sizeFormatted = "7.64 GB",
            developer = "Intelligent Systems",
            releaseYear = "2016",
            description = "A mystery is unfolding on Prism Island, where colors are being stolen. Mario and Huey set out with a Paint Hammer to splash color back into the world.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "00050000101E6000", "v0", 8_200_000_000L, "7.64 GB", 0, 14)
            ),
            iconEmoji = "🎨",
            tags = listOf("RPG", "Adventure", "Paper Mario", "Comedy"),
            downloadCount = 39800
        ),

        // 14. Metroid Prime Trilogy (Wii Virtual Console)
        WiiUTitle(
            id = "metroid_trilogy_usa",
            titleId = "000500001019C800",
            name = "Metroid Prime: Trilogy (Wii VC)",
            region = Region.USA,
            category = TitleCategory.VIRTUAL_CONSOLE,
            version = "v0",
            sizeBytes = 7_900_000_000L,
            sizeFormatted = "7.36 GB",
            developer = "Retro Studios",
            releaseYear = "2015",
            description = "Experience all three critically acclaimed Metroid Prime adventures on one title: Metroid Prime, Metroid Prime 2: Echoes, and Metroid Prime 3: Corruption.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Full Title (Wii VC)", "000500001019C800", "v0", 7_900_000_000L, "7.36 GB", 0, 12)
            ),
            iconEmoji = "☄️",
            tags = listOf("Virtual Console", "Metroid", "FPS", "Sci-Fi"),
            downloadCount = 68900
        ),

        // 15. EarthBound (SNES Virtual Console)
        WiiUTitle(
            id = "earthbound_usa",
            titleId = "0005000010137B00",
            name = "EarthBound (SNES VC)",
            region = Region.USA,
            category = TitleCategory.VIRTUAL_CONSOLE,
            version = "v0",
            sizeBytes = 45_000_000L,
            sizeFormatted = "42.9 MB",
            developer = "Ape / HAL Laboratory",
            releaseYear = "2013",
            description = "Join Ness, Paula, Jeff, and Poo as they embark on an unforgettable quest across Eagleland to defeat the cosmic destroyer Giygas in this cult classic RPG.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("SNES VC Package", "0005000010137B00", "v0", 45_000_000L, "42.9 MB", 0, 2)
            ),
            iconEmoji = "🛸",
            tags = listOf("Virtual Console", "SNES", "RPG", "Cult Classic"),
            downloadCount = 52100
        ),

        // 16. Super Mario 64 (N64 Virtual Console)
        WiiUTitle(
            id = "sm64_usa",
            titleId = "000500001019D200",
            name = "Super Mario 64 (N64 VC)",
            region = Region.USA,
            category = TitleCategory.VIRTUAL_CONSOLE,
            version = "v0",
            sizeBytes = 52_000_000L,
            sizeFormatted = "49.6 MB",
            developer = "Nintendo",
            releaseYear = "2015",
            description = "The pioneer of 3D platforming. Jump into paintings inside Princess Peach's castle, collect Power Stars, and defeat Bowser across 15 sandbox worlds.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("N64 VC Package", "000500001019D200", "v0", 52_000_000L, "49.6 MB", 0, 2)
            ),
            iconEmoji = "⭐",
            tags = listOf("Virtual Console", "N64", "Mario", "Retro"),
            downloadCount = 61200
        ),

        // 17. The Legend of Zelda: The Minish Cap (GBA Virtual Console)
        WiiUTitle(
            id = "minish_cap_usa",
            titleId = "0005000010173600",
            name = "The Legend of Zelda: The Minish Cap (GBA VC)",
            region = Region.USA,
            category = TitleCategory.VIRTUAL_CONSOLE,
            version = "v0",
            sizeBytes = 38_000_000L,
            sizeFormatted = "36.2 MB",
            developer = "Capcom / Flagship",
            releaseYear = "2014",
            description = "Equip the talking hat Ezlo to shrink to the size of a bug! Explore the microscopic world of the Picori to forge the Four Sword and banish the evil Vaati.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("GBA VC Package", "0005000010173600", "v0", 38_000_000L, "36.2 MB", 0, 2)
            ),
            iconEmoji = "🍄",
            tags = listOf("Virtual Console", "GBA", "Zelda", "Capcom"),
            downloadCount = 47800
        ),

        // 18. Fast Racing NEO
        WiiUTitle(
            id = "fast_racing_neo_eur",
            titleId = "00050000101A6300",
            name = "FAST Racing NEO",
            region = Region.EUR,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 890_000_000L,
            sizeFormatted = "848 MB",
            developer = "Shin'en Multimedia",
            releaseYear = "2015",
            description = "High-speed futuristic antigravity racing at blistering 60 FPS in 1080p. Switch phase colors between blue and orange to hit booster pads and rocket past rivals.",
            hasTicket = true,
            dlcTitleId = "0005000C101A6300",
            packages = listOf(
                TitlePackage("Base Game", "00050000101A6300", "v0", 890_000_000L, "848 MB", 0, 3),
                TitlePackage("NEO Future Pack DLC", "0005000C101A6300", "v16", 420_000_000L, "400 MB", 16, 2)
            ),
            iconEmoji = "⚡",
            tags = listOf("Racing", "Sci-Fi", "Indie", "F-Zero Style"),
            downloadCount = 31200
        ),

        // 19. Minecraft: Wii U Edition
        WiiUTitle(
            id = "minecraft_usa",
            titleId = "00050000101D7500",
            name = "Minecraft: Wii U Edition",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 1_120_000_000L,
            sizeFormatted = "1.04 GB",
            developer = "Mojang / 4J Studios",
            releaseYear = "2015",
            description = "Build, craft, and explore infinitely! Includes the Super Mario Mash-up pack featuring Mario-themed skins, custom texture packs, and music.",
            hasTicket = true,
            updateTitleId = "0005000E101D7500",
            updateVersion = "v512 (Patch 43)",
            packages = listOf(
                TitlePackage("Base Game", "00050000101D7500", "v0", 1_120_000_000L, "1.04 GB", 0, 4),
                TitlePackage("Update (v512 / Patch 43)", "0005000E101D7500", "v512", 980_000_000L, "934 MB", 512, 3)
            ),
            iconEmoji = "⛏️",
            tags = listOf("Sandbox", "Multiplayer", "Crafting", "Mario Mashup"),
            downloadCount = 88400
        ),

        // 20. WUP Installer GX2 (Homebrew)
        WiiUTitle(
            id = "wup_installer_gx2",
            titleId = "0005000013374758",
            name = "WUP Installer GX2",
            region = Region.ALL,
            category = TitleCategory.HOMEBREW,
            version = "v1.3",
            sizeBytes = 15_000_000L,
            sizeFormatted = "14.3 MB",
            developer = "Yardape8000 / dimok",
            releaseYear = "2023",
            description = "The gold-standard graphical WUP installer for Wii U. Installs games, updates, DLCs, and channels directly from SD:/install/ into NAND system memory or USB storage.",
            hasTicket = false,
            packages = listOf(
                TitlePackage("Homebrew WUP Channel", "0005000013374758", "v1.3", 15_000_000L, "14.3 MB", 0, 1),
                TitlePackage("SD Aroma .wuhb / .rpx", "0000000000000000", "v1.3", 4_200_000L, "4.0 MB", 0, 1)
            ),
            iconEmoji = "📦",
            tags = listOf("Homebrew", "Installer", "WUP", "Essential"),
            downloadCount = 184500
        ),

        // 21. Aroma Environment Suite
        WiiUTitle(
            id = "aroma_suite",
            titleId = "0005000013370001",
            name = "Aroma Environment (Complete Base)",
            region = Region.ALL,
            category = TitleCategory.HOMEBREW,
            version = "Beta-20",
            sizeBytes = 48_000_000L,
            sizeFormatted = "45.7 MB",
            developer = "WiiU-Env Team (Maschell et al.)",
            releaseYear = "2024",
            description = "Next-generation environment for the Wii U. Features direct .wuhb homebrew execution on the Wii U Menu, background plugin system (WUMS), autobooting, and crash handler.",
            hasTicket = false,
            packages = listOf(
                TitlePackage("Aroma SD Package (Payload + Base Plugins)", "0005000013370001", "v20", 48_000_000L, "45.7 MB", 0, 1)
            ),
            iconEmoji = "☕",
            tags = listOf("Homebrew", "Environment", "CFW", "Aroma", "Essential"),
            downloadCount = 210000
        ),

        // 22. NUSspli
        WiiUTitle(
            id = "nusspli_app",
            titleId = "0005000013374E55",
            name = "NUSspli (On-Console Downloader)",
            region = Region.ALL,
            category = TitleCategory.HOMEBREW,
            version = "v1.144",
            sizeBytes = 18_500_000L,
            sizeFormatted = "17.6 MB",
            developer = "V10lator",
            releaseYear = "2024",
            description = "Download and install titles directly on your Wii U console from NUS without a PC or phone. Features queueing, direct-to-USB installing, and auto-resume.",
            hasTicket = false,
            packages = listOf(
                TitlePackage("NUSspli WUP Channel", "0005000013374E55", "v1.144", 18_500_000L, "17.6 MB", 0, 1),
                TitlePackage("NUSspli Aroma WUHB", "0000000000000000", "v1.144", 6_800_000L, "6.5 MB", 0, 1)
            ),
            iconEmoji = "🚀",
            tags = listOf("Homebrew", "Downloader", "NUS", "On-Console"),
            downloadCount = 162000
        ),

        // 23. Bloopair (Bluetooth Controller Connector)
        WiiUTitle(
            id = "bloopair_plugin",
            titleId = "0005000013370002",
            name = "Bloopair (Wireless Controllers Plugin)",
            region = Region.ALL,
            category = TitleCategory.HOMEBREW,
            version = "v0.6.1",
            sizeBytes = 2_100_000L,
            sizeFormatted = "2.0 MB",
            developer = "GaryOderNichts",
            releaseYear = "2024",
            description = "Connect wireless Bluetooth controllers natively to the Wii U: Nintendo Switch Pro Controller, DualShock 3, DualShock 4, DualSense (PS5), Xbox Wireless Controller, and Joy-Cons.",
            hasTicket = false,
            packages = listOf(
                TitlePackage("Aroma Plugin (wups)", "0005000013370002", "v0.6.1", 2_100_000L, "2.0 MB", 0, 1)
            ),
            iconEmoji = "🎮",
            tags = listOf("Homebrew", "Plugin", "Controllers", "Bluetooth", "Aroma"),
            downloadCount = 142000
        ),

        // 24. FTPiiU Everywhere
        WiiUTitle(
            id = "ftpiiu_everywhere",
            titleId = "0005000013370003",
            name = "FTPiiU Everywhere",
            region = Region.ALL,
            category = TitleCategory.HOMEBREW,
            version = "v0.5",
            sizeBytes = 1_800_000L,
            sizeFormatted = "1.7 MB",
            developer = "dimok",
            releaseYear = "2023",
            description = "Full-access background FTP server for Wii U. Allows you to transfer games, saves, DLCs, and homebrew files over Wi-Fi directly to SD card, USB hard drive, or NAND.",
            hasTicket = false,
            packages = listOf(
                TitlePackage("FTPiiU Aroma Plugin / App", "0005000013370003", "v0.5", 1_800_000L, "1.7 MB", 0, 1)
            ),
            iconEmoji = "🌐",
            tags = listOf("Homebrew", "FTP", "Wireless", "Transfer"),
            downloadCount = 95000
        ),

        // 25. SaveMii Mod WUT
        WiiUTitle(
            id = "savemii_app",
            titleId = "0005000013370004",
            name = "SaveMii Mod WUT",
            region = Region.ALL,
            category = TitleCategory.HOMEBREW,
            version = "v1.6.0",
            sizeBytes = 5_200_000L,
            sizeFormatted = "4.9 MB",
            developer = "GabyPCGaming / Ryuzaki-MrL",
            releaseYear = "2024",
            description = "Comprehensive save management tool for Wii U and vWii. Backup and restore save files for all users on NAND and USB devices with slot management.",
            hasTicket = false,
            packages = listOf(
                TitlePackage("SaveMii Aroma WUHB", "0005000013370004", "v1.6.0", 5_200_000L, "4.9 MB", 0, 1)
            ),
            iconEmoji = "💾",
            tags = listOf("Homebrew", "Save Manager", "Backup", "Utility"),
            downloadCount = 76000
        ),

        // 26. RetroArch Wii U
        WiiUTitle(
            id = "retroarch_wiiu",
            titleId = "0005000013370005",
            name = "RetroArch Wii U (All Cores)",
            region = Region.ALL,
            category = TitleCategory.HOMEBREW,
            version = "v1.18.0",
            sizeBytes = 240_000_000L,
            sizeFormatted = "228 MB",
            developer = "Libretro Team",
            releaseYear = "2024",
            description = "The ultimate multi-system emulator frontend on Wii U. Play NES, SNES, Genesis, GBA, PS1, Arcade, NeoGeo, and N64 with Gamepad support, shaders, and rewind.",
            hasTicket = false,
            packages = listOf(
                TitlePackage("RetroArch Bundle + Cores", "0005000013370005", "v1.18.0", 240_000_000L, "228 MB", 0, 8)
            ),
            iconEmoji = "👾",
            tags = listOf("Homebrew", "RetroArch", "Emulation", "Multi-system"),
            downloadCount = 104000
        ),

        // 27. Fatal Frame: Maiden of Black Water
        WiiUTitle(
            id = "fatal_frame_usa",
            titleId = "00050000101B6100",
            name = "Fatal Frame: Maiden of Black Water",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 13_800_000_000L,
            sizeFormatted = "12.85 GB",
            developer = "Koei Tecmo",
            releaseYear = "2015",
            description = "Use the Wii U GamePad as the Camera Obscura to photograph and exorcise vengeful spirits on the haunted Mount Hikami in immersive survival horror.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "00050000101B6100", "v0", 13_800_000_000L, "12.85 GB", 0, 20)
            ),
            iconEmoji = "📷",
            tags = listOf("Horror", "Action", "Koei Tecmo", "Survival"),
            downloadCount = 42900
        ),

        // 28. Monster Hunter 3 Ultimate (EUR)
        WiiUTitle(
            id = "mh3u_eur",
            titleId = "0005000010117400",
            name = "Monster Hunter 3 Ultimate",
            region = Region.EUR,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 6_200_000_000L,
            sizeFormatted = "5.77 GB",
            developer = "Capcom",
            releaseYear = "2013",
            description = "Hunt colossal beasts on land and underwater! Features cross-play and cross-save with Nintendo 3DS, high-definition textures, and hundreds of weapons and armors.",
            hasTicket = true,
            updateTitleId = "0005000E10117400",
            updateVersion = "v32",
            packages = listOf(
                TitlePackage("Base Game", "0005000010117400", "v0", 6_200_000_000L, "5.77 GB", 0, 10),
                TitlePackage("Update (v32 / Voice Chat Patch)", "0005000E10117400", "v32", 180_000_000L, "171 MB", 32, 2)
            ),
            iconEmoji = "🐉",
            tags = listOf("Action", "Hunting", "Capcom", "Multiplayer"),
            downloadCount = 37600
        ),

        // 29. Hyrule Warriors (USA)
        WiiUTitle(
            id = "hyrule_warriors_usa",
            titleId = "000500001017D800",
            name = "Hyrule Warriors",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 7_800_000_000L,
            sizeFormatted = "7.26 GB",
            developer = "Omega Force / Team Ninja",
            releaseYear = "2014",
            description = "Cut down legions of classic Zelda enemies using over-the-top moves as Link, Zelda, Impa, Midna, and Ganondorf in this thrilling mashup.",
            hasTicket = true,
            updateTitleId = "0005000E1017D800",
            updateVersion = "v240 (v1.12.0)",
            dlcTitleId = "0005000C1017D800",
            packages = listOf(
                TitlePackage("Base Game", "000500001017D800", "v0", 7_800_000_000L, "7.26 GB", 0, 12),
                TitlePackage("Update (v240 / 1.12.0)", "0005000E1017D800", "v240", 1_850_000_000L, "1.72 GB", 240, 4),
                TitlePackage("Hero of Hyrule + Master Wind Waker DLC", "0005000C1017D800", "v80", 1_420_000_000L, "1.32 GB", 80, 3)
            ),
            iconEmoji = "🛡️",
            tags = listOf("Action", "Musou", "Zelda", "Hack and Slash"),
            downloadCount = 49200
        ),

        // 30. Tokyo Mirage Sessions #FE (USA)
        WiiUTitle(
            id = "tms_fe_usa",
            titleId = "00050000101EDF00",
            name = "Tokyo Mirage Sessions #FE",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 14_900_000_000L,
            sizeFormatted = "13.88 GB",
            developer = "Atlus / Intelligent Systems",
            releaseYear = "2016",
            description = "A stylish crossover RPG combining Shin Megami Tensei's deep combat with Fire Emblem lore in modern-day Tokyo's vibrant entertainment industry.",
            hasTicket = true,
            dlcTitleId = "0005000C101EDF00",
            packages = listOf(
                TitlePackage("Base Game", "00050000101EDF00", "v0", 14_900_000_000L, "13.88 GB", 0, 24),
                TitlePackage("Costume & Quest DLC Pack", "0005000C101EDF00", "v32", 1_200_000_000L, "1.12 GB", 32, 3)
            ),
            iconEmoji = "🎤",
            tags = listOf("RPG", "Atlus", "Fire Emblem", "Anime"),
            downloadCount = 33800
        ),

        // 31. Star Fox Zero (USA)
        WiiUTitle(
            id = "starfox_zero_usa",
            titleId = "0005000010191700",
            name = "Star Fox Zero",
            region = Region.USA,
            category = TitleCategory.GAME,
            version = "v0",
            sizeBytes = 5_300_000_000L,
            sizeFormatted = "4.94 GB",
            developer = "Nintendo / PlatinumGames",
            releaseYear = "2016",
            description = "Pilot the Arwing with dual-screen cockpit targeting on the GamePad and cinematic dogfights on TV. Transform into the Walker, Landmaster, and Gyrowing.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("Base Game", "0005000010191700", "v0", 5_300_000_000L, "4.94 GB", 0, 9)
            ),
            iconEmoji = "🚀",
            tags = listOf("Action", "Shooter", "Star Fox", "PlatinumGames"),
            downloadCount = 31500
        ),

        // 32. Wii U System Update / Firmware (System)
        WiiUTitle(
            id = "wiiu_firmware_556",
            titleId = "000500101000400A",
            name = "Wii U System Firmware (v5.5.6 USA)",
            region = Region.USA,
            category = TitleCategory.SYSTEM,
            version = "v5.5.6 (v612)",
            sizeBytes = 1_250_000_000L,
            sizeFormatted = "1.16 GB",
            developer = "Nintendo",
            releaseYear = "2022",
            description = "Official system firmware package containing system menu, eShop runtime, friend list, and browser modules. Useful for system recovery and NAND rebuilds.",
            hasTicket = true,
            packages = listOf(
                TitlePackage("System OS Title Pack", "000500101000400A", "v612", 1_250_000_000L, "1.16 GB", 612, 4)
            ),
            iconEmoji = "⚙️",
            tags = listOf("System", "Firmware", "OS", "Recovery"),
            downloadCount = 45100
        )
    )

    val homebrewGuides: List<HomebrewGuide> = listOf(
        HomebrewGuide(
            id = "aroma_guide",
            title = "Aroma Environment Setup (Recommended)",
            summary = "The modern, modular CFW environment for Wii U. Auto-boots into CFW without entering the browser every time.",
            category = "Environment",
            icon = "☕",
            steps = listOf(
                "Format an SD card to FAT32 (32KB allocation unit size for 32GB+ cards).",
                "Download the Aroma Base Package and extract the contents to the root of your SD card.",
                "Ensure files exist at: 'SD:/wiiu/environments/aroma/' and 'SD:/wiiu/payload.elf'.",
                "Insert the SD card into your Wii U and boot with the Payloads Loader.",
                "Homebrew apps (.wuhb) will now show directly on your Wii U main menu!"
            ),
            sdCardPaths = listOf(
                "SD:/wiiu/environments/aroma/aroma.rpx",
                "SD:/wiiu/environments/aroma/plugins/",
                "SD:/wiiu/apps/"
            ),
            tips = listOf(
                "Press 'L + Down + Minus' on the GamePad anywhere to open the Aroma Plugin Config menu.",
                "Aroma is region-free by default and allows game mods and custom plugins."
            )
        ),
        HomebrewGuide(
            id = "wup_installer_guide",
            title = "How to Install Games with WUP Installer GX2",
            summary = "Step-by-step guide to installing downloaded WUP packages directly to Wii U USB or internal NAND memory.",
            category = "Installer",
            icon = "📦",
            steps = listOf(
                "Download the desired game, update, or DLC in WUP Encrypted format with this app.",
                "Place the downloaded folder inside the 'install/' folder on your SD card root (e.g. 'SD:/install/Super Smash Bros [USA]/').",
                "Launch WUP Installer GX2 from your Wii U home screen or Homebrew Launcher.",
                "Select the title(s) you wish to install.",
                "Choose 'Install to USB' (recommended) or 'Install to NAND'.",
                "Once complete, press the Home button to return to the Wii U Menu. Your game icon is ready to play!"
            ),
            sdCardPaths = listOf(
                "SD:/install/<Game_Folder>/title.tmd",
                "SD:/install/<Game_Folder>/title.tik",
                "SD:/install/<Game_Folder>/title.cert",
                "SD:/install/<Game_Folder>/*.app",
                "SD:/install/<Game_Folder>/*.h3"
            ),
            tips = listOf(
                "Never install titles to NAND if internal storage is almost full. USB storage is safer.",
                "Updates and DLC must match the region or have Aroma region-free active."
            )
        ),
        HomebrewGuide(
            id = "bloopair_guide",
            title = "Bloopair - Connect PS5, PS4, Xbox, Switch Controllers",
            summary = "Use modern wireless Bluetooth controllers seamlessly on Wii U with rumble and low latency.",
            category = "Plugin",
            icon = "🎮",
            steps = listOf(
                "Download Bloopair plugin (.wups) using this app or the Homebrew section.",
                "Place 'Bloopair.wups' in 'SD:/wiiu/environments/aroma/plugins/'.",
                "Reboot Wii U into Aroma.",
                "Go to the Wii U Sync screen (press Sync button on console).",
                "Put your controller into pairing mode (e.g., PS + Share button on DualShock 4).",
                "The controller will pair as a Wii U Pro Controller instantly!"
            ),
            sdCardPaths = listOf(
                "SD:/wiiu/environments/aroma/plugins/Bloopair.wups"
            ),
            tips = listOf(
                "Supports up to 4 wireless controllers simultaneously.",
                "Supports DualSense, DualShock 4, DualShock 3, Switch Pro Controller, Joy-Cons, Xbox One S/X."
            )
        )
    )

    val sdFolderStructure: List<SdFolderStructure> = listOf(
        SdFolderStructure(
            path = "SD:/install/",
            purpose = "WUP Packages to install",
            description = "Place downloaded WUP game, update, and DLC folders here. WUP Installer GX2 scans this directory.",
            requiredFiles = listOf("title.tmd", "title.tik", "title.cert", "*.app", "*.h3")
        ),
        SdFolderStructure(
            path = "SD:/wiiu/environments/aroma/",
            purpose = "Aroma CFW Core",
            description = "Contains the Aroma environment kernel modules, bootloaders, and configuration files.",
            requiredFiles = listOf("aroma.rpx", "root.rpx")
        ),
        SdFolderStructure(
            path = "SD:/wiiu/environments/aroma/plugins/",
            purpose = "Aroma WUMS Plugins",
            description = "Drop background plugins here (.wups) such as Bloopair, FTPiiU, Screenshot plugin, and SDCafiine.",
            requiredFiles = listOf("Bloopair.wups", "ftpiiu.wups", "homebrew_on_menu.wups")
        ),
        SdFolderStructure(
            path = "SD:/wiiu/apps/",
            purpose = "Homebrew Applications (.wuhb)",
            description = "Aroma executable apps (.wuhb) placed here appear directly as channels on the Wii U Menu.",
            requiredFiles = listOf("wup_installer_gx2.wuhb", "nusspli.wuhb", "savemii.wuhb")
        )
    )
}
