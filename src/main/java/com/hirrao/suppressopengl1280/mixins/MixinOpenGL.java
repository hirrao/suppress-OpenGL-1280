package com.hirrao.suppressopengl1280.mixins;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MixinOpenGL {

    @Inject(method = "checkGLError", at = @At("HEAD"), cancellable = true)
    private void skipErrorCheck(String msg, CallbackInfo ci) {
        ci.cancel();
    }
}
