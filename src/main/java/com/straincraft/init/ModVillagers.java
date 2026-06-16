package com.straincraft.init;

import com.straincraft.StrainCraft;
import com.straincraft.villager.DealerVillager;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

@Mod.EventBusSubscriber(modid = StrainCraft.MODID)
public class ModVillagers {
    
    public static DealerVillager DEALER_VILLAGER;
    
    public static void init() {
        DEALER_VILLAGER = new DealerVillager();
        VillagerRegistry.instance().registerVillager(DEALER_VILLAGER);
    }
    
    @SubscribeEvent
    public static void registerVillagers(net.minecraftforge.event.RegistryEvent.Register<Biome> event) {
        // Villager registration handled in init
    }
}
