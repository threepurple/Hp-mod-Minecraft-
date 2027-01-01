package br.com.threepurple.hpmod.story;

import br.com.threepurple.hpmod.HPMod;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** A playable, localized story journal that advances the opening adventure. */
public final class StoryLetterItem extends Item {
    private static final String STAGE = HPMod.MOD_ID + ".story_stage";

    private static final String[][] SCENES = {
        {"story.hpmod.home.1", "story.hpmod.home.2"},
        {"story.hpmod.letter.1", "story.hpmod.letter.2"},
        {"story.hpmod.diagon.1", "story.hpmod.diagon.2"},
        {"story.hpmod.wand.1", "story.hpmod.wand.2"},
        {"story.hpmod.train.1", "story.hpmod.train.2"},
        {"story.hpmod.sorting.1", "story.hpmod.sorting.2"}
    };

    public StoryLetterItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) return InteractionResultHolder.sidedSuccess(stack, true);
        if (!(player instanceof ServerPlayer serverPlayer)) return InteractionResultHolder.pass(stack);

        int stage = serverPlayer.getPersistentData().getInt(STAGE);
        if (stage >= SCENES.length) {
            serverPlayer.sendSystemMessage(Component.translatable("story.hpmod.complete"));
            return InteractionResultHolder.success(stack);
        }

        serverPlayer.sendSystemMessage(Component.translatable(SCENES[stage][0]));
        serverPlayer.sendSystemMessage(Component.translatable(SCENES[stage][1]));
        serverPlayer.getPersistentData().putInt(STAGE, stage + 1);
        return InteractionResultHolder.success(stack);
    }
}
