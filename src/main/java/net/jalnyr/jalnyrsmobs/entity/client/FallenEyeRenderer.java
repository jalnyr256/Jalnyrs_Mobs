package net.jalnyr.jalnyrsmobs.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.jalnyr.jalnyrsmobs.entity.custom.DrugdMasterEntity;
import net.jalnyr.jalnyrsmobs.entity.custom.FallenEyeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FallenEyeRenderer extends MobRenderer<FallenEyeEntity, FallenEyeModel> {

    public FallenEyeRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new FallenEyeModel(pContext.bakeLayer(ModModelLayers.FALLEN_EYE_LAYER)), 1f);
    }

    @Override
    public ResourceLocation getTextureLocation(FallenEyeEntity pEntity) {
        return new ResourceLocation(Jalnyrsmobs.MOD_ID, "textures/entity/fallen_eye.png");
    }

    @Override
    public void render(FallenEyeEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pMatrixStack.scale(1f, 3f, 1f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}
