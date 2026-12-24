package info.partonetrain.cle.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import info.partonetrain.cle.Cle;
import info.partonetrain.cle.CleUtils;
import info.partonetrain.cle.config.CleConfig;
import info.partonetrain.cle.config.SlightlyLessJankEarlyConfigReader;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.millenaire.world.SiteHunter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(SiteHunter.class)
public class SiteHunterMixin {

    //MIN_BAND
    @ModifyArg(method = "<clinit>", at= @At(value = "INVOKE", target = "Lorg/millenaire/world/SiteHunter;floatProp(Ljava/lang/String;F)F", ordinal = 0), index = 1)
    private static float cle$clinit1(float fallback){
        SlightlyLessJankEarlyConfigReader.readConfigsEarly();
        if(SlightlyLessJankEarlyConfigReader.minBand != -1){
            return (float) SlightlyLessJankEarlyConfigReader.minBand;
        }
        return fallback;
    }

    //MAX_CORE_SPREAD
    @ModifyArg(method = "<clinit>", at= @At(value = "INVOKE", target = "Ljava/lang/Integer;getInteger(Ljava/lang/String;I)Ljava/lang/Integer;", ordinal = 1), index = 1)
    private static int cle$clinit2(int fallback){
        SlightlyLessJankEarlyConfigReader.readConfigsEarly();
        if(SlightlyLessJankEarlyConfigReader.maxCoreSpread != -1){
            return SlightlyLessJankEarlyConfigReader.maxCoreSpread;
        }
        return fallback;
    }

    @WrapOperation(method = "hint", at=@At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;sendSystemMessage(Lnet/minecraft/network/chat/Component;)V"))
    private static void cle$hint(ServerPlayer instance, Component component, Operation<Void> original){
        if(CleConfig.SITE_CHAT_COOLDOWN.get()){
            if(CleUtils.playerSiteHunterNotifCooldowns.containsKey(instance.getUUID())){
                Cle.LOGGER.info("Discarded site hunter notification ");
            }
            else{
                CleUtils.playerSiteHunterNotifCooldowns.put(instance.getUUID(), CleUtils.SITE_COOLDOWN);
                if(CleConfig.SITE_CHAT_MOVE_TO_HOTBAR.get()){
                    instance.displayClientMessage(component, true);
                }
                else {
                    original.call(instance, component);
                }
            }
        }
        else{
            if(CleConfig.SITE_CHAT_MOVE_TO_HOTBAR.get()){
                instance.displayClientMessage(component, true);
            }
            else {
                original.call(instance, component);
            }
        }
    }
}
