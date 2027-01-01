package br.com.threepurple.hpmod.story;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import br.com.threepurple.hpmod.HPMod;

@Mod.EventBusSubscriber(modid = HPMod.MOD_ID)
public final class StoryProgress {
    public static final String DATA_KEY = HPMod.MOD_ID + ".story_stage";
    public static int getStage(Player player) { return player.getPersistentData().getInt(DATA_KEY); }
    public static boolean advance(Player player, int expectedStage) {
        if (getStage(player) != expectedStage) return false;
        player.getPersistentData().putInt(DATA_KEY, expectedStage + 1);
        return true;
    }
    @SubscribeEvent
    public static void clonePlayer(PlayerEvent.Clone event) {
        CompoundTag oldData = event.getOriginal().getPersistentData();
        event.getEntity().getPersistentData().putInt(DATA_KEY, oldData.getInt(DATA_KEY));
    }
}
