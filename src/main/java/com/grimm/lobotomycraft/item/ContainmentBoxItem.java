package com.grimm.lobotomycraft.item;

import com.grimm.lobotomycraft.menu.ExtractionMenu;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.NetworkHooks;

import javax.annotation.Nullable;

public class ContainmentBoxItem extends Item {

    public ContainmentBoxItem(Properties properties) {
        super(properties);
    }

    @Override
    public ActionResult<ItemStack> use(
            World world,
            PlayerEntity player,
            Hand hand
    ) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide && player instanceof ServerPlayerEntity) {
            ServerPlayerEntity serverPlayer = (ServerPlayerEntity) player;

            NetworkHooks.openGui(
                    serverPlayer,
                    new INamedContainerProvider() {

                        @Override
                        public ITextComponent getDisplayName() {
                            return new StringTextComponent("Extraction Terminal");
                        }

                        @Nullable
                        @Override
                        public ExtractionMenu createMenu(
                                int windowId,
                                PlayerInventory inventory,
                                PlayerEntity playerEntity
                        ) {
                            return new ExtractionMenu(windowId, inventory);
                        }
                    },
                    (PacketBuffer buffer) -> {
                        // Todavía no necesitamos enviar datos extra.
                    }
            );
        }

        return ActionResult.sidedSuccess(stack, world.isClientSide);
    }
}