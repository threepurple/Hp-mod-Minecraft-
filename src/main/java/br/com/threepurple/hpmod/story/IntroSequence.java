package br.com.threepurple.hpmod.story;

import br.com.threepurple.hpmod.HPMod;
import br.com.threepurple.hpmod.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Timed localized opening cutscene, played once and persisted per player. */
@Mod.EventBusSubscriber(modid = HPMod.MOD_ID)
public final class IntroSequence {
    private static final String STARTED = HPMod.MOD_ID + ".intro_started";
    private static final String FINISHED = HPMod.MOD_ID + ".intro_finished";
    private static final String TIMER = HPMod.MOD_ID + ".intro_timer";
    private static final int[] MOMENTS = {20, 80, 145, 215, 285};
    private static final String[] LINES = {
        "dialogue.hpmod.prologue.narration",
        "dialogue.hpmod.prologue.stranger",
        "dialogue.hpmod.prologue.player",
        "dialogue.hpmod.prologue.stranger_reply",
        "dialogue.hpmod.prologue.final"
    };

    private IntroSequence() {}

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!player.getPersistentData().getBoolean(FINISHED)
                && !player.getPersistentData().getBoolean(STARTED)) {
            player.getPersistentData().putBoolean(STARTED, true);
            player.getPersistentData().putInt(TIMER, 0);
        }
        if (!player.getInventory().contains(new ItemStack(ModItems.ENCHANTED_PARCHMENT.get()))) {
            player.getInventory().add(new ItemStack(ModItems.ENCHANTED_PARCHMENT.get()));
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        var data = player.getPersistentData();
        if (!data.getBoolean(STARTED) || data.getBoolean(FINISHED)) return;
        int tick = data.getInt(TIMER) + 1;
        data.putInt(TIMER, tick);
        for (int i = 0; i < MOMENTS.length; i++) {
            if (tick == MOMENTS[i]) player.sendSystemMessage(Component.translatable(LINES[i]));
        }
        if (tick >= 350) {
            data.putBoolean(FINISHED, true);
            data.putBoolean(STARTED, false);
            data.remove(TIMER);
        }
    }
}
