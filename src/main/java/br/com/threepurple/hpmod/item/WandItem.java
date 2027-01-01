package br.com.threepurple.hpmod.item;

import br.com.threepurple.hpmod.magic.Spell;
import br.com.threepurple.hpmod.magic.SpellCasting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class WandItem extends Item {
    private static final String SELECTED_SPELL = "hpmod.selected_spell";

    public WandItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) {
            return InteractionResultHolder.success(stack);
        }

        if (player.isCrouching()) {
            int next = (player.getPersistentData().getInt(SELECTED_SPELL) + 1) % Spell.values().length;
            player.getPersistentData().putInt(SELECTED_SPELL, next);
            player.displayClientMessage(
                Component.translatable("message.hpmod.spell_selected", Spell.values()[next].displayName()),
                true
            );
            return InteractionResultHolder.consume(stack);
        }

        Spell selected = Spell.values()[Math.floorMod(
            player.getPersistentData().getInt(SELECTED_SPELL), Spell.values().length
        )];
        if (SpellCasting.cast(player, selected)) {
            return InteractionResultHolder.consume(stack);
        }
        return InteractionResultHolder.fail(stack);
    }
}
