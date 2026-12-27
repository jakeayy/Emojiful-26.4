package com.hrznstudio.emojiful.mixin.fabric;

import com.hrznstudio.emojiful.EmojifulFabric;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Gui.class)
public abstract class ScreenEmojifulMixin {

    @ModifyVariable(method = "setScreen(Lnet/minecraft/client/gui/screens/Screen;)V", at = @At("HEAD"), argsOnly = true)
    private Screen emojiful_replaceChatScreen(Screen screen) {
        return EmojifulFabric.ClientHandler.replaceChatScreen(screen);
    }
}
