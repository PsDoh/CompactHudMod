package com.psdoh.compactpvphud;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(CompactPvPHUD.MOD_ID)
public final class CompactPvPHUD {
    public static final String MOD_ID = "compactpvphud";

    public CompactPvPHUD(IEventBus modEventBus, ModContainer modContainer) {
        // Client HUD layers are registered by CompactHudLayers.
    }
}
