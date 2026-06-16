package com.straincraft.proxy;

import com.straincraft.container.GeneSplicerContainer;
import com.straincraft.gui.GeneSplicerGui;
import com.straincraft.tileentity.GeneSplicerTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IGuiHandler {
    
    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID == 0) {
            GeneSplicerTileEntity tile = (GeneSplicerTileEntity) world.getTileEntity(x, y, z);
            if (tile != null) {
                return new GeneSplicerContainer(player.inventory, tile);
            }
        }
        return null;
    }
    
    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID == 0) {
            GeneSplicerTileEntity tile = (GeneSplicerTileEntity) world.getTileEntity(x, y, z);
            if (tile != null) {
                return new GeneSplicerGui(player.inventory, tile);
            }
        }
        return null;
    }
}
