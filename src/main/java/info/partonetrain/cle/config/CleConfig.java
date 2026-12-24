package info.partonetrain.cle.config;

import info.partonetrain.cle.Cle;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public class CleConfig {
    private static final ModConfigSpec.Builder BUILDER;
    public static final ModConfigSpec SPEC;

    //general
    public static ModConfigSpec.BooleanValue FIX_HOPPER_INTERACTIONS;
    public static ModConfigSpec.BooleanValue CONTROLLED_HOPPERS;
    public static ModConfigSpec.BooleanValue COMPOST_DATAPACK;
    public static ModConfigSpec.BooleanValue OWN_RIGHT_CLICK_DATAPACK;
    public static ModConfigSpec.ConfigValue<String> MODIFIED_DAMAGE_DEALT;
    public static ModConfigSpec.ConfigValue<String> MODIFIED_DAMAGE_RECEIVED;
    public static ModConfigSpec.IntValue REPUTATIION_CAP_PER_DAY;
    public static ModConfigSpec.BooleanValue ATTACKS_MILLAGERS;
    public static ModConfigSpec.BooleanValue DESPAWNS_IN_MILLAGE;
    public static ModConfigSpec.BooleanValue DISABLE_DESPAWN_ALL_MOBS;
    public static ModConfigSpec.BooleanValue TRAVEL_BOOK_INFO_PANEL;
    public static ModConfigSpec.BooleanValue GRAPE_VINE_HARVEST;
    public static ModConfigSpec.BooleanValue ADD_FLEE_BLOCK_GOAL;
    public static ModConfigSpec.BooleanValue TAG_PLAYERS_IN_VILLAGE;
    public static ModConfigSpec.BooleanValue DISABLE_HARDCODED_EGG_CHECK;
    public static ModConfigSpec.BooleanValue CHANGE_TEAM_COLORS;
    public static ModConfigSpec.ConfigValue<List<? extends String>> SPECIFIC_COLORS;
    public static ModConfigSpec.ConfigValue<List<? extends String>> RANDOM_CONSUME_ITEMS;

    //items
    public static ModConfigSpec.BooleanValue USE_FOOD_COMPONENTS;
    public static ModConfigSpec.BooleanValue FOOD_GIVES_BOWL;
    public static ModConfigSpec.BooleanValue DRINK_GIVES_BOTTLE;
    public static ModConfigSpec.BooleanValue ALTERNATIVE_INUIT_TRIDENT;
    public static ModConfigSpec.BooleanValue ALTERNATIVE_MACES;
    public static ModConfigSpec.BooleanValue MILLAGERS_CONVERT_TO_ALTERNATIVES;
    public static ModConfigSpec.BooleanValue GHANA_SPEAR_REACH_INCREASE;
    //world
    public static ModConfigSpec.IntValue MAX_DISTANCE;
    public static ModConfigSpec.DoubleValue REJECTION_CHANCE;
    public static ModConfigSpec.ConfigValue<List<? extends String>> STRUCTURES_TO_AVOID;
        //site
    public static ModConfigSpec.DoubleValue MIN_BAND_VALUE; //SH
    public static ModConfigSpec.IntValue MAX_CORE_SPREAD_VALUE; //SH
    public static ModConfigSpec.DoubleValue MIN_GENTLE2_VALUE; //SM
    public static ModConfigSpec.DoubleValue MIN_CENTRE_WEIGHTED_VALUE; //SM
    public static ModConfigSpec.DoubleValue MIN_CONNECTED_VALUE; //SM
    public static ModConfigSpec.BooleanValue SITE_CHAT_COOLDOWN;
    public static ModConfigSpec.BooleanValue SITE_CHAT_MOVE_TO_HOTBAR;
    //network
    public static ModConfigSpec.BooleanValue DISABLE_VERSION_CHECK;
    //client
    public static ModConfigSpec.ConfigValue<String> SORT_CONSTRUCTIONS_PANEL;
    public static ModConfigSpec.BooleanValue READABLE_SCREENS;
    public static ModConfigSpec.BooleanValue PREVENT_KEYBINDS;
    public static ModConfigSpec.BooleanValue QUEST_HIGHLIGHTING;
    public static ModConfigSpec.BooleanValue DISABLE_SPEECH_NAMETAG;
    public static ModConfigSpec.BooleanValue DISABLE_SPEECH_CHAT;
    //malum
    public static ModConfigSpec.IntValue SPIRIT_REAP_REPUTATION_LOSS;
    //ars
    public static ModConfigSpec.ConfigValue<List<? extends String>> SPELL_EFFECT_REPUTATIONS;
    public static ModConfigSpec.BooleanValue SPELLS_CAUSE_DISCOVERY;
    //quark
    public static ModConfigSpec.BooleanValue SIMPLE_HARVEST_NON_PLAYERS;
    //ftbchunks
    public static ModConfigSpec.BooleanValue DISALLOW_CLAIMING_VILLAGE;
    public static ModConfigSpec.BooleanValue ONE_OF_US_EXCEPTION;

    static {
        BUILDER = new ModConfigSpec.Builder();
        registerConfig(BUILDER);
        SPEC = BUILDER.build();
    }

    public static void registerConfig(ModConfigSpec.Builder builder) {

        BUILDER.push("General");

        FIX_HOPPER_INTERACTIONS = BUILDER
                .comment("If true, prevent hopper interactions with Locked Chests blocks that belong to buildings")
                .comment("Locked Chests should not work with standard modded item transfers (i.e., Create chutes) regardless of this config, because they lack Capabilities")
                .comment("They only work with hoppers by default due to inheriting vanilla chest code")
                .comment("However, other modded hoppers may or may not be affected by this - it depends on how they were implemented")
                .define("Fix Hopper Interactions", true);

        CONTROLLED_HOPPERS = BUILDER
                .comment("If true, Controlled Hoppers will be craftable and function")
                .comment("Create Controlled Hoppers by either crafting a hopper with a controlled village scroll or by shift-right-clicking a hopper block")
                .comment("Controlled Hoppers allow for inserting and exporting from controlled millage chests even when Prevent Hopper Interactions is false")
                .comment("This will not function if Prevent Hopper Interactions is false, but the option is provided separately in case you want to have only this disabled")
                .comment("Technical note: controlled hoppers do not have an item form, only block and block entity, as they use a custom item component")
                .define("Controlled Hoppers", true);

        COMPOST_DATAPACK = BUILDER
                .comment("If true, enables a datapack containing composter values for Millenaire crops and related blocks will be enabled")
                .define("Compost Datapack", true);

        OWN_RIGHT_CLICK_DATAPACK = BUILDER
                .comment("If true, enables a datapack that tags various vanilla and modded items with `#millenaire:own_right_click`, which allows them to be used on villagers instead of opening the villager's menu")
                .comment("(As of 9.1.0 this only applies to bandits, which is a bug that needs to be fixed in the main mod)")
                .define("Own Right Click Datapack", true);

        MODIFIED_DAMAGE_DEALT = BUILDER
                .comment("Entities in the entity type tag " + Cle.MILLAGERS_DEAL_MODIFIED_DAMAGE_TO.location() + " will take modified damage when attacked by millagers")
                .comment("The format of this is (operation)(value), so for example \"x2\" will make entities take twice as much damage and \"+2\" will make entities take 2 more damage")
                .define("Modified Damage Dealt", "x2");

        MODIFIED_DAMAGE_RECEIVED = BUILDER
                .comment("Entities in the entity type tag " + Cle.MILLAGERS_TAKE_MODIFIED_DAMAGE_FROM.location() + " will deal modified damage when attacking millagers")
                .comment("The format is the same as above")
                .define("Modified Damage Received", "/2");

        ATTACKS_MILLAGERS = BUILDER
                .comment("If true, any entity in the the entity type tag " + Cle.HUNTS_MILLAGERS.location() + " will hunt millagers, even if their original logic said they should not")
                .comment("(This is a config option unlike the other tags because it has the potential to introduce lag)")
                .define("Hunts Millagers", true);

        DESPAWNS_IN_MILLAGE = BUILDER
                .comment("If true, any entity in the the entity type tag " + Cle.DESPAWNS_IN_MILLAGE.location() + " will despawn if it is within the bounds of a millage")
                .comment("This is a distinct mechanic from individual buildings with the despawnallmobs tag")
                .comment("(Similar to Hunts Millagers, this has the potential to introduce lag)")
                .define("Despawns In Millage", true);

        DISABLE_DESPAWN_ALL_MOBS = BUILDER
                .comment("If true, the mechanic that despawns mobs near buildings with the \"despawnallmobs\" tag is disabled")
                .comment("By default only special buildings such as the Pantheon have this tag")
                .define("Disable Despawn All Mobs", false);

        REPUTATIION_CAP_PER_DAY = BUILDER.comment("If greater than -1, the maximum amount of reputation a player can gain with per village per Minecraft day")
                .comment("This can be used to ensure players don't just dump stacks of donations into a village and instantly be considered friends")
                .comment("For reference, the reputation 'FRIEND OF THE VILLAGE' happens at 8192 points, and the reputation 'ONE OF US' happens at 32768 points")
                .comment("This also affects player reputation for entire culture; a tenth of all reputation gained at a village is gained as culture reputation")
                .defineInRange("Reputation Cap per Day", -1, -1, 32768);

        TRAVEL_BOOK_INFO_PANEL = BUILDER.comment("If true, Millenaire's Travel Book will open the Millenaire Info Panel instead of the Travel Book screen")
                .comment("(While this is enabled the Travel Book can still be opened from the Info Panel, or by shift-right-clicking with the book)")
                .define("Travel Book Info Panel", false);

        GRAPE_VINE_HARVEST = BUILDER.comment("If true, Grape Vines will be right-clickable like Sweet Berry Bushes if the player has learned how to plant grapes")
                .comment("(It seems unintentional that it isn't like this by default: Grape Vine block extends BushBlock, but it doesn't override useWithoutItem)")
                .define("Grape Vine Right Click", true);

        ADD_FLEE_BLOCK_GOAL = BUILDER.comment("If true, millagers will have a flee block AI goal added to them, where they will run away from any block near them in the tag " + Cle.MILLAGERS_AFRAID_OF.location().toString())
                .comment("If the millager isn't a bandit, any players nearby will be blamed for it, and their reputation reduced")
                .comment("This has a minimal performance impact")
                .define("Add Flee Block Goal", true);

        TAG_PLAYERS_IN_VILLAGE = BUILDER.comment("If true, players will have the nbt tag cle.in_millage applied to them when they are within 50 blocks of a village's center")
                .comment("This can be useful for advancements. This can have a tiny performance impact")
                .define("Tag Players In Millage", true);

        DISABLE_HARDCODED_EGG_CHECK = BUILDER.comment("If true, the hardcoded check for a minecraft:egg in every child millager's home every night that increases their growth is disabled")
                .comment("This check is technically redundant as there are already minecraft:egg in the villager config json, as indicated by this comment in default.json:")
                .comment("\"Valeur = growth bonus (growth += value + random(value)). Trié par valeur descendante. Egg est aussi dans cette liste (iso-legacy) en plus du cas spécial dans le code.\"")
                .comment("which translates to:")
                .comment("\"Value = growth bonus (growth += value + random(value)). Sorted by descending value. 'Egg' is also included in this list (legacy parity), in addition to the special case in the code.\"")
                .define("Disable Hardcoded Egg Check", true);

        CHANGE_TEAM_COLORS = BUILDER.comment("If true, Millagers will have their team color (from the vanilla teams mechanic) changed instead of using the default pure-white")
                .comment("The team color used for a millager is either: red if it always hostile, a culture color defined below, or an automatically generated color based on culture name")
                .comment("This affects millagers inflicted with the Glowing effect, but also the Quest Highlighting option")
                .define("Change Team Colors", true);

        SPECIFIC_COLORS = BUILDER.comment("Specific colors to use for certain cultures in certain contexts (such as the above option), in the format <culture name>,<ARGB int color>")
                .comment("For example, \"norman,-16711936\" would make normans solid green")
                .comment("If a culture is not listed here, its color will be automatically generated based on its name")
                .defineListAllowEmpty("Specific Colors", List.of(), () -> "", obj -> obj instanceof String);

        RANDOM_CONSUME_ITEMS = BUILDER.comment("Items in millage chests that will be randomly consumed (25% chance) at night")
                .comment("Each millager rolls this each night and if one of these items is found they will consume one and stop checking for the night")
                .comment("This is useful if you want to make modded items sellable to millagers and simulate them being \"used up\" but they don't actually have a use")
                .defineListAllowEmpty("Random Consume Items", List.of("minecraft:barrier"), () -> "", obj -> obj instanceof String);

        BUILDER.pop();

        builder.push("Items");

        USE_FOOD_COMPONENTS = BUILDER
                .comment("If true, Millenaire foods will use vanilla food components")
                .comment("This can enhance compatibility with mods like AppleSkin")
                .comment("However, other mods that utilize this component probably will not correctly account for the food's durability")
                .define("Use Food Components", true);

        FOOD_GIVES_BOWL = BUILDER
                .comment("If true, foods such as Yogurt and Curry will give the player a bowl after it is eaten (only in survival)")
                .define("Food Gives Bowl", false);

        DRINK_GIVES_BOTTLE = BUILDER
                .comment("If true, all drinks will give the player a glass bottle after it is drunk (only in survival)")
                .define("Drink Gives Bottle", false);

        ALTERNATIVE_INUIT_TRIDENT = BUILDER
                .comment("If true, any Inuit Tridents obtained by survival mode players will behave like a Minecraft trident instead of a sword")
                .comment("WARNING: this auto-replaces millenaire:inuittrident in player inventories with cle:inuit_trident")
                .define("Alternative Inuit Trident", true);

        ALTERNATIVE_MACES = BUILDER
                .comment("If true, any Mayan or Byzantine Maces obtained by survival mode players will behave like a Minecraft mace instead of a sword")
                .comment("WARNING: this auto-replaces millenaire:mayan_mace and millenaire:byzantine_mace in player inventories with the Cle versions")
                .define("Alternative Maces", true);

        MILLAGERS_CONVERT_TO_ALTERNATIVES = BUILDER
                .comment("If true, any alternative items that are enabled above will also be converted in Millager inventories")
                .comment("This puts a \"cle_millagers_convert_to_alternatives\" folder in your millenaire-custom folder, so millagers can actually use these items. Delete it if you set the option back to false")
                .define("Millagers Convert to Alternative Items", true);

        GHANA_SPEAR_REACH_INCREASE = BUILDER
                .comment("If true, the Ghana Spear will have its reach increased by 1 block")
                .comment("NOTE: GHANA CULTURE IS NOT YET IMPLEMENTED IN MILLENAIRE")
                .define("Ghana Spear Reach Increase", true);

        builder.pop();

        BUILDER.push("Network");

        DISABLE_VERSION_CHECK = BUILDER.comment("If true, Millenaire's version check will be disabled")
                .comment("Otherwise, this occurs 60 seconds after a player logs in and queries a millenaire.org endpoint")
                .comment("If your installed version is outdated, it sends you a message in chat")
                .comment("But it can be annoying if for instance you are playing on a modpack that hasn't updated yet")
                .define("Disable Version Check", false);

        BUILDER.pop();

        BUILDER.push("World");

        MAX_DISTANCE = BUILDER.comment("If not 0, the max distance from world spawn at which Millenaire villages and long buildings can generate")
                .comment("This can be used in combination with the spawnProtectionRadius option in Millenaire server config to define a square region around world spawn in which villages are allowed to generate")
                .defineInRange("Max Radius", 0, 0, 12_550_821);

        REJECTION_CHANCE = BUILDER.comment("If not 0, chance that a millage/lone building generation attempt will be randomly rejected")
                .comment("This can be used to make millages less frequent")
                .defineInRange("Rejection Chance", 0.0, 0.0, 0.99);

        /* MILLENAIRE ALREADY HAS CODE FOR THIS
        MIN_DISTANCE_FROM_STRUCTURES = BUILDER.comment("Minimum distance from structures for millages/lone buildings")
                        .comment("Format is <structure ID or structure tag>,<min distance in blocks>")
                        .comment("This can make village placement take much longer as it essentially has to scan the world for structures the same way the /locate structure command does")
                        .define("Min Distance From Structures", List.of(
                                "#minecraft:village,150",
                                "minecraft:desert_pyramid,100"));
         */

        STRUCTURES_TO_AVOID = BUILDER.comment("Structure IDs to add to Millenaire's built-in structure avoidance logic")
                .comment("Millenaire already avoids structures like vanilla igloos and desert pyramids, this just adds more structures to that logic")
                .comment("Keep in mind the more of these there are, the longer a millage/lone building will take to be placed")
                .defineListAllowEmpty("Structures To Avoid", List.of(BuiltinStructures.OCEAN_MONUMENT.location().toString()), () -> "", obj -> obj instanceof String);

        //read in SuperJankEarlyConfigReader
            BUILDER.push("Site Settings (Experimental)");

            MIN_BAND_VALUE = BUILDER.comment("If not -1, the value used by Millenaire's SiteHunter to determine if a site has enough flat-enough terrain")
                    .comment("JVM arg \"millenaire.siteBand\" takes precedence over this option, if present")
                    .comment("<0.7 is less restrictive, >0.7 is more restrictive")
                    .defineInRange("Min Band", -1D, -1D, 1.0);

            MAX_CORE_SPREAD_VALUE = BUILDER.comment("If not -1, the value used by Millenaire's SiteHunter to determine acceptable ranges of elevation for the center of the village")
                    .comment("JVM arg \"millenaire.siteCoreSpread\" takes precedence over this option, if present")
                    .comment("<10 is more restrictive, >10 is less restrictive")
                    .defineInRange("Max Core Spread", -1, -1, 100);

            MIN_GENTLE2_VALUE = BUILDER.comment("If not -1, the value used by Millenaire's SiteMeasures to determine if a site has enough gently sloped terrain")
                            .comment("JVM arg \"millenaire.siteGentle\" takes precedence over this option, if present")
                            .comment("<0.7 is less restrictive, >0.7 is more restrictive")
                            .defineInRange("Min Gentle2", -1D, -1D, 1.0D);

            MIN_CENTRE_WEIGHTED_VALUE = BUILDER.comment("If not -1, the value used by Millenaire's SiteMeasures to determine if a site has enough gently sloped terrain in the center of the village")
                            .comment("JVM arg \"millenaire.siteWeighted\" takes precedence over this option, if present")
                            .comment("<0.75 is less restrictive, >0.75 is more restrictive")
                            .defineInRange("Min Centre Weighted", -1D, -1D, 1.0D);

            MIN_CONNECTED_VALUE = BUILDER.comment("If not -1, the value used by Millenaire's SiteMeasures to determine if a site has enough \"connected\" terrain")
                            .comment("JVM arg \"millenaire.siteConnected\" takes precedence over this option, if present")
                            .comment("<0.6 is less restrictive, >0.6 is more restrictive")
                            .defineInRange("Min Connected", -1D, -1D, 1.0D);

            SITE_CHAT_COOLDOWN = builder.comment("If true, a cooldown will be applied to the SiteHunter hints (i.e. 'You hear distant voices...') so they don't spam your chat")
                    .comment("This is usually only necessary if you have made the settings above less restrictive, as it tends to find more valid sites in that case")
                    .comment("But it is enabled by default because it's technically still possible for it to find many sites")
                    .define("Site Chat Cooldown", true);

            SITE_CHAT_MOVE_TO_HOTBAR = builder.comment("If true, SiteHunter hints will be moved to the above the hotbar instead of a chat message")
                    .define("Site Chat Move to Hotbar", false);

            BUILDER.pop();

        BUILDER.pop();

        BUILDER.push("Client");

        SORT_CONSTRUCTIONS_PANEL = BUILDER.comment("If this option is not empty, the Constructions panel in any town hall will attempt to sort its list by moving items that contain matching strings in its target to the bottom")
                .comment("This should make more important buildings appear first and less important buildings appear last")
                .comment("Separate entries by comma. Entries should not include spaces.")
                .define("Sort Constructions Panel", "wall,tower");

        READABLE_SCREENS = builder.comment("If true, several instances of text colors in Millenaire's GUIs will be changed to make them more readable")
                .comment("No more squinting over bright green text")
                .define("Readable Screens", true);

        PREVENT_KEYBINDS = BUILDER.comment("If true, Millenaire's keybindings will not be registered")
                .comment("There is currently no alternative to the Stance key, however")
                .define("Prevent Keybindings", false);

        QUEST_HIGHLIGHTING = BUILDER.comment("If millagers related to accepted quests should be highlighted as if they had the Glowing effect or not")
                .define("Quest Highlighting", true);

        DISABLE_SPEECH_NAMETAG = BUILDER.comment("If millagers should not show their speech text above their names")
                .define("Disable Speech on Nametags", false);

        DISABLE_SPEECH_CHAT = BUILDER.comment("If millagers should not show their speech in chat like other players")
                .comment("Note: millenaire-server.toml's sentenceDistance options still applies, and the multiplayer version is set to 0 by default")
                .define("Disable Speech in Chat", false);

        BUILDER.pop();

        BUILDER.push("Malum");

        SPIRIT_REAP_REPUTATION_LOSS = BUILDER
                .comment("The amount of reputation lost for reaping Spirits nearby a non-hostile millager")
                .comment("Set to -1 for no loss")
                .defineInRange("Spirit Reap Reputation Loss", 4, -1, 8192);

        BUILDER.pop();

        BUILDER.push("Ars Nouveau");

        SPELL_EFFECT_REPUTATIONS = BUILDER
                .comment("A map of spell effects to integers, that when resolved on a non-hostile millager, will affect reputation with their village")
                .comment("The number of amplifies in the spell recipe will multiply the value provided")
                .defineListAllowEmpty("Spell Effect Reputations", List.of(
                        "ars_nouveau:glyph_bubble,-4",
                        "ars_nouveau:glyph_cold_snap,-5",
                        "ars_nouveau:glyph_crush,-3",
                        "ars_nouveau:glyph_cut,-3",
                        "ars_nouveau:glyph_exchange,-2",
                        "ars_nouveau:glyph_explosion,-8",
                        "ars_nouveau:glyph_fangs,-9",
                        "ars_nouveau:glyph_flare,-3",
                        "ars_nouveau:glyph_freeze,-3",
                        "ars_nouveau:glyph_gravity,-2",
                        "ars_nouveau:glyph_harm,-3",
                        "ars_nouveau:glyph_heal,1",
                        "ars_nouveau:glyph_ignite,-6",
                        "ars_nouveau:glyph_gust,-4",
                        "ars_nouveau:glyph_launch,-4",
                        "ars_nouveau:glyph_leap,-4",
                        "ars_nouveau:glyph_lightning,-9",
                        "ars_nouveau:glyph_pull,-3",
                        "ars_nouveau:glyph_snare,-5",
                        "ars_nouveau:glyph_summon_undead,-9",
                        "ars_nouveau:glyph_summon_vex,-9",
                        "ars_nouveau:glyph_summon_wolves,-9",
                        "ars_nouveau:glyph_wind_burst,-4",
                        "ars_nouveau:glyph_wind_shear,-4",
                        "ars_nouveau:glyph_wither,-7",

                        "ars_elemental:glyph_cauterize,-4",
                        "ars_elemental:glyph_cavitate,-4",
                        "ars_elemental:glyph_charm,9",
                        "ars_elemental:glyph_conflagrate,-8",
                        "ars_elemental:glyph_geyser,-6",
                        "ars_elemental:glyph_discharge,-5",
                        "ars_elemental:glyph_mist,-2",
                        "ars_elemental:glyph_nullify_defense,-4",
                        "ars_elemental:glyph_oxidize,-5",
                        "ars_elemental:glyph_phantom_grasp,-3",
                        "ars_elemental:glyph_phantom_grasp,-3",
                        "ars_elemental:glyph_poison_spores,-4",
                        "ars_elemental:glyph_rage,-9",
                        "ars_elemental:glyph_slip_feet,-3",
                        "ars_elemental:glyph_spark,-4",
                        "ars_elemental:glyph_spike,-6",
                        "ars_elemental:glyph_summon_bee,-9",
                        "ars_elemental:glyph_summon_slime,-9",
                        "ars_elemental:glyph_water_jet,-5",
                        "ars_elemental:glyph_watery_grave,-7",

                        "ars_hex:glyph_soul_shatter,-9"
                ), () -> "", obj -> obj instanceof String);

        SPELLS_CAUSE_DISCOVERY = BUILDER.comment("If true, casting a spell on a non-hostile millager will cause the player to discover the millager type in the travel book if they haven't already")
                .define("Spells Cause Discovery", true);

        BUILDER.pop();

        BUILDER.push("Quark");

        SIMPLE_HARVEST_NON_PLAYERS = BUILDER.comment("Cle makes Quark's Simple Harvest feature always check if players have the requisite knowledge of a Millenaire crop before letting them harvest")
                .comment("However, non-players (i.e., fake players and other automated right-click blocks) are in theory still capable of triggering this check, which would always fail.")
                .comment("Setting this to true allows non players to simple harvest")
                .define("Simple Harvest Non Players", false);

        BUILDER.pop();

        BUILDER.push("FTB Chunks");

        DISALLOW_CLAIMING_VILLAGE = BUILDER.comment("If true, you will not be allowed to claim chunks in a millage that is not controlled by you")
                .comment("An exception to this is if the below One Of Us Exception option is enabled")
                .define("Disallow Claiming Village", false);

        ONE_OF_US_EXCEPTION = BUILDER.comment("If true, you will be allowed to claim chunks in uncontrolled millages if you have the One Of Us reputation with them")
                .define("One Of Us Exception", true);

        BUILDER.pop();

        /*
        BUILDER.push("JEI");

        JEI_ENABLED = BUILDER.define("JEI integration enabled", true);

        BUILDER.pop();
         */

    }


}
