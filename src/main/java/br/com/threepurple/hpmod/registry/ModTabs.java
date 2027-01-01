package br.com.threepurple.hpmod.registry;

import br.com.threepurple.hpmod.HPMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HPMod.MOD_ID);
    public static final RegistryObject<CreativeModeTab> WIZARDING_TAB = TABS.register("wizarding", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.hpmod.wizarding"))
        .icon(() -> new ItemStack(ModItems.WAND.get()))
        .displayItems((parameters, output) -> {
            output.accept(ModItems.WAND.get());
            output.accept(ModItems.SPELLBOOK.get());
            output.accept(ModItems.PHOENIX_FEATHER.get());
            output.accept(ModItems.ENCHANTED_PARCHMENT.get());
            output.accept(ModItems.ARCANE_RUNE.get());
        }).build());
    private ModTabs() {}
}
