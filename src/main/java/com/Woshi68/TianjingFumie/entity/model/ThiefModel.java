package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.elitemonster.ThiefEntity;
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

public class ThiefModel extends EntityModel<ThiefEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "thief"),
            "main"
    );

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public ThiefModel(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.5F, -3.5F, -3.0F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(26, 13).addBox(-4.0F, -4.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(26, 17).addBox(2.0F, -4.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.5F, 0.5F, 0.0F)
        );
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 13)
                        .addBox(-2.5F, -4.5F, -2.0F, 5.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.5F, 8.5F, 0.0F)
        );
        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(18, 13)
                        .addBox(-1.0F, -1.0F, -1.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.0F, 5.0F, 0.0F)
        );
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(0, 26)
                        .addBox(-1.0F, -1.0F, -1.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-3.0F, 5.0F, 0.0F)
        );
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(26, 0)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.0F, 13.0F, 0.0F)
        );
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(8, 26)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-1.0F, 13.0F, 0.0F)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(ThiefEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float walkAmount = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        leftLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * walkAmount;
        rightLeg.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 1.4F * walkAmount;
        leftArm.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 0.6F * walkAmount;
        rightArm.xRot = Mth.cos(limbSwing * 0.6662F) * 0.6F * walkAmount;
        body.xRot = 0.0F;
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        float attack = entity.getAttackAnim(ageInTicks - entity.tickCount);
        if (attack > 0.0F) {
            float swing = Mth.sin(Mth.sqrt(attack) * Mth.PI * 2.0F);
            rightArm.xRot -= swing * 1.8F;
            leftArm.xRot += swing * 0.5F;
        }

        float attackProgress = entity.getCombatAttackProgress(ageInTicks - entity.tickCount);
        if (attackProgress >= 0.0F) {
            if (attackProgress < 3.0F) {
                rightArm.xRot = Mth.lerp(smoothStep(attackProgress / 3.0F), rightArm.xRot, -2.6F);
            } else if (attackProgress < 6.0F) {
                rightArm.xRot = Mth.lerp(smoothStep((attackProgress - 3.0F) / 3.0F), -2.6F, 1.3F);
            } else {
                rightArm.xRot = Mth.lerp(smoothStep((attackProgress - 6.0F) / 6.0F), 1.3F,
                        Mth.cos(limbSwing * 0.6662F) * 0.6F * walkAmount);
            }
            body.xRot = attackProgress < 6.0F ? -0.12F : 0.08F;
        }

        float stealProgress = entity.getStealAnimationProgress(ageInTicks - entity.tickCount);
        if (stealProgress >= 0.0F) {
            float restingArmAngle = rightArm.xRot;
            if (stealProgress < 6.0F) {
                rightArm.xRot = Mth.lerp(smoothStep(stealProgress / 6.0F), restingArmAngle, -2.9F);
            } else if (stealProgress < 9.0F) {
                rightArm.xRot = -2.9F;
            } else if (stealProgress < 13.0F) {
                rightArm.xRot = Mth.lerp(smoothStep((stealProgress - 9.0F) / 4.0F), -2.9F, -1.2F);
            } else {
                rightArm.xRot = Mth.lerp(smoothStep((stealProgress - 13.0F) / 9.0F), -1.2F, restingArmAngle);
            }
            body.xRot = stealProgress < 9.0F ? -0.08F : 0.08F;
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
        leftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        rightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        rightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
