package com.xitssunny.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import net.minecraft.client.render.Camera;

@Mixin(Camera.class)
public interface CameraAccessor {
    @Invoker("setRotation")
    void callSetRotation(float yaw, float pitch);
}
