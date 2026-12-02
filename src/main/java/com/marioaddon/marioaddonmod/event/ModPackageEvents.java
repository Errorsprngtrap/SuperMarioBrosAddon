package com.marioaddon.marioaddonmod.event;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.networking.ServerBoundPackets;
import com.marioaddon.marioaddonmod.networking.packet.TestPacketC2S;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = MarioAddonMod.MOD_ID)
public class ModPackageEvents {

    @SubscribeEvent
    public static void RegisterPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(TestPacketC2S.TYPE,TestPacketC2S.STREAM_CODEC, ServerBoundPackets::handleTestPacket);
    }
}
