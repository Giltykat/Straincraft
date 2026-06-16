package com.straincraft.util;

import net.minecraft.nbt.NBTTagCompound;

/**
 * Represents the genetic stats of a crop strain.
 * All stats range from 1-100.
 */
public class CropStats {
    
    public static final int MIN_STAT = 1;
    public static final int MAX_STAT = 100;
    
    private int potency;
    private int yield;
    private int growth;
    private int aroma;
    private int rarity;
    private boolean rareMutation;
    
    public CropStats() {
        this.potency = MIN_STAT;
        this.yield = MIN_STAT;
        this.growth = MIN_STAT;
        this.aroma = MIN_STAT;
        this.rarity = MIN_STAT;
        this.rareMutation = false;
    }
    
    public CropStats(int potency, int yield, int growth, int aroma, int rarity) {
        this.potency = clamp(potency);
        this.yield = clamp(yield);
        this.growth = clamp(growth);
        this.aroma = clamp(aroma);
        this.rarity = clamp(rarity);
        this.rareMutation = false;
    }
    
    public CropStats(NBTTagCompound nbt) {
        this.potency = nbt.getInteger("Potency");
        this.yield = nbt.getInteger("Yield");
        this.growth = nbt.getInteger("Growth");
        this.aroma = nbt.getInteger("Aroma");
        this.rarity = nbt.getInteger("Rarity");
        this.rareMutation = nbt.getBoolean("RareMutation");
    }
    
    private static int clamp(int value) {
        return Math.max(MIN_STAT, Math.min(MAX_STAT, value));
    }
    
    public int getPotency() {
        return potency;
    }
    
    public void setPotency(int potency) {
        this.potency = clamp(potency);
    }
    
    public int getYield() {
        return yield;
    }
    
    public void setYield(int yield) {
        this.yield = clamp(yield);
    }
    
    public int getGrowth() {
        return growth;
    }
    
    public void setGrowth(int growth) {
        this.growth = clamp(growth);
    }
    
    public int getAroma() {
        return aroma;
    }
    
    public void setAroma(int aroma) {
        this.aroma = clamp(aroma);
    }
    
    public int getRarity() {
        return rarity;
    }
    
    public void setRarity(int rarity) {
        this.rarity = clamp(rarity);
    }
    
    public boolean isRareMutation() {
        return rareMutation;
    }
    
    public void setRareMutation(boolean rareMutation) {
        this.rareMutation = rareMutation;
    }
    
    /**
     * Calculates the average of all stats.
     */
    public float getAverageStats() {
        return (potency + yield + growth + aroma + rarity) / 5.0f;
    }
    
    /**
     * Creates a child CropStats by combining two parent stats.
     * Each stat is randomly selected between the two parents with small variance.
     * Has a 5% chance for +10 mutation and 1% chance for rare mutation flag.
     */
    public static CropStats createChild(CropStats parentA, CropStats parentB) {
        CropStats child = new CropStats();
        
        // Randomly inherit each stat from either parent with variance
        child.potency = inheritStat(parentA.potency, parentB.potency);
        child.yield = inheritStat(parentA.yield, parentB.yield);
        child.growth = inheritStat(parentA.growth, parentB.growth);
        child.aroma = inheritStat(parentA.aroma, parentB.aroma);
        child.rarity = inheritStat(parentA.rarity, parentB.rarity);
        
        // Mutation system
        applyMutations(child);
        
        return child;
    }
    
    private static int inheritStat(int statA, int statB) {
        int min = Math.min(statA, statB);
        int max = Math.max(statA, statB);
        
        // Random value between parents
        int inherited = min + (int)(Math.random() * (max - min + 1));
        
        // Small variance (-2 to +2)
        int variance = (int)(Math.random() * 5) - 2;
        
        return clamp(inherited + variance);
    }
    
    private static void applyMutations(CropStats stats) {
        // 5% chance for +10 random stat
        if (Math.random() < 0.05) {
            int statType = (int)(Math.random() * 5);
            switch (statType) {
                case 0:
                    stats.potency = clamp(stats.potency + 10);
                    break;
                case 1:
                    stats.yield = clamp(stats.yield + 10);
                    break;
                case 2:
                    stats.growth = clamp(stats.growth + 10);
                    break;
                case 3:
                    stats.aroma = clamp(stats.aroma + 10);
                    break;
                case 4:
                    stats.rarity = clamp(stats.rarity + 10);
                    break;
            }
        }
        
        // 1% chance for rare mutation flag
        if (Math.random() < 0.01) {
            stats.rareMutation = true;
        }
    }
    
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setInteger("Potency", potency);
        nbt.setInteger("Yield", yield);
        nbt.setInteger("Growth", growth);
        nbt.setInteger("Aroma", aroma);
        nbt.setInteger("Rarity", rarity);
        nbt.setBoolean("RareMutation", rareMutation);
        return nbt;
    }
    
    @Override
    public String toString() {
        return String.format(
            "CropStats{Potency=%d, Yield=%d, Growth=%d, Aroma=%d, Rarity=%d, RareMutation=%s}",
            potency, yield, growth, aroma, rarity, rareMutation
        );
    }
}
