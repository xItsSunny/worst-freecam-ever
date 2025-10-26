package com.xitssunny;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class FreeLookMod implements ModInitializer {

	public static boolean freelookActive = false;
	public static float freelookYaw = 0;
	public static float freelookPitch = 0;
	private static KeyBinding freelookKey;

	@Override
	public void onInitialize() {
		freelookKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"Bananensaft",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_V,
				"Ich geh crashout"
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player == null) return;

			boolean keyDown = freelookKey.isPressed();

			if (keyDown && !freelookActive) {
				enableFreelook(client);
			} else if (!keyDown && freelookActive) {
				disableFreelook(client);
			}

			if (freelookActive) {
				updateCamera(client);
			}
		});
	}

	private void enableFreelook(MinecraftClient client) {
		freelookActive = true;
		freelookYaw = client.player.getYaw();
		freelookPitch = client.player.getPitch();
		client.mouse.unlockCursor();
	}

	private void disableFreelook(MinecraftClient client) {
		freelookActive = false;
		client.mouse.lockCursor();
	}

	private void updateCamera(MinecraftClient client) {
		double deltaX = client.mouse.getX() - client.getWindow().getWidth() / 2.0;
		double deltaY = client.mouse.getY() - client.getWindow().getHeight() / 2.0;

		float sensitivity = (float) (client.options.getMouseSensitivity().getValue() * 0.6 + 0.2);
		sensitivity = sensitivity * sensitivity * sensitivity * 8.0F;

		freelookYaw += (float) (deltaX * sensitivity * 0.15F);
		freelookPitch += (float) (deltaY * sensitivity * 0.15F);

		freelookPitch = Math.max(-90, Math.min(90, freelookPitch));
	}
}
