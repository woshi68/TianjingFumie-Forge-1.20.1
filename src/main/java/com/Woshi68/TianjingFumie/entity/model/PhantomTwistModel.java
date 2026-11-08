package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.elitemonster.PhantomTwistEntity;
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

public class PhantomTwistModel extends EntityModel<PhantomTwistEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "phantom_twist"),
            "main"
    );
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart lowerArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public PhantomTwistModel(ModelPart root) {
        this.head = root.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.lowerArm = this.leftArm.getChild("lower_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild(
                "head", CubeListBuilder.create(),
                PartPose.offset(0.0F, -0.5F, 0.0F));
        head.addOrReplaceChild(
                "jaw",
                CubeListBuilder.create().texOffs(40, 17)
                        .addBox(-3.0F, 0.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 2.0F, -3.0F));
        head.addOrReplaceChild(
                "head_top",
                CubeListBuilder.create().texOffs(4, 2)
                        .addBox(-3.0F, -1.5F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(47, 11).addBox(1.0F, -3.5F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(48, 5).addBox(1.0F, -4.5F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(47, 11).addBox(-2.0F, -3.0F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(48, 5).addBox(-3.0F, -4.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.ZERO);

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(6, 13)
                        .addBox(-3.0F, -5.0F, -2.0F, 6.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 9.0F, 0.0F));
        PartDefinition leftArm = root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(34, 10)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.0F, 5.0F, 0.0F));
        leftArm.addOrReplaceChild(
                "lower_arm",
                CubeListBuilder.create().texOffs(23, 38)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.5236F, 0.0F, -0.3054F));
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(6, 41)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-4.0F, 5.0F, 0.0F));
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(39, 28)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(1.5F, 14.0F, -0.5F));
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(39, 41)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-1.5F, 14.0F, -0.5F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(PhantomTwistEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float walk = Math.min(limbSwingAmount, 1.0F);
        float walkCycle = limbSwing * 0.6662F;
        float attackProgress = entity.getCombatAttackProgress(ageInTicks - entity.tickCount);

        head.yRot = netHeadYaw * (float) (Math.PI / 180.0F);
        head.xRot = headPitch * (float) (Math.PI / 180.0F);
        leftLeg.xRot = (float) Math.cos(walkCycle) * 1.2F * walk;
        rightLeg.xRot = (float) Math.cos(walkCycle + Math.PI) * 1.2F * walk;
        leftArm.xRot = (float) Math.cos(walkCycle + Math.PI) * 0.8F * walk;
        rightArm.xRot = (float) Math.cos(walkCycle) * 0.8F * walk;
        lowerArm.xRot = -0.5236F;
        jaw.xRot = -0.04F - (float) (Math.sin(ageInTicks * 0.12F) * 0.03F);
        body.xRot = 0.0F;

        if (attackProgress >= 0.0F) {
            if (attackProgress < 3.0F) {
                float raise = smoothStep(attackProgress / 3.0F);
                rightArm.xRot = Mth.lerp(raise, rightArm.xRot, -2.3F);
                leftArm.xRot = Mth.lerp(raise, leftArm.xRot, -1.5F);
            } else if (attackProgress < 6.0F) {
                float strike = smoothStep((attackProgress - 3.0F) / 3.0F);
                rightArm.xRot = Mth.lerp(strike, -2.3F, 1.5F);
                leftArm.xRot = Mth.lerp(strike, -1.5F, 0.8F);
                lowerArm.xRot = Mth.lerp(strike, -0.5236F, -1.0F);
                body.xRot = -0.18F * strike;
            } else {
                float recover = smoothStep((attackProgress - 6.0F) / 6.0F);
                rightArm.xRot = Mth.lerp(recover, 1.5F, (float) Math.cos(walkCycle) * 0.8F * walk);
                leftArm.xRot = Mth.lerp(recover, 0.8F,
                        (float) Math.cos(walkCycle + Math.PI) * 0.8F * walk);
                lowerArm.xRot = Mth.lerp(recover, -1.0F, -0.5236F);
                body.xRot = -0.18F * (1.0F - recover);
            }
            jaw.xRot = Math.min(jaw.xRot, -0.9F * (1.0F - attackProgress / 12.0F));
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
