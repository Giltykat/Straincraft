package com.straincraft.villager;

import com.straincraft.init.ModItems;
import com.straincraft.item.BaseSeedItem;
import com.straincraft.util.CropStats;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.registry.VillagerProfession;

public class DealerVillager extends net.minecraft.entity.passive.EntityVillager {
    
    public static final VillagerProfession DEALER_PROFESSION = new VillagerProfession(
        "dealer",
        "straincraft:textures/entity/dealer.png",
        "straincraft:textures/entity/dealer_zombie.png"
    );
    
    public DealerVillager() {
        super();
        setProfession(DEALER_PROFESSION);
    }
    
    public DealerVillager(net.minecraft.world.World world) {
        super(world);
        setProfession(DEALER_PROFESSION);
    }
    
    @Override
    protected void initEntityAI() {
        super.initEntityAI();
    }
    
    @Override
    public void populateBuyingList() {
        MerchantRecipeList buyingList = this.getBuyingList();
        
        // Add buy offers for harvested crops (seeds with stats)
        if (ModItems.PURPLE_HAZE_SEED != null) {
            buyingList.add(new MerchantRecipe(
                new ItemStack(ModItems.PURPLE_HAZE_SEED, 1),
                new ItemStack(Items.EMERALD, 1, 0)
            ));
        }
        
        if (ModItems.LEMON_KUSH_SEED != null) {
            buyingList.add(new MerchantRecipe(
                new ItemStack(ModItems.LEMON_KUSH_SEED, 1),
                new ItemStack(Items.EMERALD, 1, 0)
            ));
        }
    }
    
    @Override
    public void addMerchantRecipe(MerchantRecipeList recipeList) {
        // Sell seeds to players
        if (ModItems.PURPLE_HAZE_SEED != null) {
            recipeList.add(new MerchantRecipe(
                new ItemStack(Items.EMERALD, 2, 0),
                new ItemStack(ModItems.PURPLE_HAZE_SEED, 1)
            ));
        }
        
        if (ModItems.LEMON_KUSH_SEED != null) {
            recipeList.add(new MerchantRecipe(
                new ItemStack(Items.EMERALD, 2, 0),
                new ItemStack(ModItems.LEMON_KUSH_SEED, 1)
            ));
        }
    }
    
    /**
     * Calculates the price based on crop stats.
     * Higher average stats = higher price.
     * Rare mutation = 2x multiplier.
     */
    public int calculatePrice(ItemStack cropStack) {
        if (cropStack.isEmpty() || !(cropStack.getItem() instanceof BaseSeedItem)) {
            return 1;
        }
        
        BaseSeedItem seed = (BaseSeedItem) cropStack.getItem();
        CropStats stats = seed.getCropStats(cropStack);
        
        float basePrice = stats.getAverageStats() / 20.0f; // Max ~5 emeralds for perfect stats
        
        if (stats.isRareMutation()) {
            basePrice *= 2.0f;
        }
        
        return Math.max(1, (int) basePrice);
    }
}
