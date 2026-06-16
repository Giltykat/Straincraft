package com.straincraft.crop;

import com.straincraft.init.ModItems;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Purple Haze crop block.
 * High potency, moderate yield, slow growth, strong aroma.
 */
public class PurpleHazeCrop extends BaseCropBlock {
    
    public PurpleHazeCrop() {
        super("Purple Haze", 75, 50, 40, 80, 65);
        setRegistryName("purple_haze_crop");
        setTranslationKey("purple_haze_crop");
    }
    
    @Override
    protected Item getSeedItem() {
        return ModItems.PURPLE_HAZE_SEED;
    }
    
    @Override
    public void onPlantGrow(IBlockState state, World world, BlockPos pos, BlockPos source) {
        // Growth rate is affected by the growth stat
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof CropTileEntity) {
            CropStats stats = ((CropTileEntity) tile).getStats();
            if (stats != null) {
                // Higher growth stat = faster growth (lower tick delay)
                int growthFactor = Math.max(1, 100 - stats.getGrowth());
                world.scheduleUpdate(pos, this, growthFactor);
            }
        }
        super.onPlantGrow(state, world, pos, source);
    }
}
