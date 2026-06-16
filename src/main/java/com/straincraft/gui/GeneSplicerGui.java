package com.straincraft.gui;

import com.straincraft.StrainCraft;
import com.straincraft.container.GeneSplicerContainer;
import com.straincraft.tileentity.GeneSplicerTileEntity;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GeneSplicerGui extends GuiContainer {
    
    private static final ResourceLocation TEXTURE = new ResourceLocation(StrainCraft.MODID, "textures/gui/gene_splicer.png");
    
    private final GeneSplicerTileEntity tileEntity;
    
    public GeneSplicerGui(InventoryPlayer playerInventory, GeneSplicerTileEntity tileEntity) {
        super(new GeneSplicerContainer(playerInventory, tileEntity));
        this.tileEntity = tileEntity;
        
        xSize = 176;
        ySize = 166;
    }
    
    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString("Gene Splicer", 8, 6, 0x404040);
        fontRenderer.drawString("Parent A", 53, 17, 0x404040);
        fontRenderer.drawString("Parent B", 101, 17, 0x404040);
        fontRenderer.drawString("Output", 72, 47, 0x404040);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        mc.renderEngine.bindTexture(TEXTURE);
        drawTexturedModalRect(guiLeft, guiTop, 0, 0, xSize, ySize);
    }
}
