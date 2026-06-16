package com.straincraft.crop;

import com.straincraft.StrainCraft;
import com.straincraft.init.ModItems;
import com.straincraft.item.BaseSeedItem;
import com.straincraft.util.CropStats;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;

import java.util.Random;

/**
 * Base class for all crop blocks in StrainCraft.
 * Each crop stores genetic stats in a TileEntity.
 */
public abstract class BaseCropBlock extends BlockCrops {
    
    protected final String strainName;
    protected final int basePotency;
    protected final int baseYield;
    protected final int baseGrowth;
    protected final int baseAroma;
    protected final int baseRarity;
    
    public BaseCropBlock(String strainName, int potency, int yield, int growth, int aroma, int rarity) {
        super();
        this.strainName = strainName;
        this.basePotency = potency;
        this.baseYield = yield;
        this.baseGrowth = growth;
        this.baseAroma = aroma;
        this.baseRarity = rarity;
        
        setHardness(0.0f);
        setTickRandomly(true);
        setCreativeTab(null);
    }
    
    public String getStrainName() {
        return strainName;
    }
    
    @Override
    protected Item getSeed() {
        return ModItems.PURPLE_HAZE_SEED != null ? ModItems.PURPLE_HAZE_SEED : Items.WHEAT_SEEDS;
    }
    
    @Override
    protected Item getCrop() {
        return ModItems.PURPLE_HAZE_SEED != null ? ModItems.PURPLE_HAZE_SEED : Items.WHEAT;
    }
    
    @Override
    public EnumPlantType getPlantType(IBlockAccess world, BlockPos pos) {
        return EnumPlantType.Crop;
    }
    
    /**
     * Gets the CropStats from the TileEntity at the given position.
     */
    public CropStats getCropStats(World world, BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof CropTileEntity) {
            return ((CropTileEntity) tile).getStats();
        }
        return null;
    }
    
    /**
     * Sets the CropStats for the TileEntity at the given position.
     */
    public void setCropStats(World world, BlockPos pos, CropStats stats) {
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof CropTileEntity) {
            ((CropTileEntity) tile).setStats(stats);
        } else {
            CropTileEntity newTile = new CropTileEntity();
            newTile.setStats(stats);
            world.setTileEntity(pos, newTile);
        }
    }
    
    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }
    
    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new CropTileEntity();
    }
    
    @Override
    public ItemStack getItemDropped(IBlockState state, Random rand, int fortune) {
        return getSeedItem();
    }
    
    protected abstract Item getSeedItem();
    
    @Override
    public void harvestBlock(World worldIn, EntityPlayer player, BlockPos pos, IBlockState state, TileEntity te, ItemStack stack) {
        super.harvestBlock(worldIn, player, pos, state, te, stack);
        // Stats are preserved in the dropped seed item
    }
    
    @Override
    public void dropBlockAsItemWithChance(World worldIn, BlockPos pos, IBlockState state, float chance, int fortune) {
        super.dropBlockAsItemWithChance(worldIn, pos, state, chance, fortune);
        TileEntity tile = worldIn.getTileEntity(pos);
        if (tile instanceof CropTileEntity && !worldIn.isRemote) {
            CropStats stats = ((CropTileEntity) tile).getStats();
            if (stats != null) {
                ItemStack drop = getSeedItem().copy();
                if (drop.getItem() instanceof BaseSeedItem) {
                    ((BaseSeedItem) drop.getItem()).setCropStats(drop, stats);
                }
                spawnAsEntity(worldIn, pos, drop);
            }
        }
    }
}
