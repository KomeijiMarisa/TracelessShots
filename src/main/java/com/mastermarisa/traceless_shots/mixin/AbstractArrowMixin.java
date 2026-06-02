package com.mastermarisa.traceless_shots.mixin;

import com.mastermarisa.traceless_shots.config.GeneralConfig;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({AbstractArrow.class})
public abstract class AbstractArrowMixin extends Projectile {
    @Shadow
    private int life;

    protected AbstractArrowMixin(EntityType<? extends Projectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Redirect(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/projectile/AbstractArrow;tickDespawn()V"
            )
    )
    private void redirectTickDespawn(AbstractArrow self) {
        this.life++;
        if (this.life >= GeneralConfig.ARROW_DESPAWN_TIME.get()) {
            self.discard();
        }
    }

    @Inject(
            method = "tickDespawn",
            at = @At("HEAD"),
            cancellable = true
    )
    protected void onTickDespawn(CallbackInfo ci) {
        this.life++;
        if (this.life >= GeneralConfig.ARROW_DESPAWN_TIME.get()) {
            this.discard();
        }
        ci.cancel();
    }
}