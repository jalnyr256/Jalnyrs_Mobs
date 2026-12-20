package net.jalnyr.jalnyrsmobs.entity.client;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.jalnyr.jalnyrsmobs.entity.animation.DrugdMagicanAnimations;
import net.jalnyr.jalnyrsmobs.entity.animation.DrugdMasterAnimations;
import net.jalnyr.jalnyrsmobs.entity.custom.DrugdMagicanEntity;
import net.jalnyr.jalnyrsmobs.entity.custom.DrugdMasterEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class DrugdMasterModel extends HierarchicalModel<DrugdMasterEntity> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "drugdmaster"), "main");
	private final ModelPart drugdmaster;
	private final ModelPart body;
	private final ModelPart torso;
	private final ModelPart arm1;
	private final ModelPart hand;
	private final ModelPart staff;
	private final ModelPart ball;
	private final ModelPart arm2;
	private final ModelPart head;
	private final ModelPart leg1;
	private final ModelPart bottom;
	private final ModelPart leg2;
	private final ModelPart bottom2;

	public DrugdMasterModel(ModelPart root) {
		this.drugdmaster = root.getChild("drugdmaster");
		this.body = this.drugdmaster.getChild("body");
		this.torso = this.body.getChild("torso");
		this.arm1 = this.torso.getChild("arm1");
		this.hand = this.arm1.getChild("hand");
		this.staff = this.hand.getChild("staff");
		this.ball = this.staff.getChild("ball");
		this.arm2 = this.torso.getChild("arm2");
		this.head = this.torso.getChild("head");
		this.leg1 = this.body.getChild("leg1");
		this.bottom = this.leg1.getChild("bottom");
		this.leg2 = this.body.getChild("leg2");
		this.bottom2 = this.leg2.getChild("bottom2");
	}

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition drugdmaster = partdefinition.addOrReplaceChild("drugdmaster", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body = drugdmaster.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(32, 70).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -42.0F, 0.0F, -0.3054F, 0.0F, 0.0F));

        PartDefinition cube_r1 = torso.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(84, 52).addBox(-4.0F, -1.0F, -8.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -11.0F, 3.0F, -1.024F, 0.5956F, -0.7446F));

        PartDefinition cube_r2 = torso.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -20.0F, -10.0F, 18.0F, 25.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

        PartDefinition arm1 = torso.addOrReplaceChild("arm1", CubeListBuilder.create(), PartPose.offset(9.0F, -2.0F, -6.0F));

        PartDefinition cube_r3 = arm1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(48, 42).addBox(-3.0F, -2.0F, -10.0F, 4.0F, 3.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0F, 6.0F, -3.0F, 0.7418F, 0.0F, 0.0F));

        PartDefinition cube_r4 = arm1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 58).addBox(-1.0F, -2.0F, -3.0F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, 2.0F, 0.0132F, 0.087F, 0.5227F));

        PartDefinition hand = arm1.addOrReplaceChild("hand", CubeListBuilder.create(), PartPose.offset(10.0F, 13.0F, -12.0F));

        PartDefinition cube_r5 = hand.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(72, 92).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3054F, 0.0F, 0.0F));

        PartDefinition staff = hand.addOrReplaceChild("staff", CubeListBuilder.create().texOffs(32, 84).addBox(-1.0F, -15.6937F, -3.5071F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 88).addBox(-1.0F, -15.6937F, 1.4929F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(78, 32).addBox(1.0F, -15.6937F, 0.4929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(78, 34).addBox(1.0F, -15.6937F, -2.5071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(78, 36).addBox(-2.0F, -15.6937F, -2.5071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(44, 87).addBox(-2.0F, -15.6937F, 0.4929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 42).addBox(-1.0F, -17.6937F, -1.5071F, 2.0F, 43.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(76, 38).addBox(-1.0F, -8.6937F, -3.5071F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 80).addBox(-1.0F, -8.6937F, 1.4929F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 62).addBox(-2.0F, -8.6937F, -2.5071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 64).addBox(1.0F, -8.6937F, -2.5071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 66).addBox(1.0F, -8.6937F, 0.4929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 68).addBox(-2.0F, -8.6937F, 0.4929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 61).addBox(-2.0F, -18.6937F, -2.5071F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(38, 89).addBox(1.0F, 2.3063F, -0.5071F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 74).addBox(3.0F, 0.3063F, -0.5071F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 76).addBox(4.0F, -1.6937F, -0.5071F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 80).addBox(3.0F, -3.6937F, -0.5071F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(42, 89).addBox(1.0F, -5.6937F, -0.5071F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 90).addBox(-3.0F, -5.6937F, -0.5071F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 82).addBox(-4.0F, -3.6937F, -0.5071F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 52).addBox(-5.0F, -1.6937F, -0.5071F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 54).addBox(-4.0F, 0.3063F, -0.5071F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 92).addBox(-3.0F, 2.3063F, -0.5071F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3054F, 0.0F, 0.0F));

        PartDefinition cube_r6 = staff.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(32, 82).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 86).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -6.6937F, -0.5071F, 0.0F, 1.5708F, 0.0F));

        PartDefinition cube_r7 = staff.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(76, 40).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(38, 87).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -6.6937F, -0.5071F, 0.0F, 1.5708F, 0.0F));

        PartDefinition ball = staff.addOrReplaceChild("ball", CubeListBuilder.create().texOffs(70, 26).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(70, 32).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(70, 35).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(70, 38).addBox(1.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 74).addBox(-2.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -21.6937F, -0.5071F));

        PartDefinition arm2 = torso.addOrReplaceChild("arm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.0F, -6.0F, -10.0F, 0.0F, 0.0F, 2.0944F));

        PartDefinition cube_r8 = arm2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 62).addBox(-1.0F, -2.0F, -3.0F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -1.0F, 5.0F, -0.0249F, 0.0844F, 0.0848F));

        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -6.0F, -13.0F));

        PartDefinition cube_r9 = head.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 42).addBox(-5.0F, 0.0799F, -9.4749F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.0F, -1.0F, 0.3054F, 0.0F, 0.0F));

        PartDefinition leg1 = body.addOrReplaceChild("leg1", CubeListBuilder.create(), PartPose.offset(10.0F, -43.0F, 3.0F));

        PartDefinition bottom = leg1.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(1.0F, 19.0F, -5.0F));

        PartDefinition cube_r10 = bottom.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(70, 0).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.0F, -1.0F, -1.8776F, -1.2734F, 1.7773F));

        PartDefinition cube_r11 = bottom.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 70).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.0F, -1.0F, -0.4274F, -0.8311F, 0.2111F));

        PartDefinition cube_r12 = bottom.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(64, 66).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 22.0F, 2.0F, 0.1504F, -0.4348F, -0.0263F));

        PartDefinition cube_r13 = bottom.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(48, 66).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 22.0F, 2.0F, 0.3841F, -1.1997F, -0.3228F));

        PartDefinition cube_r14 = bottom.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(32, 92).addBox(-1.0F, -2.0F, -5.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 24.0F, 2.0F, 0.0F, -0.4363F, 0.0F));

        PartDefinition leg2 = body.addOrReplaceChild("leg2", CubeListBuilder.create(), PartPose.offset(-7.0F, -43.0F, 2.0F));

        PartDefinition bottom2 = leg2.addOrReplaceChild("bottom2", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 21.0F, -2.0F, 0.0F, 0.8727F, 0.0F));

        PartDefinition cube_r15 = bottom2.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(86, 0).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, -3.0F, -1.8776F, -1.2734F, 1.7773F));

        PartDefinition cube_r16 = bottom2.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(82, 26).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, -3.0F, -0.4274F, -0.8311F, 0.2111F));

        PartDefinition cube_r17 = bottom2.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(80, 66).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.1504F, -0.4348F, -0.0263F));

        PartDefinition cube_r18 = bottom2.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(16, 70).addBox(-2.0F, -22.0F, -2.0F, 4.0F, 22.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, 0.3841F, -1.1997F, -0.3228F));

        PartDefinition cube_r19 = bottom2.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(52, 92).addBox(-1.0F, -2.0F, -5.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 22.0F, 0.0F, 0.0F, -0.4363F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }
    private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
        pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
        pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

        this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
        this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
    }
    @Override
    public void setupAnim(DrugdMasterEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);

        this.animateWalk(DrugdMasterAnimations.WALK, limbSwing, limbSwingAmount, 2f, 1.5f);
        this.animate(entity.getAnimationState("idle"), DrugdMasterAnimations.IDLE, ageInTicks, 1f);
        this.animate(entity.getAnimationState("attack"), DrugdMasterAnimations.STAFF_SWING, ageInTicks, 1f);
        this.animate(entity.getAnimationState("attack2"), DrugdMasterAnimations.STAFF_THROW, ageInTicks, 1f);
        this.animate(entity.getAnimationState("attack3"), DrugdMasterAnimations.STAFF_STOMP, ageInTicks, 1f);
        this.animate(entity.getAnimationState("attack4"), DrugdMasterAnimations.PRAYING, ageInTicks, 1f);
        this.animate(entity.getAnimationState("attack5"), DrugdMasterAnimations.PUSH, ageInTicks, 1f);
    }

    @Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		drugdmaster.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public ModelPart root() {
        return drugdmaster;
    }
}