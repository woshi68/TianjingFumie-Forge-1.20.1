package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.minion.PolluterEntity;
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

public class PolluterModel extends EntityModel<PolluterEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "polluter"),
            "main"
    );

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public PolluterModel(ModelPart root) {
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

        PartDefinition head = root.addOrReplaceChild(
                "head", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, 0.0F));
        head.addOrReplaceChild(
                "face",
                CubeListBuilder.create().texOffs(40, 13)
                        .addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -2.0F, -3.5F, -0.0873F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "head_cube",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0873F, 0.0F, 0.0F));

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 16)
                        .addBox(-4.0F, -15.0F, -2.0F, 8.0F, 11.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(16, 31).addBox(-2.0F, -12.0F, -3.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(32, 13).addBox(0.0F, -8.0F, 2.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(16, 34).addBox(-4.0F, -12.0F, 2.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 16.0F, 0.0F));

        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(24, 16)
                        .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-6.0F, 2.0F, 0.0F));
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(24, 30)
                        .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(6.0F, 2.0F, 0.0F));
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(0, 31)
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.0F, 12.0F, 0.0F));
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(32, 0)
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-2.0F, 12.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(PolluterEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float walk = Math.min(limbSwingAmount, 1.0F);
        float swing = limbSwing * 0.6662F;
        float idle = Mth.sin(ageInTicks * 0.08F);
        float attackProgress = entity.getCombatAttackProgress(ageInTicks - entity.tickCount);

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        body.xRot = idle * 0.025F;
        body.y = 16.0F + Mth.sin(ageInTicks * 0.12F) * 0.15F;
        leftLeg.xRot = Mth.cos(swing) * 1.2F * walk;
        rightLeg.xRot = Mth.cos(swing + Mth.PI) * 1.2F * walk;
        leftArm.xRot = Mth.cos(swing + Mth.PI) * 0.7F * walk + idle * 0.04F;
        rightArm.xRot = Mth.cos(swing) * 0.7F * walk - idle * 0.04F;

        if (attackProgress >= 0.0F) {
            if (attackProgress < 3.0F) {
                float raise = attackProgress / 3.0F;
                rightArm.xRot = Mth.lerp(raise, rightArm.xRot, -2.0F);
                body.xRot -= 0.12F * raise;
            } else if (attackProgress < 6.0F) {
                float strike = (attackProgress - 3.0F) / 3.0F;
                rightArm.xRot = Mth.lerp(strike, -2.0F, 1.2F);
                leftArm.xRot = Mth.lerp(strike, leftArm.xRot, -0.8F);
                body.xRot = Mth.lerp(strike, -0.12F, 0.2F);
            } else {
                float recover = Mth.clamp((attackProgress - 6.0F) / 6.0F, 0.0F, 1.0F);
                rightArm.xRot = Mth.lerp(recover, 1.2F, Mth.cos(swing) * 0.7F * walk);
                leftArm.xRot = Mth.lerp(recover, -0.8F,
                        Mth.cos(swing + Mth.PI) * 0.7F * walk + idle * 0.04F);
                body.xRot = Mth.lerp(recover, 0.2F, idle * 0.025F);
            }
        }
        body.yRot = 0.0F;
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
