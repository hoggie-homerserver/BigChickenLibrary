package net.bigchickenlibrary.mixin;

import net.bigchickenlibrary.core.BigChickenLibraryMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.RunArgs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        if (BigChickenLibraryMod.getInstance() != null) {
            BigChickenLibraryMod.getInstance().getScheduler().tick();
        }
    }
}
