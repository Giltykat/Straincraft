package com.straincraft;

import com.straincraft.init.ModBlocks;
import com.straincraft.init.ModItems;
import com.straincraft.init.ModVillagers;
import com.straincraft.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import org.apache.logging.log4j.Logger;

@Mod(
    modid = StrainCraft.MODID,
    name = StrainCraft.NAME,
    version = StrainCraft.VERSION,
    acceptedMinecraftVersions = "[1.12.2]",
    dependencies = "required-after:forge"
)
public class StrainCraft {
    
    public static final String MODID = "straincraft";
    public static final String NAME = "StrainCraft";
    public static final String VERSION = "1.0.0";
    
    @SidedProxy(clientSide = "com.straincraft.proxy.ClientProxy", serverSide = "com.straincraft.proxy.CommonProxy")
    public static CommonProxy proxy;
    
    private static Logger logger;
    
    @Mod.Instance(MODID)
    public static StrainCraft instance;
    
    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        
        ModItems.preInit();
        ModBlocks.preInit();
    }
    
    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        NetworkRegistry.INSTANCE.registerGuiHandler(instance, proxy);
        
        ModItems.init();
        ModBlocks.init();
        ModVillagers.init();
    }
    
    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        // Post-initialization logic
    }
    
    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        // Server starting logic
    }
    
    public static Logger getLogger() {
        return logger;
    }
}
