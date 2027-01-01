package br.com.threepurple.hpmod.magic;

import net.minecraft.network.chat.Component;

public enum Spell {
    LUMOS("lumos", 20),
    NOX("nox", 0),
    REVELIO("revelio", 40),
    PROTEGO("protego", 60),
    ACCIO("accio", 80);

    private final String id;
    private final int cooldownTicks;

    Spell(String id, int cooldownTicks) {
        this.id = id;
        this.cooldownTicks = cooldownTicks;
    }

    public String id() { return id; }
    public int cooldownTicks() { return cooldownTicks; }
    public Component displayName() { return Component.translatable("spell.hpmod." + id); }
}
