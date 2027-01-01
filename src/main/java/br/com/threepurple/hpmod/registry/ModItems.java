package br.com.threepurple.hpmod.registry;

import br.com.threepurple.hpmod.HPMod;
import br.com.threepurple.hpmod.item.WandItem;
import br.com.threepurple.hpmod.story.StoryLetterItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, HPMod.MOD_ID);
    public static final RegistryObject<Item> WAND = ITEMS.register("wand", () -> new WandItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SPELLBOOK = ITEMS.register("spellbook", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> PHOENIX_FEATHER = ITEMS.register("phoenix_feather", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ENCHANTED_PARCHMENT = ITEMS.register("enchanted_parchment",
        () -> new StoryLetterItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ARCANE_RUNE = ITEMS.register("arcane_rune",
        () -> new BlockItem(ModBlocks.ARCANE_RUNE.get(), new Item.Properties()));
    private ModItems() {}
}
