
package com.psdoh.compactpvphud;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import com.psdoh.compactpvphud.client.CompactHudLayers;

@Mod(CompactPvPHUD.MOD_ID)
public final class CompactPvPHUD {

    public static final String MOD_ID = "compactpvphud";

    public CompactPvPHUD(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(CompactHudLayers::registerLayers);
    }
}
