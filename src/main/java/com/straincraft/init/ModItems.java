package com.straincraft.init;

import com.straincraft.StrainCraft;
import com.straincraft.item.*;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;

@Mod.EventBusSubscriber(modid = StrainCraft.MODID)
@ObjectHolder(StrainCraft.MODID)
public class ModItems {
    
    @ObjectHolder("purple_haze_seed")
    public static final Item PURPLE_HAZE_SEED = null;
    
    @ObjectHolder("lemon_kush_seed")
    public static final Item LEMON_KUSH_SEED = null;
    
    @ObjectHolder("weed_alizer")
    public static final Item WEED_ALIZER = null;
    
    private static final RegistryHandler REGISTRY_HANDLER = new RegistryHandler();
    
    public static void preInit() {
        // Items are registered via event
    }
    
    public static void init() {
        // Initialization logic
    }
    
    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        REGISTRY_HANDLER.registerItems(event);
    }
    
    private static class RegistryHandler {
        
        public void registerItems(RegistryEvent.Register<Item> event) {
            event.getRegistry().registerAll(
                new PurpleHazeSeed(),
                new LemonKushSeed(),
                new WeedAlizer()
            );
        }
    }
}
