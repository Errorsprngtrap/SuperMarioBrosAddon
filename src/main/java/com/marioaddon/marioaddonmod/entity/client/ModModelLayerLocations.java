package com.marioaddon.marioaddonmod.entity.client;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayerLocations {
    public static final ModelLayerLocation BALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"ball"),"main");

    public static final ModelLayerLocation MARIO_FIREBALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"mario_fireball"),"main");

    public static final ModelLayerLocation MARIO_ICEBALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"mario_iceball"),"main");
}
