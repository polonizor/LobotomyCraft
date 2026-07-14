package com.grimm.lobotomycraft;

import com.grimm.lobotomycraft.registry.ModItems;
import com.grimm.lobotomycraft.registry.ModMenus;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(LobotomyCraft.MOD_ID)
public class LobotomyCraft {

    public static final String MOD_ID = "lobotomycraft";

    public LobotomyCraft() {
        IEventBus eventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(eventBus);
        ModMenus.MENUS.register(eventBus);
    }
}