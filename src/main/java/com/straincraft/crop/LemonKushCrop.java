package com.straincraft.crop;

import com.straincraft.init.ModItems;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Lemon Kush crop block.
 * Moderate potency, high yield, fast growth, citrus aroma.
 */
public class LemonKushCrop extends BaseCropBlock {
    
    public LemonKushCrop() {
        super("Lemon Kush", 55, 75, 70, 60, 45);
        setRegistryName("lemon_kush_crop");
        setTranslationKey("lemon_kush_crop");
    }
    
    @Override
    protected Item getSeedItem() {
        return ModItems.LEMON_KUSH_SEED;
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
