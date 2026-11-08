package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.boss.DevourerBoss;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class DevourerBossModel extends EntityModel<DevourerBoss> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "devourer_boss"),
			"main"
	);

	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart mouth;
	private final ModelPart head;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart left_leg;
	private final ModelPart right_leg;

	public DevourerBossModel(ModelPart root) {
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.mouth = this.body.getChild("mouth");
		this.head = this.body.getChild("head");
		this.left_arm = this.body.getChild("left_arm");
		this.right_arm = this.body.getChild("right_arm");
		this.left_leg = this.body.getChild("left_leg");
		this.right_leg = this.body.getChild("right_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));
		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -21.0F, 2.0F));
		PartDefinition body_r1 = body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 21).addBox(-5.0F, -12.0F, -3.0F, 10.0F, 13.0F, 6.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1309F, 0.0F, 0.0F));
		PartDefinition mouth = body.addOrReplaceChild("mouth", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, -5.5F));
		PartDefinition mouth_r1 = mouth.addOrReplaceChild("mouth_r1", CubeListBuilder.create().texOffs(29, 39).addBox(-4.0F, -3.0F, -1.5F, 8.0F, 7.0F, 4.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1309F, 0.0F, 0.0F));
		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, -2.0F));
		PartDefinition head_r1 = head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -12.0F, -5.0F, 10.0F, 12.0F, 9.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));
		PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(20, 40).addBox(-4.0F, 1.0F, -1.0F, 3.0F, 11.0F, 3.0F, new CubeDeformation(1.0F)), PartPose.offset(-6.0F, -13.0F, -2.0F));
		PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(6.0F, -13.0F, -2.0F));
		PartDefinition right_arm_r1 = right_arm.addOrReplaceChild("right_arm_r1", CubeListBuilder.create().texOffs(31, 20).addBox(1.0F, 1.0F, -3.0F, 5.0F, 12.0F, 6.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, 0.0873F, 0.0F));
		PartDefinition left_leg = body.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(-2.0F, 2.0F, -2.0F));
		PartDefinition left_leg_r1 = left_leg.addOrReplaceChild("left_leg_r1", CubeListBuilder.create().texOffs(38, 0).addBox(-4.0F, -3.0F, -1.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0436F, 0.0F, 0.0F));
		PartDefinition right_leg = body.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(2.0F, 2.0F, -2.0F));
		PartDefinition right_leg_r1 = right_leg.addOrReplaceChild("right_leg_r1", CubeListBuilder.create().texOffs(0, 40).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0436F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(DevourerBoss entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.isEatingPlayer) {
			float progress = (float) entity.eatTick / DevourerBoss.EAT_DURATION;
			this.body.xRot = 0.3F + progress * 0.5F;
			this.head.xRot = progress * 0.8F;
			this.mouth.xRot = 0.1F + progress * 1.0F;
			this.left_arm.xRot = -1.8F - progress * 0.4F;
			this.right_arm.xRot = -1.8F - progress * 0.4F;
			if (progress > 0.7F) {
				this.mouth.xRot = 1.2F;
			}
			this.left_leg.xRot = 0;
			this.right_leg.xRot = 0;
			return;
		}

		this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
		this.head.xRot = headPitch * ((float) Math.PI / 180F);
		float walkCycle = (float) Math.sin(limbSwing);
		float legMaxAngle = 0.45F * limbSwingAmount;
		float targetLeftLeg = walkCycle * legMaxAngle;
		float targetRightLeg = -walkCycle * legMaxAngle;
		float legSmooth = 0.18F;
		this.left_leg.xRot += (targetLeftLeg - this.left_leg.xRot) * legSmooth;
		this.right_leg.xRot += (targetRightLeg - this.right_leg.xRot) * legSmooth;

		float mouthAnim = (float) Math.sin(ageInTicks * 0.1F) * 0.04F;
		this.mouth.xRot = mouthAnim;

		float targetArmRot;
		if (entity.isAggressive() || limbSwingAmount > 0.01F || entity.isDashing || entity.isEatingPlayer) {
			if (entity.isDashing) {
				targetArmRot = -1.4F;
			} else {
				targetArmRot = -1.2F;
			}
		} else {
			targetArmRot = 0.1F;
		}
		float smoothRate = 0.12F;
		this.left_arm.xRot += (targetArmRot - this.left_arm.xRot) * smoothRate;
		this.right_arm.xRot += (targetArmRot - this.right_arm.xRot) * smoothRate;

		this.body.setPos(0, 0, 0);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		poseStack.pushPose();
		float scale = 2.0F;
		poseStack.scale(scale, scale, scale);
		poseStack.translate(0, -1.0F, 0);
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		poseStack.popPose();
	}
}
