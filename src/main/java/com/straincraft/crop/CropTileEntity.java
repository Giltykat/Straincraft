package com.straincraft.crop;

import com.straincraft.util.CropStats;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

/**
 * TileEntity that stores crop genetic stats for each planted crop block.
 */
public class CropTileEntity extends TileEntity {
    
    private CropStats stats;
    
    public CropTileEntity() {
        this.stats = new CropStats();
    }
    
    public CropStats getStats() {
        if (stats == null) {
            stats = new CropStats();
        }
        return stats;
    }
    
    public void setStats(CropStats stats) {
        this.stats = stats;
        markDirty();
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        if (stats != null) {
            compound.setTag("CropStats", stats.writeToNBT(new NBTTagCompound()));
        }
        return compound;
    }
    
    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        if (compound.hasKey("CropStats")) {
            this.stats = new CropStats(compound.getCompoundTag("CropStats"));
        } else {
            this.stats = new CropStats();
        }
    }
}
