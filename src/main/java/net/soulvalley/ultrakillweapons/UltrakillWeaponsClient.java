package net.soulvalley.ultrakillweapons;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.fml.common.EventBusSubscriber;


@Mod(value = UltrakillWeapons.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = UltrakillWeapons.MOD_ID, value = Dist.CLIENT)
public class UltrakillWeaponsClient {

    public UltrakillWeaponsClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        UltrakillWeapons.LOGGER.info("HELLO FROM CLIENT SETUP");
        UltrakillWeapons.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}