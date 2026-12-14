package com.marioaddon.marioaddonmod.CustomAbilities.Abilities;

import com.marioaddon.marioaddonmod.CustomAbilities.ModAbilities;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
import net.threetag.palladium.logic.value.holder.FloatValueHolder;
import net.threetag.palladium.power.ability.*;
import net.threetag.palladium.power.energybar.EnergyBarUsage;
import net.threetag.palladium.util.PalladiumCodecs;

import java.util.List;

public class IceWalkAbility extends Ability {
    public static final MapCodec<IceWalkAbility> CODEC = RecordCodecBuilder.mapCodec((
            instance) ->
            instance.group(
                    Codec.INT.optionalFieldOf("radius",1).forGetter((a) -> a.radius),
                            propertiesCodec(), stateCodec(), energyBarUsagesCodec())
                    .apply(instance, IceWalkAbility::new));

    public final int radius;

    public IceWalkAbility(int radius ,AbilityProperties properties, AbilityStateManager stateManager, List<EnergyBarUsage> energyBarUsages) {
        super(properties, stateManager, energyBarUsages);
        this.radius = radius;
    }

    @Override
    public boolean tick(LivingEntity entity, AbilityInstance<?> abilityInstance, boolean enabled) {
        if (enabled && entity.onGround()) {
            if (!entity.level().isClientSide() && entity.level() instanceof ServerLevel serverLevel) {
                ServerLevel server = serverLevel;
                BlockPos entityPosition = entity.blockPosition();

                for (BlockPos pos : BlockPos.betweenClosed(
                        entityPosition.offset(-radius,-1,-radius),
                        entityPosition.offset(radius,-1,radius))
                ){
                    if (pos.closerToCenterThan(entity.position(), radius)) {
                        BlockState currentState = serverLevel.getBlockState(pos);
                        BlockState currentUpState = serverLevel.getBlockState(pos.above());

                        if (currentState.is(Blocks.WATER) && (currentUpState.is(Blocks.AIR) || currentUpState.is(Blocks.CAVE_AIR))) {
                            serverLevel.setBlockAndUpdate(pos, Blocks.FROSTED_ICE.defaultBlockState());
                            serverLevel.scheduleTick(pos, Blocks.FROSTED_ICE, Mth.nextInt(entity.getRandom(),120,200));
                        }
                        else if (currentState.is(Blocks.LAVA) && (currentUpState.is(Blocks.AIR) || currentUpState.is(Blocks.CAVE_AIR))) {
                            serverLevel.setBlockAndUpdate(pos, Blocks.OBSIDIAN.defaultBlockState());
                        }
                    }
                }
            }
        }
        return super.tick(entity, abilityInstance, enabled);
    }

    @Override
    public AbilitySerializer<?> getSerializer() {
        return ModAbilities.ICE_WALK.get();
    }

    public static class Serializer extends AbilitySerializer<IceWalkAbility> {
        public Serializer() {
        }

        @Override
        public MapCodec<IceWalkAbility> codec() {
            return IceWalkAbility.CODEC;
        }

        @Override
        public void addDocumentation(CodecDocumentationBuilder<Ability, IceWalkAbility> codecDocumentationBuilder, HolderLookup.Provider provider) {
            codecDocumentationBuilder.setDescription("wip")
                    .addOptional("radius",TYPE_INT,"wip radius",1)
                    .addExampleObject(new IceWalkAbility(
                            1,
                            AbilityProperties.BASIC, AbilityStateManager.EMPTY, List.of())
                    );
        }
    }
}
