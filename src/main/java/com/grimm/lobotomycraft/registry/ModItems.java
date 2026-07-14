package com.grimm.lobotomycraft.registry;

import com.grimm.lobotomycraft.LobotomyCraft;
import com.grimm.lobotomycraft.item.ContainmentBoxItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, LobotomyCraft.MOD_ID);

    public static final RegistryObject<Item> CONTAINMENT_BOX =
            ITEMS.register("containment_box",
                    () -> new ContainmentBoxItem(
                            new Item.Properties().tab(ItemGroup.TAB_MISC)
                    ));
}