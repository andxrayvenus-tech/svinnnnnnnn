package com.example.nopiglinportals.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HoglinEntity;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(
            method = "moveToWorld(Lnet/minecraft/server/world/ServerWorld;)Lnet/minecraft/entity/Entity;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void nopiglinportals$blockOverworldEntry(ServerWorld destination, CallbackInfoReturnable<Entity> cir) {
        Entity self = (Entity) (Object) this;

        boolean isNetherMob = self instanceof PiglinEntity          // пиглины + пиглин-бруты
                || self instanceof ZombifiedPiglinEntity             // свинозомби
                || self instanceof HoglinEntity;                     // хоглины

        if (isNetherMob && destination.getRegistryKey() == World.OVERWORLD) {
            self.setPortalCooldown(300);
            cir.setReturnValue(self);
        }
    }
}
