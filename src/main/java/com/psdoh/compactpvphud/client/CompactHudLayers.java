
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
            Identifier.fromNamespaceAndPath(
                    CompactPvPHUD.MOD_ID, "compact_hud"
            );

    private static final Identifier HOTBAR_TEXTURE =
            Identifier.fromNamespaceAndPath(
                    CompactPvPHUD.MOD_ID,
                    "textures/gui/hotbar_3slot.png"
            );

    private static final Identifier HOTBAR_SELECTION =
            Identifier.withDefaultNamespace("hud/hotbar_selection");

    private static final Identifier HEART_FULL =
            Identifier.withDefaultNamespace("hud/heart/full");
    private static final Identifier HEART_EMPTY =
            Identifier.withDefaultNamespace("hud/heart/container");

    private static final Identifier FOOD_FULL =
            Identifier.withDefaultNamespace("hud/food_full");
    private static final Identifier FOOD_EMPTY =
            Identifier.withDefaultNamespace("hud/food_empty");

    private static final Identifier XP_BACKGROUND =
            Identifier.withDefaultNamespace("hud/experience_bar_background");
    private static final Identifier XP_PROGRESS =
            Identifier.withDefaultNamespace("hud/experience_bar_progress");

    private static final int SLOT_SIZE = 20;
    private static final int SLOT_GAP = 2;
    private static final int SLOT_ROW_WIDTH = 64;

    private static final int BAR_WIDTH = 70;
    private static final int BAR_HEIGHT = 22;

    private static final int XP_HEIGHT = 3;
    private static final int STAT_SIZE = 9;

    private CompactHudLayers() {}

    public static void registerLayers(RegisterGuiLayersEvent event) {

        event.replaceLayer(VanillaGuiLayers.HOTBAR, (g, d) -> {});
        event.replaceLayer(VanillaGuiLayers.PLAYER_HEALTH, (g, d) -> {});
        event.replaceLayer(VanillaGuiLayers.FOOD_LEVEL, (g, d) -> {});
        event.replaceLayer(VanillaGuiLayers.ARMOR_LEVEL, (g, d) -> {});

        // Hide vanilla XP bar and its background.
        event.replaceLayer(
                VanillaGuiLayers.CONTEXTUAL_INFO_BAR_BACKGROUND,
                (g, d) -> {}
        );

        event.replaceLayer(
                VanillaGuiLayers.CONTEXTUAL_INFO_BAR,
                (g, d) -> {}
        );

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

        int center = graphics.guiWidth() / 2;
        int top = graphics.guiHeight() - 27;
        int barLeft = center - BAR_WIDTH / 2;

        // Custom hotbar.
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                HOTBAR_TEXTURE,
                barLeft,
                top - 1,
                0.0F,
                0.0F,
                BAR_WIDTH,
                BAR_HEIGHT,
                BAR_WIDTH,
                BAR_HEIGHT
        );

        // Three functional inventory slots.
        int selected = player.getInventory().getSelectedSlot();
        int slotLeft = center - SLOT_ROW_WIDTH / 2;

        for (int i = 0; i < 3; i++) {

            int inventorySlot =
                    Math.floorMod(selected + i - 1, 9);

            int x = slotLeft + i * (SLOT_SIZE + SLOT_GAP);

            if (i == 1) {
                graphics.blitSprite(
                        RenderPipelines.GUI_TEXTURED,
                        HOTBAR_SELECTION,
                        x - 2,
                        top - 2,
                        24,
                        23
                );
            }

            ItemStack stack =
                    player.getInventory().getItem(inventorySlot);

            if (!stack.isEmpty()) {
                graphics.item(stack, x + 2, top + 2);
                graphics.itemDecorations(
                        minecraft.font, stack, x + 2, top + 2
                );
            }
        }

        // Health and hunger.
        // Lowered slightly with wider horizontal spacing.
        int statsY = top - 16;

        int healthX = center - 36;
        int foodX = center + 7;

        double maxHealth =
                Math.max(1.0, player.getMaxHealth());

        double health =
                Math.max(0.0, player.getHealth());

        for (int i = 0; i < 3; i++) {

            double threshold =
                    maxHealth * (i + 1) / 3.0;

            Identifier sprite =
                    health >= threshold
                            ? HEART_FULL
                            : HEART_EMPTY;

            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    healthX + i * 10,
                    statsY,
                    STAT_SIZE,
                    STAT_SIZE
            );
        }

        int food = player.getFoodData().getFoodLevel();

        for (int i = 0; i < 3; i++) {

            int threshold =
                    (i + 1) * 20 / 3;

            Identifier sprite =
                    food >= threshold
                            ? FOOD_FULL
                            : FOOD_EMPTY;

            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    foodX + i * 10,
                    statsY,
                    STAT_SIZE,
                    STAT_SIZE
            );
        }

        // Compact XP bar.
        int xpY = top - 7;

        graphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                XP_BACKGROUND,
                barLeft,
                xpY,
                BAR_WIDTH,
                XP_HEIGHT
        );

        int progressWidth = Math.max(
                0,
                Math.min(
                        BAR_WIDTH,
                        Math.round(
                                player.experienceProgress * BAR_WIDTH
                        )
                )
        );

        if (progressWidth > 0) {
            graphics.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    XP_PROGRESS,
                    182,
                    5,
                    0,
                    0,
                    barLeft,
                    xpY,
                    progressWidth,
                    XP_HEIGHT
            );
        }
    }
}
