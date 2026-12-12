package com.marioaddon.marioaddonmod.entity.client;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayerLocations {
    public static final ModelLayerLocation CUBEMOB =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"cubemob"),"main");

    public static final ModelLayerLocation PUFFBALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"puffball"),"main");

    public static final ModelLayerLocation WARTURTLE =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"warturtle"),"main");

    public static final ModelLayerLocation WARTURTLE_ARMOR =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"warturtle_armor"),"armor");

    public static final ModelLayerLocation GIRAFFE =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"giraffe"),"main");

    public static final ModelLayerLocation GIRAFFE_SADDLE =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"giraffe_saddle"),"saddle");

    public static final ModelLayerLocation ROCK =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"rock"),"main");

    public static final ModelLayerLocation BALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"ball"),"main");

    public static final ModelLayerLocation MARIO_FIREBALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"mario_fireball"),"main");

    public static final ModelLayerLocation MARIO_ICEBALL =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,"mario_iceball"),"main");
}
