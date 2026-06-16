package com.straincraft.item;

import com.straincraft.StrainCraft;
import com.straincraft.util.CropStats;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;

public class BaseSeedItem extends Item {
    
    protected final String strainName;
    protected final int basePotency;
    protected final int baseYield;
    protected final int baseGrowth;
    protected final int baseAroma;
    protected final int baseRarity;
    
    public BaseSeedItem(String strainName, int potency, int yield, int growth, int aroma, int rarity) {
        super();
        this.strainName = strainName;
        this.basePotency = potency;
        this.baseYield = yield;
        this.baseGrowth = growth;
        this.baseAroma = aroma;
        this.baseRarity = rarity;
        
        setCreativeTab(CreativeTabs.MATERIALS);
        setMaxStackSize(64);
        setHasSubtypes(true);
    }
    
    @Override
    public String getTranslationKey(ItemStack stack) {
        return "item." + strainName.toLowerCase().replace(" ", "_") + "_seed";
    }
    
    /**
     * Returns the strain name for display purposes.
     */
    public String getStrainNameForDisplay() {
        return strainName;
    }
    
    /**
     * Gets or creates CropStats for the seed.
     * If no stats exist, creates default stats based on base values.
     */
    public CropStats getCropStats(ItemStack stack) {
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        NBTTagCompound nbt = stack.getTagCompound();
        if (!nbt.hasKey("Potency")) {
            CropStats stats = new CropStats(basePotency, baseYield, baseGrowth, baseAroma, baseRarity);
            stats.writeToNBT(nbt);
        }
        return new CropStats(nbt);
    }
    
    /**
     * Sets the CropStats for the seed.
     */
    public void setCropStats(ItemStack stack, CropStats stats) {
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        stats.writeToNBT(stack.getTagCompound());
    }
    
    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        CropStats stats = getCropStats(stack);
        tooltip.add("§5" + strainName + " Seed");
        tooltip.add("");
        tooltip.add("§7Potency: §f" + stats.getPotency());
        tooltip.add("§7Yield: §f" + stats.getYield());
        tooltip.add("§7Growth: §f" + stats.getGrowth());
        tooltip.add("§7Aroma: §f" + stats.getAroma());
        tooltip.add("§7Rarity: §f" + stats.getRarity());
        if (stats.isRareMutation()) {
            tooltip.add("§d§l★ RARE MUTATION ★");
        }
    }
    
    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        ItemStack stack = playerIn.getHeldItem(handIn);
        if (playerIn.isSneaking()) {
            CropStats stats = getCropStats(stack);
            playerIn.sendMessage(new net.minecraft.util.text.TextComponentString(
                "§5" + strainName + " Seed Stats:"
            ));
            playerIn.sendMessage(new net.minecraft.util.text.TextComponentString(
                "Potency: " + stats.getPotency() + 
                " | Yield: " + stats.getYield() + 
                " | Growth: " + stats.getGrowth()
            ));
            playerIn.sendMessage(new net.minecraft.util.text.TextComponentString(
                "Aroma: " + stats.getAroma() + 
                " | Rarity: " + stats.getRarity() +
                (stats.isRareMutation() ? " | §d§lRARE MUTATION!" : "")
            ));
            return new ActionResult<>(net.minecraft.util.EnumActionResult.SUCCESS, stack);
        }
        return new ActionResult<>(net.minecraft.util.EnumActionResult.PASS, stack);
    }
}
