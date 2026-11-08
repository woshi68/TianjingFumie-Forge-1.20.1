package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.elitemonster.BerserkerEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class BerserkerModel extends EntityModel<BerserkerEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "berserker"),
            "main"
    );

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public BerserkerModel(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create().texOffs(0, 18)
                        .addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(46, 41).addBox(-2.0F, -2.0F, 3.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 52).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -1.0F, 1.0F)
        );
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-5.0F, -6.0F, -3.0F, 10.0F, 12.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(16, 34).addBox(5.0F, -6.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(16, 39).addBox(-9.0F, -6.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(32, 41).addBox(4.0F, -7.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(16, 44).addBox(-7.0F, -7.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(30, 46).addBox(-2.0F, -3.0F, 2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 9.0F, 1.0F)
        );
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(32, 14)
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-7.0F, 4.0F, 1.0F)
        );
        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(32, 0)
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(7.0F, 4.0F, 1.0F)
        );
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(32, 28)
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(3.0F, 15.0F, 1.0F)
        );
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(0, 34)
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-3.0F, 15.0F, 1.0F)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(BerserkerEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float walk = Math.min(limbSwingAmount, 1.0F);
        float walkCycle = limbSwing * 0.6662F;

        float baseHeadPitch = headPitch * Mth.DEG_TO_RAD;
        float baseArmSwing = 0.45F * walk;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = baseHeadPitch;
        body.xRot = 0.0F;
        body.y = 9.0F;
        rightArm.xRot = baseArmSwing * Mth.cos(walkCycle);
        leftArm.xRot = baseArmSwing * Mth.cos(walkCycle + Mth.PI);
        rightArm.zRot = 0.08F;
        leftArm.zRot = -0.08F;
        leftLeg.xRot = Mth.cos(walkCycle) * 0.8F * walk;
        rightLeg.xRot = Mth.cos(walkCycle + Mth.PI) * 0.8F * walk;

        float attackProgress = entity.getCombatAttackProgress(ageInTicks - entity.tickCount);
        if (attackProgress >= 0.0F) {
            if (attackProgress < 3.0F) {
                float raise = smoothStep(attackProgress / 3.0F);
                rightArm.xRot = Mth.lerp(raise, rightArm.xRot, -3.0F);
                leftArm.xRot = Mth.lerp(raise, leftArm.xRot, -3.0F);
                body.xRot = -0.2F * raise;
            } else if (attackProgress < 6.0F) {
                float slamProgress = smoothStep((attackProgress - 3.0F) / 3.0F);
                rightArm.xRot = Mth.lerp(slamProgress, -3.0F, 1.9F);
                leftArm.xRot = Mth.lerp(slamProgress, -3.0F, 1.9F);
                body.xRot = Mth.lerp(slamProgress, -0.2F, 0.65F);
                body.y = Mth.lerp(slamProgress, 9.0F, 10.5F);
            } else {
                float recover = smoothStep((attackProgress - 6.0F) / 8.0F);
                rightArm.xRot = Mth.lerp(recover, 1.8F, baseArmSwing * Mth.cos(walkCycle));
                leftArm.xRot = Mth.lerp(recover, 1.8F, baseArmSwing * Mth.cos(walkCycle + Mth.PI));
                body.xRot = Mth.lerp(recover, 0.65F, 0.0F);
                body.y = Mth.lerp(recover, 10.5F, 9.0F);
            }
        }
    }

    private static float smoothStep(float value) {
        float clamped = Mth.clamp(value, 0.0F, 1.0F);
        return clamped * clamped * (3.0F - 2.0F * clamped);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        rightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        rightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
