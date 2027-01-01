package br.com.threepurple.hpmod.magic;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import br.com.threepurple.hpmod.registry.ModItems;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

public final class SpellCasting {
    private static final Map<UUID, Long> LAST_CAST = new ConcurrentHashMap<>();

    private SpellCasting() {}

    public static boolean cast(Player player, Spell spell) {
        if (!(player instanceof ServerPlayer) || player.level().isClientSide) return false;
        if (!player.getMainHandItem().is(ModItems.WAND.get())
            && !player.getOffhandItem().is(ModItems.WAND.get())) return false;

        long now = player.level().getGameTime();
        long previous = LAST_CAST.getOrDefault(player.getUUID(), Long.MIN_VALUE / 2);
        if (now - previous < spell.cooldownTicks()) return false;
        LAST_CAST.put(player.getUUID(), now);

        switch (spell) {
            case LUMOS -> player.addEffect(new MobEffectInstance(
                MobEffects.NIGHT_VISION, 20 * 60, 0, false, false, true));
            case NOX -> player.removeEffect(MobEffects.NIGHT_VISION);
            case REVELIO -> player.addEffect(new MobEffectInstance(
                MobEffects.GLOWING, 20 * 8, 0, false, true, true));
            case PROTEGO -> player.addEffect(new MobEffectInstance(
                MobEffects.DAMAGE_RESISTANCE, 20 * 5, 0, false, true, true));
        }
        player.level().broadcastEntityEvent(player, (byte) (spell.ordinal() + 1));
        return true;
    }
}
