package com.marioaddon.marioaddonmod.CustomAbilities;

import com.marioaddon.marioaddonmod.CustomAbilities.Abilities.DamageShieldAbility;
import com.marioaddon.marioaddonmod.CustomAbilities.Abilities.IceWalkAbility;
import com.marioaddon.marioaddonmod.CustomAbilities.Abilities.Invulnerability;
import com.marioaddon.marioaddonmod.CustomAbilities.Abilities.ShockwaveAbility;
import com.marioaddon.marioaddonmod.MarioAddonMod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.threetag.palladium.power.ability.AbilitySerializer;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public class ModAbilities {
    public static final DeferredRegister<AbilitySerializer<?>> ABILITIES = DeferredRegister.create(
            PalladiumRegistryKeys.ABILITY_SERIALIZER, MarioAddonMod.MOD_ID);

    public static final DeferredHolder<AbilitySerializer<?>, ShockwaveAbility.Serializer> SHOCKWAVE = ABILITIES.register(
            "shockwve", ShockwaveAbility.Serializer::new
    );

    public static final DeferredHolder<AbilitySerializer<?>, Invulnerability.Serializer> INVULNERABILITY = ABILITIES.register(
            "invulnerability", Invulnerability.Serializer::new
    );

    public static final DeferredHolder<AbilitySerializer<?>, DamageShieldAbility.Serializer> DAMAGE_SHIELD = ABILITIES.register(
            "damage_shield", DamageShieldAbility.Serializer::new
    );

    public static final DeferredHolder<AbilitySerializer<?>, IceWalkAbility.Serializer> ICE_WALK = ABILITIES.register(
            "ice_walk", IceWalkAbility.Serializer::new
    );

    public static void register(IEventBus eventBus) {
        ABILITIES.register(eventBus);
    }

}
