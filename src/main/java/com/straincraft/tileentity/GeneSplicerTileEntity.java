package com.straincraft.tileentity;

import com.straincraft.init.ModItems;
import com.straincraft.item.BaseSeedItem;
import com.straincraft.util.CropStats;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

/**
 * TileEntity for the Gene Splicer block.
 * Contains two input slots for parent seeds and one output slot for child seed.
 */
public class GeneSplicerTileEntity extends TileEntity {
    
    private static final int SLOT_PARENT_A = 0;
    private static final int SLOT_PARENT_B = 1;
    private static final int SLOT_OUTPUT = 2;
    private static final int NUM_SLOTS = 3;
    
    private ItemStack[] inventory = new ItemStack[NUM_SLOTS];
    
    public GeneSplicerTileEntity() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            inventory[i] = ItemStack.EMPTY;
        }
    }
    
    public ItemStack getStackInSlot(int slot) {
        if (slot >= 0 && slot < NUM_SLOTS) {
            return inventory[slot];
        }
        return ItemStack.EMPTY;
    }
    
    public void setInventorySlotContents(int slot, ItemStack stack) {
        if (slot >= 0 && slot < NUM_SLOTS) {
            inventory[slot] = stack;
            markDirty();
        }
    }
    
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        // Only accept seed items in parent slots
        if (slot == SLOT_PARENT_A || slot == SLOT_PARENT_B) {
            return stack.getItem() instanceof BaseSeedItem;
        }
        // Output slot accepts any item (the result)
        return slot == SLOT_OUTPUT;
    }
    
    /**
     * Attempts to splice the two parent seeds and create a child seed.
     * Returns true if successful.
     */
    public boolean trySplice() {
        ItemStack parentA = inventory[SLOT_PARENT_A];
        ItemStack parentB = inventory[SLOT_PARENT_B];
        
        if (parentA.isEmpty() || parentB.isEmpty()) {
            return false;
        }
        
        if (!(parentA.getItem() instanceof BaseSeedItem) || !(parentB.getItem() instanceof BaseSeedItem)) {
            return false;
        }
        
        // Check if output slot has space
        ItemStack output = inventory[SLOT_OUTPUT];
        if (!output.isEmpty() && (!output.isItemEqual(parentA) || output.getCount() >= output.getMaxStackSize())) {
            return false;
        }
        
        // Get stats from parents
        BaseSeedItem seedA = (BaseSeedItem) parentA.getItem();
        BaseSeedItem seedB = (BaseSeedItem) parentB.getItem();
        
        CropStats statsA = seedA.getCropStats(parentA);
        CropStats statsB = seedB.getCropStats(parentB);
        
        // Create child stats through genetic combination
        CropStats childStats = CropStats.createChild(statsA, statsB);
        
        // Create child seed (use parent A's item type as base)
        ItemStack childStack = parentA.copy();
        childStack.setCount(1);
        seedA.setCropStats(childStack, childStats);
        
        // Consume one seed from each parent
        parentA.shrink(1);
        parentB.shrink(1);
        
        // Add child to output
        if (output.isEmpty()) {
            inventory[SLOT_OUTPUT] = childStack;
        } else {
            output.grow(1);
        }
        
        markDirty();
        return true;
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        ItemStackHelper.saveAllItems(compound, inventory);
        return compound;
    }
    
    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        ItemStackHelper.loadAllItems(compound, inventory);
    }
    
    @Override
    public boolean hasCapability(net.minecraftforge.common.capabilities.Capability<?> capability, net.minecraft.util.EnumFacing facing) {
        if (capability == net.minecraftforge.items.CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return true;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(net.minecraftforge.common.capabilities.Capability<T> capability, net.minecraft.util.EnumFacing facing) {
        if (capability == net.minecraftforge.items.CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T) new net.minecraftforge.items.wrapper.InvWrapper(this);
        }
        return super.getCapability(capability, facing);
    }
}
