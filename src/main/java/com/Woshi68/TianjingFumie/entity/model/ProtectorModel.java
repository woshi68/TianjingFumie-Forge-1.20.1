package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.minion.ProtectorEntity;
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

public class ProtectorModel extends EntityModel<ProtectorEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "protector"),
            "main"
    );

    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart head;
    private final ModelPart crystal;

    public ProtectorModel(ModelPart root) {
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.head = root.getChild("head");
        this.crystal = root.getChild("crystal");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 9.1328F, -1.4119F)
        );
        body.addOrReplaceChild(
                "body_r1",
                CubeListBuilder.create().texOffs(0, 16)
                        .addBox(-6.0F, -30.0F, 0.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(3.0F, 24.8672F, -3.5881F, -0.0436F, 0.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(22, 16)
                        .addBox(-2.0F, 0.0F, -1.5F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(5.0F, 4.0F, -0.5F)
        );
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(0, 31)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-4.5F, 4.0F, -0.5F)
        );
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(12, 31)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(1.5F, 14.0F, -0.5F)
        );
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(24, 31)
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-1.5F, 14.0F, -0.5F)
        );

        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 4.1726F, -0.091F)
        );
        head.addOrReplaceChild(
                "head_r1",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-8.0F, -2.0F, 0.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(4.0F, -6.1726F, -3.909F, -0.0436F, 0.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "crystal",
                CubeListBuilder.create().texOffs(32, 0)
                        .addBox(7.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(36, 12)
                        .addBox(-1.0F, -2.5F, -7.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(32, 6)
                        .addBox(-9.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(36, 18)
                        .addBox(-1.0F, -2.5F, 6.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -6.5F, -0.5F)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(ProtectorEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float walkAmount = Math.min(limbSwingAmount, 1.0F);
        leftLeg.xRot = (float) Math.cos(limbSwing * 0.6662F) * 1.4F * walkAmount;
        rightLeg.xRot = (float) Math.cos(limbSwing * 0.6662F + Math.PI) * 1.4F * walkAmount;
        leftArm.xRot = (float) Math.cos(limbSwing * 0.6662F + Math.PI) * 0.6F * walkAmount;
        rightArm.xRot = (float) Math.cos(limbSwing * 0.6662F) * 0.6F * walkAmount;
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        crystal.yRot = ageInTicks * 0.022F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        rightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        rightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        crystal.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
