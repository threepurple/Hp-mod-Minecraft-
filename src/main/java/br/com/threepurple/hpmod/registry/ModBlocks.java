package br.com.threepurple.hpmod.registry;

import br.com.threepurple.hpmod.HPMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, HPMod.MOD_ID);
    public static final RegistryObject<Block> ARCANE_RUNE = BLOCKS.register("arcane_rune",
        () -> new Block(BlockBehaviour.Properties.of()
            .strength(2.0F, 6.0F)
            .sound(SoundType.DEEPSLATE)
            .lightLevel(state -> 7)
            .requiresCorrectToolForDrops()));
    private ModBlocks() {}
}
