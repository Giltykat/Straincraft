package com.straincraft.item;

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

/**
 * The Weed-alyzer tool that displays crop stats when right-clicked on a seed or harvested crop.
 */
public class WeedAlizer extends Item {
    
    public WeedAlizer() {
        super();
        setRegistryName("weed_alizer");
        setTranslationKey("weed_alizer");
        setCreativeTab(CreativeTabs.TOOLS);
        setMaxStackSize(1);
        setMaxDamage(100);
    }
    
    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
        ItemStack alizerStack = playerIn.getHeldItem(handIn);
        
        // Check if player is looking at a block
        net.minecraft.util.math.RayTraceResult ray = playerIn.rayTrace(5.0f, 0.0f);
        if (ray != null && ray.typeOfHit == net.minecraft.util.math.RayTraceResult.Type.BLOCK) {
            net.minecraft.block.state.IBlockState state = worldIn.getBlockState(ray.getBlockPos());
            
            // Check for crop blocks with stats
            if (state.getBlock() instanceof com.straincraft.crop.BaseCropBlock) {
                com.straincraft.crop.BaseCropBlock crop = (com.straincraft.crop.BaseCropBlock) state.getBlock();
                CropStats stats = crop.getCropStats(worldIn, ray.getBlockPos());
                if (stats != null) {
                    displayStats(playerIn, stats, crop.getStrainName());
                    alizerStack.damageItem(1, playerIn);
                    return new ActionResult<>(net.minecraft.util.EnumActionResult.SUCCESS, alizerStack);
                }
            }
        }
        
        // Check held item in offhand or main hand
        ItemStack otherHand = handIn == EnumHand.MAIN_HAND ? 
            playerIn.getHeldItemOffhand() : playerIn.getHeldItem(EnumHand.MAIN_HAND);
        
        if (!otherHand.isEmpty() && otherHand.getItem() instanceof BaseSeedItem) {
            BaseSeedItem seed = (BaseSeedItem) otherHand.getItem();
            CropStats stats = seed.getCropStats(otherHand);
            displayStats(playerIn, stats, seed.getStrainNameForDisplay());
            alizerStack.damageItem(1, playerIn);
            return new ActionResult<>(net.minecraft.util.EnumActionResult.SUCCESS, alizerStack);
        }
        
        return new ActionResult<>(net.minecraft.util.EnumActionResult.PASS, alizerStack);
    }
    
    private void displayStats(EntityPlayer player, CropStats stats, String strainName) {
        player.sendMessage(new net.minecraft.util.text.TextComponentString(""));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§b=== Weed-alyzer Results ==="));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§7Strain: §f" + strainName));
        player.sendMessage(new net.minecraft.util.text.TextComponentString(""));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§dPotency: §f" + stats.getPotency()));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§eYield: §f" + stats.getYield()));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§aGrowth: §f" + stats.getGrowth()));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§9Aroma: §f" + stats.getAroma()));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§5Rarity: §f" + stats.getRarity()));
        player.sendMessage(new net.minecraft.util.text.TextComponentString(""));
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§7Average: §f" + String.format("%.1f", stats.getAverageStats())));
        if (stats.isRareMutation()) {
            player.sendMessage(new net.minecraft.util.text.TextComponentString("§d§l★ RARE MUTATION DETECTED! ★"));
        }
        player.sendMessage(new net.minecraft.util.text.TextComponentString("§b============================="));
        player.sendMessage(new net.minecraft.util.text.TextComponentString(""));
    }
    
    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        tooltip.add("§bWeed-alyzer");
        tooltip.add("§7Right-click on seeds or crops");
        tooltip.add("§7to view their genetic stats.");
        tooltip.add("");
        tooltip.add("§7Durability: " + (stack.getMaxDamage() - stack.getItemDamage()) + "/" + stack.getMaxDamage());
    }
}
