package com.straincraft.container;

import com.straincraft.tileentity.GeneSplicerTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class GeneSplicerContainer extends Container {
    
    private final GeneSplicerTileEntity tileEntity;
    
    private static final int SLOT_PARENT_A = 0;
    private static final int SLOT_PARENT_B = 1;
    private static final int SLOT_OUTPUT = 2;
    
    public GeneSplicerContainer(InventoryPlayer playerInventory, GeneSplicerTileEntity tileEntity) {
        this.tileEntity = tileEntity;
        
        // Parent Slot A (input)
        addSlotToContainer(new Slot(tileEntity, SLOT_PARENT_A, 56, 30));
        
        // Parent Slot B (input)
        addSlotToContainer(new Slot(tileEntity, SLOT_PARENT_B, 104, 30));
        
        // Output Slot
        addSlotToContainer(new Slot(tileEntity, SLOT_OUTPUT, 80, 60) {
            @Override
            public boolean isItemValid(ItemStack stack) {
                return false; // Output slot only
            }
            
            @Override
            public void onTake(EntityPlayer thePlayer, ItemStack stack) {
                // Try to splice when output is taken
                tileEntity.trySplice();
            }
        });
        
        // Player inventory
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                addSlotToContainer(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        
        // Player hotbar
        for (int i = 0; i < 9; i++) {
            addSlotToContainer(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }
    
    @Override
    public boolean canInteractWith(EntityPlayer playerIn) {
        return true;
    }
    
    @Override
    public ItemStack transferStackInSlot(EntityPlayer playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = inventorySlots.get(index);
        
        if (slot != null && slot.getHasStack()) {
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();
            
            if (index < 3) {
                if (!mergeItemStack(itemstack1, 3, inventorySlots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                // Try to put seeds in parent slots
                if (itemstack1.getItem() instanceof com.straincraft.item.BaseSeedItem) {
                    if (!mergeItemStack(itemstack1, 0, 2, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (!mergeItemStack(itemstack1, 3, inventorySlots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            }
            
            if (itemstack1.isEmpty()) {
                slot.onSlotChange(itemstack1, itemstack);
            } else {
                return ItemStack.EMPTY;
            }
            
            if (itemstack1.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }
            
            slot.onTake(playerIn, itemstack1);
        }
        
        return itemstack;
    }
}
