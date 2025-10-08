package net.soulvalley.ultrakillweapons.item;

import com.google.common.collect.ImmutableMultimap;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.soulvalley.ultrakillweapons.UltrakillWeapons;
import net.soulvalley.ultrakillweapons.item.custom.ImpactHammerItem;
import net.soulvalley.ultrakillweapons.item.custom.RevolverItem;

import javax.swing.*;

public class ModItems {
    public static DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltrakillWeapons.MOD_ID);

    public static final DeferredItem<Item> REVOLVER = ITEMS.register("revolver",
            () -> new RevolverItem(new Item.Properties()
                    .stacksTo(1)));

    public static final DeferredItem<Item> IMPACT_HAMMER = ITEMS.register("impact_hammer",
            () -> new ImpactHammerItem(new Item.Properties()
                    .stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
