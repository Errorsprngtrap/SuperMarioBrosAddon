package com.marioaddon.marioaddonmod.entity.client.MarioIceBall;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.entity.client.MarioFireball.MarioFireBallModel;
import com.marioaddon.marioaddonmod.entity.client.MarioFireball.MarioFireBallRenderState;
import com.marioaddon.marioaddonmod.entity.client.ModModelLayerLocations;
import com.marioaddon.marioaddonmod.entity.custom.MarioBallEntity;
import com.marioaddon.marioaddonmod.entity.custom.MarioIceBallEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class MarioIceBallRenderer extends EntityRenderer<MarioIceBallEntity, MarioFireBallRenderState> {
    private MarioFireBallModel model;

    public MarioIceBallRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new MarioFireBallModel(context.bakeLayer(ModModelLayerLocations.MARIO_ICEBALL));
    }

    @Override
    public MarioFireBallRenderState createRenderState() {
        return new MarioFireBallRenderState();
    }

    @Override
    public void extractRenderState(MarioIceBallEntity entity, MarioFireBallRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

    }

    @Override
    public void submit(MarioFireBallRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);

        poseStack.pushPose();

        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        submitNodeCollector.submitModel(
                this.model, state, poseStack, RenderTypes.entitySolid(getTextureLocation()), state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, null
        );
        poseStack.popPose();
    }

    public Identifier getTextureLocation() {
        return Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, "textures/entity/rock/rock.png");
    }

}
