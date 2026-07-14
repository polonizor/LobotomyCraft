package com.grimm.lobotomycraft.menu;

import com.grimm.lobotomycraft.registry.ModMenus;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.Container;
import net.minecraft.network.PacketBuffer;

public class ExtractionMenu extends Container {

    public ExtractionMenu(
            int windowId,
            PlayerInventory playerInventory,
            PacketBuffer data
    ) {
        this(windowId, playerInventory);
    }

    public ExtractionMenu(
            int windowId,
            PlayerInventory playerInventory
    ) {
        super(ModMenus.EXTRACTION_MENU.get(), windowId);
    }

    @Override
    public boolean stillValid(PlayerEntity player) {
        return true;
    }
}