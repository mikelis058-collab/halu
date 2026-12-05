package dev.torn.client.module;

/** Registers the modules explicitly present in the supplied Torn specification. */
public final class ModuleCatalog {
    private ModuleCatalog() { }

    public static void registerAll(ModuleManager manager) {
        // Crystal PvP & Anchor
        add(manager, "AutoCrystal", "Crystal placement and break controller", ModuleCategory.COMBAT)
                .bool("Place", true).bool("Break", true).number("Left Click CPS", 8, 1, 20)
                .number("Right Click CPS", 8, 1, 20).number("Range", 4.5, 1, 6)
                .number("Wall Range", 3, 0, 6).bool("Sword RMB Mode", false).bool("Stop On Kill", true)
                .bool("Crystal Switch", true).bool("Anti-Suicide", true).number("Damage Min", 4, 0, 36)
                .number("Damage Max", 36, 0, 36).bool("Obsidian View Check", false).bool("Bedrock Handling", true);
        add(manager, "AnchorMacro", "Respawn-anchor interaction macro", ModuleCategory.COMBAT)
                .keybind("AnchorPlacer Bind", 0).number("Charge Delay (ms)", 120, 0, 2000).number("Detonate Delay (ms)", 120, 0, 2000)
                .bool("Glowstone Auto-Switch", true).bool("Only Own Anchors", true)
                .mode("Air Place Mode", "Double", "Off", "Double", "Triple", "Quad", "Infinite")
                .number("Click Delay (ms)", 100, 0, 2000).keybind("Air Place Hold Bind", 0).bool("Right Click Restriction", true).bool("Damage Tick Sync", false);
        add(manager, "SafeAnchor", "Anchor safety-state helper", ModuleCategory.COMBAT).bool("Only Own Anchors", true).number("Range", 4, 1, 6);
        add(manager, "DoubleAnchor", "Two-stage anchor sequence controller", ModuleCategory.COMBAT).number("Place Delay (ms)", 100, 0, 2000).number("Detonate Delay (ms)", 100, 0, 2000);
        add(manager, "AutoHitCrystal", "Timed crystal interaction helper", ModuleCategory.COMBAT).number("Interval (ms)", 250, 50, 2000).number("Range", 4, 1, 6);
        add(manager, "CrystalOptimizer", "Client-side crystal rendering/cleanup options", ModuleCategory.COMBAT).bool("Fast Removal", true);
        add(manager, "ObsidianOptimizer", "Obsidian placement QoL options", ModuleCategory.COMBAT).bool("Slot Switch Assist", true);
        add(manager, "AutoTrap", "Target enclosure module", ModuleCategory.COMBAT).number("Placement Delay (ms)", 100, 0, 2000).number("Range", 4, 1, 6);
        add(manager, "AutoTotem", "Offhand totem management", ModuleCategory.PLAYER).number("Health Threshold", 10, 1, 20).bool("Fall Damage Check", true).bool("Offhand Priority", true);
        add(manager, "AutoInventoryTotem", "Inventory totem refill helper", ModuleCategory.PLAYER).bool("Auto Find", true).bool("Silent Refill", true).bool("Double Hand On Pop", false);
        add(manager, "AutoDoubleHand", "Hotbar totem selection helper", ModuleCategory.PLAYER).bool("Crystal Threat", true).bool("Anchor Threat", true).bool("On Pop", true);

        // Sword PvP & General Combat
        add(manager, "AimAssist", "Configurable target-facing assistance", ModuleCategory.COMBAT).number("Horizontal Speed", 4, 0, 20).number("Vertical Speed", 2, 0, 20).number("Smooth Curve", 5, 0, 20).number("FOV", 90, 1, 180).number("Range", 4, 1, 8).bool("Weapon Only", true).mode("Priority", "Distance", "Distance", "Health", "Angle");
        add(manager, "SilentAim", "Camera-lock aiming mode settings", ModuleCategory.COMBAT).number("Horizontal Speed", 4, 0, 20).number("Vertical Speed", 2, 0, 20).number("FOV", 90, 1, 180).number("Range", 4, 1, 8).mode("Priority", "Distance", "Distance", "Health", "Angle").bool("Camera Lock", false);
        add(manager, "TriggerBot", "Attack timing and hit validation settings", ModuleCategory.COMBAT).number("Cooldown Sync", 1, 0, 1).bool("Crit Only", false).number("Range", 3.5, 1, 6).bool("Hitbox Check", true);
        add(manager, "AutoClicker", "Click-rate and attack cooldown settings", ModuleCategory.COMBAT).number("CPS", 8, 1, 20).bool("Cooldown Sync", true).bool("Crit Only", false).number("Range", 3.5, 1, 6).bool("Hitbox Check", true);
        add(manager, "Criticals", "Critical-hit behavior settings", ModuleCategory.COMBAT).bool("Jump Critical", false).bool("Packet Critical", false);
        add(manager, "Reach", "Interaction distance display/settings", ModuleCategory.COMBAT).number("Distance", 3, 3, 6);
        add(manager, "HitBoxes", "Entity hitbox visualization/size settings", ModuleCategory.VISUAL).number("Expansion", 0, 0, 1);
        add(manager, "ShieldDisabler", "Shield counterplay settings", ModuleCategory.COMBAT).bool("Wait For Full Raise", true).bool("Swap Back", true).bool("Stun Web Follow-up", false);
        add(manager, "ShieldDeleter", "Shield counterplay settings", ModuleCategory.COMBAT).bool("Wait For Full Raise", true).bool("Swap Back", true).bool("Stun Web Follow-up", false);
        add(manager, "AutoJumpReset", "Damage-event jump reset settings", ModuleCategory.MOVEMENT).bool("Ignore Fire Ticks", true).bool("Ignore Poison Ticks", true);
        add(manager, "WTap", "Sprint-reset timing settings", ModuleCategory.COMBAT).number("Delay (ms)", 80, 0, 500);
        add(manager, "SpacingHelper", "Target spacing indicator settings", ModuleCategory.VISUAL).bool("Visual Indicator", true).bool("Micro-Strafe", false).number("Ideal Distance", 3, 1, 6);
        add(manager, "Lock", "Target selection lock settings", ModuleCategory.COMBAT).number("FOV", 90, 1, 180).number("Range", 5, 1, 8);

        // Mace, Spear, Pearl & Cart PvP
        add(manager, "AutoMace", "Mace equipment helper settings", ModuleCategory.COMBAT).number("Fall Check", 1.5, 0, 10).bool("Always On", false).bool("Auto Look", false).bool("Silent Aim", false).mode("Target Point", "Chest", "Head", "Chest", "Feet").bool("Optimal Mace", true).bool("Spear Reach", false).bool("Sword Swap After Hit", false);
        add(manager, "MaceSwap", "Mace slot-selection settings", ModuleCategory.COMBAT).number("Fall Check", 1.5, 0, 10).bool("Optimal Mace", true).bool("Return To Previous Slot", true);
        add(manager, "MaceStunSlam", "Shield-to-mace sequence settings", ModuleCategory.COMBAT).bool("Conflict Check", true);
        add(manager, "MaceKill", "Mace fall/velocity threshold settings", ModuleCategory.COMBAT).number("Minimum Fall Distance", 1, 0, 20).bool("Velocity Check", true);
        add(manager, "BreachSwap", "Breach mace selection settings", ModuleCategory.COMBAT).bool("Swap Back", true);
        add(manager, "LungeSwap", "Lunge item timing settings", ModuleCategory.COMBAT).number("Lunge Timing (ms)", 100, 0, 1000).bool("Return Slot", true).bool("Short Cooldown Item", true);
        add(manager, "SuperLungeSwap", "High-velocity lunge timing settings", ModuleCategory.COMBAT).number("Lunge Timing (ms)", 80, 0, 1000).bool("Return Slot", true);
        add(manager, "AutoSpear", "Spear equipment and timing settings", ModuleCategory.COMBAT).number("Attack Delay (ms)", 100, 0, 1000).bool("Swap Back", true);
        add(manager, "SpearMaceDTap", "Spear/mace sequence timing settings", ModuleCategory.COMBAT).number("Swap Delay (ms)", 100, 0, 1000).number("Second Hit Delay (ms)", 100, 0, 1000);
        add(manager, "SpearKill", "Spear attack timing settings", ModuleCategory.COMBAT).number("Attack Delay (ms)", 100, 0, 1000).bool("Velocity Check", true);
        add(manager, "KeyPearl", "Pearl hotkey settings", ModuleCategory.MISC).bool("Return To Previous Slot", true);
        add(manager, "Pearl", "Pearl throw assistance settings", ModuleCategory.MISC).bool("Return To Previous Slot", true).bool("Trajectory Preview", true);
        add(manager, "AutoAggroPearl", "Pearl target selection settings", ModuleCategory.COMBAT).number("Range", 6, 1, 16).bool("Target Lock", true);
        add(manager, "PearlCatch", "Pearl catch indicator settings", ModuleCategory.VISUAL).bool("Show Trajectory", true).bool("Show Landing Marker", true);
        add(manager, "PearlLauncher", "Pearl launch configuration", ModuleCategory.MISC).number("Pitch", 45, 0, 90).bool("Return To Previous Slot", true);
        add(manager, "InstaCart", "Rail and TNT minecart setup assistant", ModuleCategory.COMBAT).bool("Any Rail", true).bool("Offhand Cart", true).bool("Ignite", false).bool("Swap Back", true);
        add(manager, "XBowCart", "Crossbow and minecart sequence settings", ModuleCategory.COMBAT).bool("Multi Crossbow", false).bool("Detonate", false).bool("Swap Back", true);

        // Shared quality-of-life / visual systems explicitly requested in the specification.
        add(manager, "SmoothMotion", "Shared movement/rotation interpolation preferences", ModuleCategory.MISC).mode("Curve", "Bezier", "Bezier", "Exponential").number("Randomization", 0, 0, 100).number("Human Delay (ms)", 0, 0, 500);
        add(manager, "HumanMode", "Shared timing variation preferences", ModuleCategory.MISC).number("Timing Variation", 0, 0, 100).number("Human Delay (ms)", 0, 0, 500);
        add(manager, "KeySounds", "Optional interface key feedback", ModuleCategory.MISC).bool("Enabled", false).number("Volume", 50, 0, 100);
        add(manager, "Panic", "Quick-hide and emergency disconnect controls", ModuleCategory.MISC).bool("Hide GUI", true).bool("Disconnect", false);
        add(manager, "AutoSave", "Automatic Torn profile saving", ModuleCategory.MISC).bool("Enabled", true).number("Interval (seconds)", 60, 10, 600);
        add(manager, "AutoConfig", "Server-specific configuration profiles", ModuleCategory.MISC).bool("Switch By Server IP", true);
        add(manager, "ExternalHUD", "Draggable Torn HUD layout and widget settings", ModuleCategory.HUD).bool("Grid Snap", true).bool("Streamproof/Clean Overlay", false).number("Widget Scale", 100, 50, 200);
        add(manager, "HUDEditor", "Edit and position Torn HUD widgets", ModuleCategory.HUD).bool("Grid Snap", true).number("Grid Size", 4, 1, 32).bool("Show Anchors", true);
        add(manager, "Watermark", "Torn name/version/FPS/ping HUD widget", ModuleCategory.HUD).bool("Show Version", true).bool("Show FPS", true).bool("Show Ping", true);
        add(manager, "ArrayList", "Active module list HUD widget", ModuleCategory.HUD).bool("Sort By Width", true).number("Animation Speed", 8, 1, 20);
        add(manager, "Coordinates", "XYZ, biome and direction HUD widget", ModuleCategory.HUD).bool("Show Biome", true).bool("Show Direction", true);
        add(manager, "FPSCounter", "FPS counter and graph widget", ModuleCategory.HUD).bool("Show Graph", true).number("Graph Seconds", 10, 2, 60);
        add(manager, "Keystrokes", "Keyboard and mouse input HUD widget", ModuleCategory.HUD).bool("Show WASD", true).bool("Show Mouse", true).bool("Show Space", true);
        add(manager, "TargetInfo", "Target health/armor/distance HUD widget", ModuleCategory.HUD).bool("Show Health", true).bool("Show Armor", true).bool("Show Distance", true);
        add(manager, "ComboCounter", "Combat combo counter HUD widget", ModuleCategory.HUD).number("Reset Delay (ms)", 1500, 100, 10000);
        add(manager, "RankedBaseFinder", "Exploration evidence indicator HUD", ModuleCategory.HUD).bool("Show Evidence Bars", true);
        add(manager, "SchematicProgress", "Schematic build progress HUD", ModuleCategory.HUD).bool("Show Layer Progress", true).bool("Show Block Progress", true);
        add(manager, "MusicDisplay", "Now-playing HUD widget", ModuleCategory.HUD).bool("Show Artist", true).bool("Show Track", true);
        add(manager, "MusicVisualizer", "Audio visualizer HUD widget", ModuleCategory.HUD).bool("Enabled", false).number("Height", 24, 4, 80);

        // Donut SMP & world tools
        add(manager, "AutoBuilder", "Schematic preview and assisted block placement", ModuleCategory.WORLD)
                .stringList("Supported Formats", "litematic", "schem", "nbt").bool("Ghost Preview", true)
                .bool("Layer By Layer", true).number("Placement Delay (ms)", 100, 0, 2000)
                .mode("Rotation", "0", "0", "90", "180", "270").bool("Air Place", false);
        add(manager, "RTPBaseFinder", "Tracks user-started RTP exploration sessions", ModuleCategory.WORLD)
                .mode("Dimension", "Overworld", "Overworld", "End").bool("Stop On Evidence", true).number("Evidence Threshold", 60, 0, 100);
        add(manager, "StashBaseFinder", "Highlights configured storage blocks in loaded chunks", ModuleCategory.WORLD)
                .stringList("Blocks", "Chest", "Hopper", "Observer", "Shulker Box", "Furnace").bool("Tracers", true).bool("Evidence HUD", true);
        add(manager, "DeepPlayerFinder", "Displays nearby players and loaded-player evidence", ModuleCategory.WORLD)
                .bool("Tracers", true).number("Range", 128, 16, 256).bool("Nametags", true);
        add(manager, "BaseTunneler", "Assisted tunnel mining controls", ModuleCategory.WORLD)
                .number("Target Y",  -54, -64, 320).bool("Auto Dig", false).bool("Smooth Rotation", true).bool("Disable With GUI", true);
        add(manager, "AutoAreaMiner", "Configurable region-mining helper", ModuleCategory.WORLD)
                .number("Target Y", -54, -64, 320).number("Region Size", 5, 1, 16).bool("Disable With GUI", true);
        add(manager, "ChunkFinder", "Marks chunk boundaries and exploration evidence", ModuleCategory.WORLD)
                .bool("New Chunks", true).bool("Trail Chunks", true).number("Render Distance", 8, 1, 32);
        add(manager, "AncientDebrisFinder", "Highlights ancient debris in visible/loaded areas", ModuleCategory.WORLD)
                .bool("Outline", true).bool("Tracer", false).color("Color", 0xFFFF8C42);
        add(manager, "FarmOptimizer", "Crop growth and harvest helper options", ModuleCategory.WORLD)
                .bool("Harvest Mature Crops", true).bool("Replant", true).number("Action Delay (ms)", 150, 0, 2000);
        add(manager, "DonutRegionMap", "World region grid overlay", ModuleCategory.VISUAL).bool("Show Grid", true).number("Grid Scale", 16, 1, 128).color("Grid Color", 0x887B68FF);
        add(manager, "DonutWheel", "Custom radial quick-action menu", ModuleCategory.MISC)
                .stringList("Actions", ".home", ".spawn", ".rtp").number("Radius", 90, 40, 180);

        // Movement
        add(manager, "AutoSprint", "Maintains sprint while movement conditions allow", ModuleCategory.MOVEMENT).bool("Omni Sprint", false).bool("Hunger Check", true);
        add(manager, "Flight", "Creative-like client movement mode settings", ModuleCategory.MOVEMENT).mode("Mode", "Vanilla", "Vanilla", "Velocity").number("Horizontal Speed", 1, 0.1, 5).number("Vertical Speed", 1, 0.1, 5).bool("Anti Kick", true);
        add(manager, "Speed", "Movement speed mode settings", ModuleCategory.MOVEMENT).mode("Mode", "Strafe", "Strafe", "BHop", "Vanilla").number("Multiplier", 1.2, 0.1, 5);
        add(manager, "AutoElytra", "Elytra flight assistance", ModuleCategory.MOVEMENT).mode("Mode", "Control", "Control", "Boost", "Packet").bool("Pitch Lock", false).number("Speed Cap", 2, 0.1, 5).bool("Auto Fireworks", false);
        add(manager, "ElytraFlight", "Elytra steering controls", ModuleCategory.MOVEMENT).mode("Mode", "Control", "Control", "Boost", "Packet").bool("Pitch Lock", false).number("Speed Cap", 2, 0.1, 5);
        add(manager, "ElytraBoost", "Elytra boost and rocketless velocity options", ModuleCategory.MOVEMENT).bool("Rocketless Boost", false).number("Boost Strength", 1, 0.1, 5);
        add(manager, "PerfectWindCharge", "Wind-charge jump timing helper", ModuleCategory.MOVEMENT).number("Pitch", 85, 0, 90).bool("Directional", true);
        add(manager, "SuperWindCharge", "Directional wind-charge timing preset", ModuleCategory.MOVEMENT).number("Pitch Snap", 90, 0, 90).bool("Directional", true);
        add(manager, "SnappingTurtle", "Crouch and defensive movement helper", ModuleCategory.MOVEMENT).bool("Instant Crouch", true).bool("On Threat", true);
        add(manager, "Freecam", "Detached local camera controls", ModuleCategory.VISUAL).number("Speed", 1, 0.1, 5).bool("Packet Cancel", false).bool("Render Player Body", true);
        add(manager, "FakeFreeze", "Local movement-packet pause indicator", ModuleCategory.MISC).bool("Keep Connection Packets", true);
        add(manager, "FakeLag", "Connection latency visualization and test buffer settings", ModuleCategory.MISC).number("Delay (ms)", 250, 0, 2000).bool("Dynamic Trigger", false).bool("Blink Indicator", true);

        // Visuals and shaders
        add(manager, "Chams", "Entity material tint and render style", ModuleCategory.VISUAL).mode("Mode", "Glow", "Colored", "RGB", "Electricity", "Glow", "Galaxy").bool("Armor Chams", true).bool("Through Walls", false).color("Color", 0xFF9A75FF);
        add(manager, "HandShader", "Held-item tint and visual style", ModuleCategory.VISUAL).mode("Style", "Tint", "Tint", "Glow", "Rainbow").color("Color", 0xFF9A75FF);
        add(manager, "ViewModel", "First-person hand/item transform controls", ModuleCategory.VISUAL).number("X", 0, -2, 2).number("Y", 0, -2, 2).number("Z", 0, -2, 2).number("Scale", 1, 0.1, 3).number("Swing Speed", 1, 0.1, 3).number("Rotation", 0, -180, 180);
        add(manager, "ShaderESP", "Outline and glow post-process settings", ModuleCategory.VISUAL).mode("Mode", "Outline", "Outline", "Glow").color("Color", 0xFF9A75FF).number("Width", 2, 1, 8);
        add(manager, "PlayerESP", "Player boxes and labels", ModuleCategory.VISUAL).mode("Box Mode", "3D", "2D", "3D", "Corners").bool("Health", true).bool("Distance", true).number("Width", 1.5, 0.5, 5).color("Color", 0xFF72D6A0);
        add(manager, "BlockESP", "Selected block highlighting", ModuleCategory.VISUAL).stringList("Blocks", "Ancient Debris", "Spawner", "Bed").mode("Box Mode", "Outline", "Outline", "Fill", "Both").bool("Tracers", false);
        add(manager, "StorageESP", "Storage container highlighting", ModuleCategory.VISUAL).stringList("Containers", "Chest", "Shulker Box", "Barrel", "Hopper").mode("Box Mode", "Outline", "Outline", "Fill", "Both").bool("Tracers", true);
        add(manager, "PearlESP", "Thrown ender pearl markers", ModuleCategory.VISUAL).bool("Trajectory", true).bool("Landing Marker", true).bool("Owner Nametag", true);
        add(manager, "PearlPrediction", "Pearl trajectory and landing prediction", ModuleCategory.VISUAL).bool("Trajectory Arc", true).bool("Landing Marker", true).bool("Time To Impact", true);
        add(manager, "PearlInformer", "Pearl owner and landing information", ModuleCategory.VISUAL).bool("Owner", true).bool("Countdown", true);
        add(manager, "NameTags", "Entity nametag layout and information", ModuleCategory.VISUAL).number("Scale", 1, 0.5, 3).bool("Health", true).bool("Ping", true).bool("Armor", true).bool("Enchantments", false).number("Background Opacity", 50, 0, 100);
        add(manager, "Projectiles", "Projectile visualization options", ModuleCategory.VISUAL).bool("Show Arrows", true).bool("Show Pearls", true).bool("Show Potions", true);
        add(manager, "Trajectories", "Throwable and bow trajectory preview", ModuleCategory.VISUAL).bool("Hit Entity Highlight", true).bool("Landing Arc", true).color("Color", 0xFF72D6A0);
        add(manager, "Tracers", "Entity tracer rendering", ModuleCategory.VISUAL).mode("Origin", "Bottom", "Bottom", "Crosshair").bool("Players", true).bool("Mobs", false).number("Width", 1, 0.5, 4);
        add(manager, "CustomSky", "Sky tint, time and star controls", ModuleCategory.VISUAL).color("Sky Color", 0xFF334466).number("Time", 6000, 0, 24000).bool("Stars", true);
        add(manager, "FullBright", "Client brightness boost", ModuleCategory.VISUAL).number("Gamma", 16, 1, 32).bool("Night Vision", false);
        add(manager, "CameraNoClip", "Camera collision toggle", ModuleCategory.VISUAL).bool("Enabled", true);
        add(manager, "MotionBlur", "Frame accumulation visual effect settings", ModuleCategory.VISUAL).number("Strength", 35, 0, 100);
        add(manager, "CaptureView", "Hides selected HUD elements for clean capture", ModuleCategory.VISUAL).bool("Hide HUD", true).bool("Hide Nametags", false).bool("Hide Notifications", true);
        add(manager, "Femboyifier", "Cosmetic local player model styling", ModuleCategory.VISUAL).mode("Preset", "Soft", "Soft", "Pastel", "Neon").color("Primary", 0xFFFFA6D7).number("Scale", 1, 0.5, 1.5);
        add(manager, "Pet", "Client-side companion display options", ModuleCategory.VISUAL).mode("Pet", "Cat", "Cat", "Allay", "Bee", "Wolf").number("Scale", 1, 0.5, 2);
        add(manager, "Optimizer", "Client render and particle culling settings", ModuleCategory.MISC).bool("Entity Culling", true).bool("Particle Culling", true).number("Particle Limit", 500, 0, 5000);
        add(manager, "VisualProfiler", "Frame-time and render-pass diagnostics", ModuleCategory.MISC).bool("Frame Time", true).bool("Render Passes", true).number("Sample Count", 120, 10, 1000);

        // Client utilities
        add(manager, "ThrowPot", "Splash potion quick-use and slot restore settings", ModuleCategory.PLAYER).bool("Swap Back", true).mode("Potion", "Healing", "Healing", "Speed", "Strength", "Fire Resistance");
        add(manager, "FastPlace", "Right-click delay quality-of-life settings", ModuleCategory.PLAYER).bool("Blocks", true).bool("Items", false).number("Delay", 0, 0, 4);
        add(manager, "FastExp", "Experience bottle use helper", ModuleCategory.PLAYER).bool("Auto Mend", true).number("Throw Delay (ms)", 50, 0, 1000);
        add(manager, "AutoDrain", "Liquid bucket interaction helper", ModuleCategory.PLAYER).bool("Water", true).bool("Lava", false).number("Delay (ms)", 100, 0, 2000);
        add(manager, "HotbarRefill", "Hotbar stack refill settings", ModuleCategory.PLAYER).stringList("Items", "TNT Minecart", "End Crystal", "Ender Pearl", "Potion").number("Potion Slots", 3, 1, 3).mode("Mode", "Hover", "Hover", "Silent");
        add(manager, "InventoryCleaner", "Inventory cleanup list and thresholds", ModuleCategory.PLAYER).stringList("Trash List", "Rotten Flesh", "Dirt", "Cobblestone").bool("Keep Enchanted", true);
        add(manager, "NameProtector", "Local alias replacement for player names", ModuleCategory.MISC).bool("Chat", true).bool("Tab List", true).bool("Nametags", true);
        add(manager, "FriendList", "Friend name list and target filtering", ModuleCategory.MISC).stringList("Friends").bool("Prevent Targeting", true);
        add(manager, "EnemyList", "Enemy name list and target priority", ModuleCategory.MISC).stringList("Enemies").bool("Prioritize", true);
        add(manager, "ClientChat", "Torn chat commands and prefix", ModuleCategory.MISC).bool("Prefix", true).stringList("Commands", ".toggle", ".bind", ".config", ".friend", ".enemy", ".hud");
        add(manager, "ResourcePackStudio", "In-game resource pack browser and presets", ModuleCategory.MISC).bool("Quick Reload", true).bool("Show Presets", true);
        add(manager, "InputType", "Cross-platform input display handler", ModuleCategory.MISC).mode("Display", "Auto", "Auto", "Keyboard", "Controller");
        add(manager, "AccountManager", "Local session/account switcher UI settings", ModuleCategory.MISC).bool("Show Offline Profiles", true);
        add(manager, "BotController", "Bot mode controller and status dashboard", ModuleCategory.MISC).mode("Mode", "SMP Farming/Gathering", "Crystal PvP", "Sword PvP", "Mace", "Cart", "DiaSMP", "SMP Farming/Gathering").bool("Show Status", true).bool("Require Manual Start", true);
    }

    private static FeatureModule add(ModuleManager manager, String name, String description, ModuleCategory category) {
        FeatureModule module = new FeatureModule(name, description, category);
        ModuleBehaviors.attach(module);
        manager.register(module);
        return module;
    }
}
