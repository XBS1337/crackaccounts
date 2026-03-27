package com.example.mod.mixins;

import com.example.mod.GuiAccountManager;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiMultiplayer.class)
public class GuiMultiplayerMixin extends GuiScreen {

    @Inject(method = "initGui", at = @At("RETURN"))
    public void injectButton(CallbackInfo ci) {

        this.buttonList.add(new GuiButton(999, this.width / 2 + 158, this.height - 52, 75, 20, "§bAccounts"));
    }

    @Inject(method = "actionPerformed", at = @At("HEAD"), cancellable = true)
    public void onButtonClick(GuiButton button, CallbackInfo ci) {
        if (button.id == 999) {

            this.mc.displayGuiScreen(new GuiAccountManager(this));

            ci.cancel();
        }
    }
}
