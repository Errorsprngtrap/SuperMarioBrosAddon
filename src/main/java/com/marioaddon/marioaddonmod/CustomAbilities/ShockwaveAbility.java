package com.marioaddon.marioaddonmod.CustomAbilities;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
import net.threetag.palladium.logic.value.holder.FloatValueHolder;
import net.threetag.palladium.power.ability.*;
import net.threetag.palladium.power.energybar.EnergyBarUsage;
import net.threetag.palladium.util.PalladiumCodecs;

import java.util.List;

public class ShockwaveAbility extends Ability {
    public static final MapCodec<ShockwaveAbility> CODEC = RecordCodecBuilder.mapCodec((
            instance) ->
            instance.group(PalladiumCodecs.POSITIVE_FLOAT_DYNAMIC.optionalFieldOf("range", new FloatValueHolder(32.0F)).forGetter((a) -> a.range),
                    propertiesCodec(), stateCodec(), energyBarUsagesCodec()).apply(instance, ShockwaveAbility::new));

    public final FloatValueHolder range;

    public ShockwaveAbility(FloatValueHolder range, AbilityProperties properties, AbilityStateManager stateManager, List<EnergyBarUsage> energyBarUsages) {
        super(properties, stateManager, energyBarUsages);
        this.range = range;
    }

    @Override
    public AbilitySerializer<?> getSerializer() {
        return null;
    }

    public static class Serializer extends AbilitySerializer<ShockwaveAbility> {
        public Serializer() {
        }

        public MapCodec<ShockwaveAbility> codec() {
            return ShockwaveAbility.CODEC;
        }

        public void addDocumentation(CodecDocumentationBuilder<Ability, ShockwaveAbility> builder, HolderLookup.Provider provider) {
            builder.setDescription("WIP")
                    .addOptional("range", TYPE_FLOAT_VALUE, "wip range", 32.0F);

        }
    }
}
