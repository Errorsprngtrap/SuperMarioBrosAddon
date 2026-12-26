package com.marioaddon.marioaddonmod.sound;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, MarioAddonMod.MOD_ID);

    public static final DeferredHolder<SoundEvent,SoundEvent> SUPER_STAR_THEME = registerJukeBoxSong("super_star_theme");



    private static DeferredHolder<SoundEvent,SoundEvent> registerJukeBoxSong(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, name);
        return SOUND_EVENTS.register(name,()->SoundEvent.createVariableRangeEvent(id));
    }

    private static Supplier<SoundEvent> registerSoundEvent(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, name);
        return SOUND_EVENTS.register(name,()->SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus bus) {
        SOUND_EVENTS.register(bus);
    }
}
