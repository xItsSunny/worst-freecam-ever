package com.xitssunny.mixin;

import com.xitssunny.FreeLookMod;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {

	@Inject(method = "update", at = @At("TAIL"))
	private void onUpdate(BlockView area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress, CallbackInfo ci) {
		if (FreeLookMod.freelookActive) {
			((CameraAccessor) this).callSetRotation(FreeLookMod.freelookYaw, FreeLookMod.freelookPitch);
		}
	}
}