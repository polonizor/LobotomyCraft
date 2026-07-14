package com.grimm.lobotomycraft.registry;

import com.grimm.lobotomycraft.LobotomyCraft;
import com.grimm.lobotomycraft.menu.ExtractionMenu;
import net.minecraft.inventory.container.ContainerType;
import net.minecraftforge.common.extensions.IForgeContainerType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModMenus {

    public static final DeferredRegister<ContainerType<?>> MENUS =
            DeferredRegister.create(
                    ForgeRegistries.CONTAINERS,
                    LobotomyCraft.MOD_ID
            );

    public static final RegistryObject<ContainerType<ExtractionMenu>> EXTRACTION_MENU =
            MENUS.register(
                    "extraction_menu",
                    () -> IForgeContainerType.create(ExtractionMenu::new)
            );

    private ModMenus() {
    }
}