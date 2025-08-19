package net.alminoris.missingtrees.event;

import net.alminoris.missingtrees.MissingTrees;
import net.alminoris.missingtrees.block.entity.ModBlockEntities;
import net.alminoris.missingtrees.entity.client.ModModelLayers;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.neoforged.fml.common.EventBusSubscriber;

import static net.alminoris.missingtrees.util.helper.ModBlockSetsHelper.WOOD_NAMES;

@EventBusSubscriber(modid = MissingTrees.MOD_ID, value = net.neoforged.api.distmarker.Dist.CLIENT)
public class ModEventBusClientEvents
{
    @net.neoforged.bus.api.SubscribeEvent
    public static void registerLayer(net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        for(String name : WOOD_NAMES)
        {
            event.registerLayerDefinition(ModModelLayers.BOAT_LAYERS.get(name), BoatModel::createBodyModel);
            event.registerLayerDefinition(ModModelLayers.CHEST_BOAT_LAYERS.get(name), ChestBoatModel::createBodyModel);
        }
    }

    @net.neoforged.bus.api.SubscribeEvent
    public static void registerBER(net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_SIGN.get(), SignRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MOD_HANGING_SIGN.get(), HangingSignRenderer::new);
    }
}