package com.example.mod.mixins;

import net.minecraft.util.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Session.class)
public abstract class SessionMixin {

    @Shadow public abstract String getToken();

    @Inject(method = "getSessionType", at = @At("HEAD"), cancellable = true)
    public void onGetSessionType(CallbackInfoReturnable<Session.Type> cir) {

        if (this.getToken().equals("dummy_token")) {
            cir.setReturnValue(Session.Type.LEGACY);
        }

    }
}
