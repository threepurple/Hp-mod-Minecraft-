package br.com.threepurple.hpmod;

import br.com.threepurple.hpmod.registry.ModBlocks;
import br.com.threepurple.hpmod.registry.ModItems;
import br.com.threepurple.hpmod.registry.ModTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(HPMod.MOD_ID)
public final class HPMod {
    public static final String MOD_ID = "hpmod";
    public HPMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModTabs.TABS.register(bus);
    }
}
