package neon;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;

public class Mod implements ClientModInitializer {
    static String skin = null;

    public void onInitializeClient() {
        KeyMapping key = KeyBindingHelper.registerKeyBinding(new KeyMapping("Neon Skins",
                InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_CONTROL,
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("neon", "main"))));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (key.consumeClick()) mc.setScreen(new Menu());
            if (mc.player == null) return;
            var inv = mc.player.getInventory();
            for (int i = 0; i < inv.getContainerSize(); i++) apply(inv.getItem(i));
        });
    }

    static void apply(ItemStack s) {
        if (!s.is(Items.NETHERITE_SWORD)) return;
        Identifier id = skin == null
                ? Identifier.withDefaultNamespace("netherite_sword")
                : Identifier.fromNamespaceAndPath("neon", skin);
        s.set(DataComponents.ITEM_MODEL, id);
    }
}
