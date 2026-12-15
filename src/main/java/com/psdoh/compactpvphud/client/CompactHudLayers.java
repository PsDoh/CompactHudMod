
package com.psdoh.compactpvphud.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

import com.psdoh.compactpvphud.CompactPvPHUD;

public final class CompactHudLayers {
    private static final Identifier HUD_LAYER =
            Identifier.fromNamespaceAndPath(CompactPvPHUD.MOD_ID, "compact_hud");

    private static final Identifier HOTBAR = Identifier.withDefaultNamespace("hud/hotbar");
    private static final Identifier HOTBAR_SELECTION = Identifier.withDefaultNamespace("hud/hotbar_selection");

    private static final Identifier HEART_FULL = Identifier.withDefaultNamespace("hud/heart/full");
    private static final Identifier HEART_EMPTY = Identifier.withDefaultNamespace("hud/heart/container");

    private static final Identifier FOOD_FULL = Identifier.withDefaultNamespace("hud/food_full");
    private static final Identifier FOOD_EMPTY = Identifier.withDefaultNamespace("hud/food_empty");

    private static final Identifier ARMOR_FULL = Identifier.withDefaultNamespace("hud/armor_full");
    private static final Identifier ARMOR_EMPTY = Identifier.withDefaultNamespace("hud/armor_empty");

    private static final int SLOT_SIZE = 20;
    private static final int SLOT_GAP = 2;
    private static final int BAR_WIDTH = SLOT_SIZE * 3 + SLOT_GAP * 2;

    private CompactHudLayers() {}

    public static void registerLayers(RegisterGuiLayersEvent event) {
        event.replaceLayer(VanillaGuiLayers.HOTBAR, (graphics, delta) -> {});
        event.replaceLayer(VanillaGuiLayers.PLAYER_HEALTH, (graphics, delta) -> {});
        event.replaceLayer(VanillaGuiLayers.FOOD_LEVEL, (graphics, delta) -> {});
        event.replaceLayer(VanillaGuiLayers.ARMOR_LEVEL, (graphics, delta) -> {});

        event.registerAbove(
                VanillaGuiLayers.FOOD_LEVEL,
                HUD_LAYER,
                CompactHudLayers::render
        );
    }

    private static void render(
            GuiGraphicsExtractor graphics,
            net.minecraft.client.DeltaTracker deltaTracker
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;

        if (player == null) return;

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        int center = width / 2;

        int left = center - BAR_WIDTH / 2;
        int top = height - 27;

        // Compact three-slot hotbar
        graphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                HOTBAR,
                center - 35,
                top - 1,
                70,
                22
        );

        int selected = player.getInventory().getSelectedSlot();

        for (int visualSlot = 0; visualSlot < 3; visualSlot++) {
            int inventorySlot = Math.floorMod(selected + visualSlot - 1, 9);
            int x = left + visualSlot * (SLOT_SIZE + SLOT_GAP);

            if (visualSlot == 1) {
                graphics.blitSprite(
                        RenderPipelines.GUI_TEXTURED,
                        HOTBAR_SELECTION,
                        x - 2,
                        top - 2,
                        24,
                        23
                );
            }

            ItemStack stack = player.getInventory().getItem(inventorySlot);

            if (!stack.isEmpty()) {
                graphics.item(stack, x + 2, top + 2);
                graphics.itemDecorations(minecraft.font, stack, x + 2, top + 2);
            }
        }

        int statY = top - 31;

        // Armor
        int armor = player.getArmorValue();
        int armorX = center - 13;

        for (int i = 0; i < 3; i++) {
            int threshold = (i + 1) * 20 / 3;
            Identifier sprite = armor >= threshold ? ARMOR_FULL : ARMOR_EMPTY;

            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    armorX + i * 9,
                    statY,
                    9,
                    9
            );
        }

        // Health
        double maxHealth = Math.max(1.0, player.getMaxHealth());
        double health = Math.max(0.0, player.getHealth());
        int heartX = center - 34;

        for (int i = 0; i < 3; i++) {
            double threshold = maxHealth * (i + 1) / 3.0;
            Identifier sprite = health >= threshold ? HEART_FULL : HEART_EMPTY;

            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    heartX + i * 10,
                    statY,
                    9,
                    9
            );
        }

        // Hunger
        int food = player.getFoodData().getFoodLevel();
        int foodX = center + 7;

        for (int i = 0; i < 3; i++) {
            int threshold = (i + 1) * 20 / 3;
            Identifier sprite = food >= threshold ? FOOD_FULL : FOOD_EMPTY;

            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    foodX + i * 10,
                    statY,
                    9,
                    9
            );
        }
    }
}
