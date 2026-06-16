package com.straincraft.init;

import com.straincraft.StrainCraft;
import com.straincraft.block.GeneSplicerBlock;
import com.straincraft.crop.PurpleHazeCrop;
import com.straincraft.crop.LemonKushCrop;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;

@Mod.EventBusSubscriber(modid = StrainCraft.MODID)
@ObjectHolder(StrainCraft.MODID)
public class ModBlocks {
    
    @ObjectHolder("purple_haze_crop")
    public static final Block PURPLE_HAZE_CROP = null;
    
    @ObjectHolder("lemon_kush_crop")
    public static final Block LEMON_KUSH_CROP = null;
    
    @ObjectHolder("gene_splicer")
    public static final Block GENE_SPLICER = null;
    
    private static final RegistryHandler REGISTRY_HANDLER = new RegistryHandler();
    
    public static void preInit() {
        // Blocks are registered via event
    }
    
    public static void init() {
        // Initialization logic
    }
    
    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        REGISTRY_HANDLER.registerBlocks(event);
    }
    
    @SubscribeEvent
    public static void registerItemBlocks(RegistryEvent.Register<Item> event) {
        REGISTRY_HANDLER.registerItemBlocks(event);
    }
    
    private static class RegistryHandler {
        
        public void registerBlocks(RegistryEvent.Register<Block> event) {
            event.getRegistry().registerAll(
                new PurpleHazeCrop().setRegistryName("purple_haze_crop"),
                new LemonKushCrop().setRegistryName("lemon_kush_crop"),
                new GeneSplicerBlock().setRegistryName("gene_splicer")
            );
        }
        
        public void registerItemBlocks(RegistryEvent.Register<Item> event) {
            event.getRegistry().registerAll(
                new ItemBlock(PURPLE_HAZE_CROP).setRegistryName("purple_haze_crop"),
                new ItemBlock(LEMON_KUSH_CROP).setRegistryName("lemon_kush_crop"),
                new ItemBlock(GENE_SPLICER).setRegistryName("gene_splicer")
            );
        }
    }
}
