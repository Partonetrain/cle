package info.partonetrain.cle;

import info.partonetrain.cle.config.ParsedConfigs;
import info.partonetrain.cle.mixin.PlayerCultureReputationAccessor;
import info.partonetrain.cle.mixin.VillageReputationAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.fml.loading.FMLEnvironment;
import org.millenaire.ReputationConstants;
import org.millenaire.building.BuildingId;
import org.millenaire.culture.ModCultures;
import org.millenaire.culture.VillagerType;
import org.millenaire.discovery.DiscoveryTracker;
import org.millenaire.entity.MillVillager;
import org.millenaire.village.*;

import java.util.*;

public class CleUtils {

    public static Map<String, Integer> calculatedColorCache = new HashMap<>();

    public static Map<UUID, Integer> playerRepNotifCooldowns = new HashMap<>();
    public static Map<UUID, Integer> playerSiteHunterNotifCooldowns = new HashMap<>();

    public static final int REP_COOLDOWN = 500;
    public static final int SITE_COOLDOWN = 200;

    public static void tickCooldowns(){
        tickCooldown(playerRepNotifCooldowns);
        tickCooldown(playerSiteHunterNotifCooldowns);
    }

    public static void tickCooldown(Map<UUID, Integer> cooldown){
        if(cooldown.isEmpty()){
            return;
        }
        List<UUID> removes = new ArrayList<>();
        for(UUID uuid : cooldown.keySet()){
            int left = cooldown.get(uuid) - 1;
            if(left < 0){
                removes.add(uuid);
            } else {
                cooldown.put(uuid, left);
            }
        }
        removes.forEach(cooldown::remove);
    }

    public static boolean changeNearbyPlayerReputationFromPlayer(ServerLevel serverLevel, ServerPlayer player, int amount, LinkedHashMap<String, String> langKeysWithPlaceholders) {
        List<MillVillager> nearbyMillagers = serverLevel.getEntitiesOfClass(MillVillager.class, player.getHitbox().inflate(7));
        if(nearbyMillagers.isEmpty()){
            return false;
        }

        for(MillVillager millager : nearbyMillagers){
            if(isMillagerHostileTowards(millager, player)){
                //NO-OP
            }
            else{
                Village village = Village.resolve(serverLevel, millager.getVillageId());
                if(village != null) {
                    int oldRep = village.getReputation().get(player.getUUID());
                    int newRep = village.adjustReputation(serverLevel, player.getUUID(), amount);
                    printAdjustedReputation(oldRep, amount, newRep, "changeNearbyPlayerReputationFromPlayer");

                    if (langKeysWithPlaceholders.get("cle.malum.millager_afraid_spirit_harvest.2") != null || langKeysWithPlaceholders.get("cle.malum.millager_afraid_spirit_harvest.2.proper") != null) {
                        langKeysWithPlaceholders.put("cle.malum.millager_afraid_spirit_harvest.3", millager.getFirstName() + " " + millager.getFamilyName());
                    }

                    MutableComponent actionBarMessage = Component.empty();
                    for (String key : langKeysWithPlaceholders.keySet()) {
                        String placeholder = langKeysWithPlaceholders.get(key);
                        if (placeholder != null) {
                            actionBarMessage.append(Component.translatable(key, placeholder));
                        } else {
                            actionBarMessage.append(Component.translatable(key));
                        }
                    }

                    player.displayClientMessage(actionBarMessage, true);
                    addParticlesAroundEntity(ParticleTypes.ANGRY_VILLAGER, millager, (ServerLevel) millager.level());
                    return true;
                }
            }
        }

        return false;
    }


    //returns false if no player was found, villager was hostile, or villager did not belong to a village.
    public static boolean changeNearbyPlayerReputationFromMillager(MillVillager villager, ServerLevel serverLevel, int amount, LinkedHashMap<String, String> langKeysWithPlaceholders){
        if(isMillagerAlwaysHostile(villager)) return false;

        List<ServerPlayer> nearbyPlayers = serverLevel.getEntitiesOfClass(ServerPlayer.class, villager.getHitbox().inflate(5));

        if(nearbyPlayers.isEmpty()){
            return false;
        }

        for(ServerPlayer player : nearbyPlayers){
            if(isMillagerHostileTowards(villager, player)){
                //NO-OP
            }
            else {
                Village village = Village.resolve(serverLevel, villager.getVillageId());
                if (village != null) {
                    int oldRep = village.getReputation().get(player.getUUID());
                    int newRep = village.adjustReputation(serverLevel, player.getUUID(), amount);
                    printAdjustedReputation(oldRep, amount, newRep, "changeNearbyPlayerReputationFromMillager");

                    MutableComponent actionBarMessage = constructActionBarMessage(langKeysWithPlaceholders);
                    player.displayClientMessage(actionBarMessage, true);
                    return true;
                }
            }
        }
        return false;
    }

    public static MutableComponent constructActionBarMessage(LinkedHashMap<String, String> langKeysWithPlaceholders){
        MutableComponent actionBarMessage = Component.empty();
        for(String key : langKeysWithPlaceholders.keySet()){
            String placeholder = langKeysWithPlaceholders.get(key);
            if(placeholder != null){
                actionBarMessage.append(Component.translatable(key, placeholder));
            }
            else{
                actionBarMessage.append(Component.translatable(key));
            }
        }
        return actionBarMessage;
    }

    public static void addParticlesAroundEntity(ParticleOptions particleOption, LivingEntity livingEntity, ServerLevel serverLevel) {
        for(int i = 0; i < 3; ++i) {
            serverLevel.sendParticles(particleOption,
                    livingEntity.getRandomX(1.0), livingEntity.getRandomY() + 1.0, livingEntity.getRandomZ(1.0),
                    1,
                    livingEntity.getRandom().nextGaussian() * 0.02, livingEntity.getRandom().nextGaussian() * 0.02, livingEntity.getRandom().nextGaussian() * 0.02,
                    0);
        }
    }

    public static void addParticlesToBlock(ParticleOptions particleOptions, BlockPos pos, ServerLevel serverLevel){
        serverLevel.sendParticles(particleOptions, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 1, 0, 0, 0, 0);
    }

    public static void resetReputation(Village village, ServerPlayer player){
        VillageReputationAccessor vra = (VillageReputationAccessor)village.getReputation();
        vra.cle$getReputations().put(player.getUUID(), 0);
        player.sendSystemMessage(Component.literal("Reputation with " + village.getVillageName() + " reset"));
        PlayerCultureReputationAccessor pcra = (PlayerCultureReputationAccessor) PlayerCultureReputation.get((ServerLevel) player.level());
        Map<UUID, Map<ResourceLocation, Integer>> data = pcra.cle$getData();
        ResourceLocation cultureID = village.getCultureId();
        Map<ResourceLocation, Integer> culturesToRep = data.get(player.getUUID());
        culturesToRep.put(cultureID, 0);
        data.put(player.getUUID(), culturesToRep);
        player.sendSystemMessage(Component.literal("Reputation with " + cultureID.toString() + " reset"));
    }

    public static void informPlayerRepCapReached(ServerLevel serverLevel, UUID playerUUID, String villageName){
        if(playerRepNotifCooldowns.containsKey(playerUUID)){
            return;
        }
        else{
            ServerPlayer player = (ServerPlayer) serverLevel.getPlayerByUUID(playerUUID);
            MutableComponent actionBarMessage = Component.translatable("cle.reputation_cap_reached", villageName);
            player.displayClientMessage(actionBarMessage, true);
            player.playNotifySound(SoundEvents.VILLAGER_NO, player.getSoundSource(), 0.25F, 1.0F);
            playerRepNotifCooldowns.put(playerUUID, REP_COOLDOWN);
        }
    }

    public static void printAdjustedReputation(int before, int amount, int after, String cause){
        String print = "Reputation adjusted by " + cause + " : " + before + "->" + amount + "=" + after;
        if(!FMLEnvironment.production){
            Minecraft.getInstance().player.displayClientMessage(Component.literal(print), false);
        }
        Cle.LOGGER.info(print);
    }

    public static boolean isMillagerAlwaysHostile(MillVillager millager){
        VillagerType vType = ModCultures.getVillagerType(millager.getVillagerTypeId());
        return (vType != null && vType.isHostile()) || millager.isRaiderEntity();
    }

    public static boolean isMillagerHostileTowards(MillVillager millager, ServerPlayer serverPlayer){
        if(isMillagerAlwaysHostile(millager)){
            return true;
        }
        else{
            Village village = Village.resolve(serverPlayer.serverLevel(), millager.getVillageId());
            if(village == null){
                return false;
            }
            VillageReputation vRep = village.getReputation();
            if(vRep != null){
                int rep = vRep.get(serverPlayer.getUUID());
                if(rep <= ReputationConstants.BOYCOTT_THRESHOLD){ //TODO this is just when they stop trading. figure out when they actually attack you
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isPlayerInVillage(ServerPlayer serverPlayer){
        if(serverPlayer.level().dimension() != ServerLevel.OVERWORLD){
            return false;
        }

        boolean inMillage;
        VillageSavedData savedData = VillageSavedData.get((ServerLevel) serverPlayer.level());
        Village village = savedData.getVillageManager().findNearestVillage(serverPlayer.blockPosition(), 50);
        if(village == null){
            inMillage = false;
        }
        else{
            if(village.isLoneBuilding()){
                inMillage = false;
            }
            else{
                inMillage = true;
            }
        }

        //Cle.LOGGER.info("isPlayerInVillage: " + inMillage);
        return inMillage;
    }

    public static boolean isTestingMillager(MillVillager millager){
        return millager.isNoAi();
    }

    //kinda sorta similar idea to what future locator bar does?
    public static int colorRotation = 2;
    public static int getARGBfromCultureName(String cultureName){
        if(cultureName.length() < 3){
            return -1;
        }
        if(ParsedConfigs.specificColors.containsKey(cultureName)){
            return ParsedConfigs.specificColors.get(cultureName);
        }
        if(calculatedColorCache.containsKey(cultureName)){
            return calculatedColorCache.get(cultureName);
        }

        int hash = cultureName.hashCode();
        //rotate for variety
        hash = colorRotation % 2 == 0 ? Integer.rotateLeft(hash, colorRotation) : Integer.rotateRight(hash, colorRotation);
        colorRotation++;
        float hue = (hash >>> 16) / 65535f; //top 16 bits of hash divided by largest value possible,
        //get a float between 0 and 1

        //we want bright distinct colors so use HSV.
        int color = java.awt.Color.HSBtoRGB(hue, 0.9f, 0.9f);

        calculatedColorCache.put(cultureName, color);
        return color;
    }

    public static Village getVillageFromBuildingId(ServerLevel serverLevel, BuildingId buildingId){
        return VillageSavedData.get(serverLevel).getVillageManager().findVillageContaining(buildingId);
    }

    public static void discoverVillagerType(ServerPlayer serverPlayer, MillVillager millVillager){
        ServerLevel sl = (ServerLevel) serverPlayer.level();
        VillagerType vType = ModCultures.getVillagerType(millVillager.getVillagerTypeId());
        if (vType != null) {
            String cultureKey = vType.culture().getPath();
            String villagerKey = millVillager.getVillagerTypeId().getPath();

            DiscoveryTracker tracker = DiscoveryTracker.get(sl);
            if (tracker.unlockVillager(serverPlayer.getUUID(), cultureKey, villagerKey)) {
                serverPlayer.sendSystemMessage(Component.translatable("travelbook.discovered.villager", new Object[]{vType.nativeName()}));
            }
        }
    }

}
