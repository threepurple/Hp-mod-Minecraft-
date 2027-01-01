package br.com.threepurple.hpmod.magic;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import br.com.threepurple.hpmod.registry.ModItems;

public final class SpellCasting {
    private static final Map<UUID, Long> LAST_CAST = new ConcurrentHashMap<>();
    private SpellCasting() {}
    public static boolean cast(Player player, Spell spell) {
        if (player.level().isClientSide || !(player instanceof ServerPlayer)) return false;
        if (!player.getMainHandItem().is(ModItems.WAND.get()) && !player.getOffhandItem().is(ModItems.WAND.get())) return false;
        long now = player.level().getGameTime();
        long previous = LAST_CAST.getOrDefault(player.getUUID(), Long.MIN_VALUE / 2);
        if (now - previous < spell.cooldownTicks()) return false;
        LAST_CAST.put(player.getUUID(), now);
        Level level = player.level();
        switch (spell) {
            case LUMOS -> player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 60, 0, false, false, true));
            case NOX -> player.removeEffect(MobEffects.NIGHT_VISION);
            case REVELIO -> player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 20 * 8, 0, false, true, true));
            case PROTEGO -> player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 5, 0, false, true, true));
        }
        Vec3 look = player.getLookAngle();
        level.broadcastEntityEvent(player, (byte)  byteFor(spell));
        return true;
    }
    private static int byteFor(Spell spell) { return switch (spell) { case LUMOS ->  lumine(); case NOX -> 2; case REVELIO -> 3; case PROTEGO -> 4; }; }
    private static int lumine() { return 1; }
}
