package net.soulvalley.ultrakillweapons.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.soulvalley.ultrakillweapons.UltrakillWeapons;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, UltrakillWeapons.MOD_ID);

    public static final Supplier<CreativeModeTab> ULTRAKILL_WEAPONS_TAB = CREATIVE_MODE_TAB.register("ultrakill_weapons_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.REVOLVER.get()))
                    .title(Component.translatable("creativetab.ultrakill_weapons.ultrakill_weapons"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.REVOLVER);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
