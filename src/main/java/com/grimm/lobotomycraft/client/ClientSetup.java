package com.grimm.lobotomycraft.client;

import com.grimm.lobotomycraft.LobotomyCraft;
import com.grimm.lobotomycraft.registry.ModMenus;
import com.grimm.lobotomycraft.screen.ExtractionScreen;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(
        modid = LobotomyCraft.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public final class ClientSetup {

    private ClientSetup() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() ->
                ScreenManager.register(
                        ModMenus.EXTRACTION_MENU.get(),
                        ExtractionScreen::new
                )
        );
    }
}