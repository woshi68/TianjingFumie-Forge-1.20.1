package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.boss.CorruptPriest;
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

public class CorruptPriestModel extends EntityModel<CorruptPriest> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "corrupt_priest"),
            "main"
    );

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart robe;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart relic;

    public CorruptPriestModel(ModelPart root) {
        head = root.getChild("head");
        body = root.getChild("body");
        robe = root.getChild("robe");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        relic = root.getChild("relic");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation clothLift = new CubeDeformation(0.15F);

        root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 45).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                        .texOffs(42, 0).addBox(-5.0F, -7.0F, -4.5F, 10.0F, 3.0F, 9.0F)
                        .texOffs(32, 45).addBox(-4.5F, -11.0F, -4.0F, 9.0F, 4.0F, 8.0F)
                        .texOffs(0, 61).addBox(-1.0F, -14.0F, -3.0F, 2.0F, 4.0F, 6.0F),
                PartPose.offset(0.0F, -4.0F, 0.0F));

        root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(49, 12).addBox(-4.0F, -6.0F, -2.5F, 8.0F, 12.0F, 5.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition robe = root.addOrReplaceChild("robe",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-6.5F, -2.0F, -4.0F, 13.0F, 12.0F, 8.0F, clothLift)
                        .texOffs(0, 33).addBox(-7.0F, 7.0F, -4.5F, 14.0F, 3.0F, 9.0F, clothLift)
                        .texOffs(16, 61).addBox(-2.5F, -2.0F, -4.6F, 5.0F, 10.0F, 0.9F, clothLift)
                        .texOffs(56, 57).addBox(-4.5F, -9.0F, 2.0F, 9.0F, 14.0F, 1.7F, clothLift)
                        .texOffs(0, 20).addBox(-7.5F, -5.0F, -4.5F, 15.0F, 4.0F, 9.0F, clothLift),
                PartPose.ZERO);

        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(46, 33).addBox(-3.0F, 7.0F, -3.0F, 6.0F, 6.0F, 6.0F, clothLift),
                PartPose.offset(-6.0F, -8.0F, 0.0F));
        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(32, 57).addBox(-3.0F, 7.0F, -3.0F, 6.0F, 6.0F, 6.0F, clothLift),
                PartPose.offset(6.0F, -8.0F, 0.0F));

        root.addOrReplaceChild("relic",
                CubeListBuilder.create()
                        .texOffs(66, 45).addBox(-2.5F, -2.0F, -4.2F, 5.0F, 5.0F, 0.8F),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(CorruptPriest entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float walk = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        float swing = limbSwing * 0.6662F;

        head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        head.xRot = headPitch * Mth.DEG_TO_RAD;
        body.xRot = 0.0F;
        robe.xRot = 0.0F;
        if (entity.isFlying()) {
            float flightMotion = Mth.sin(ageInTicks * 0.24F) * 0.16F;
            body.xRot = -0.12F + flightMotion * 0.25F;
            robe.xRot = 0.08F - flightMotion * 0.2F;
            rightArm.xRot = -1.0F + flightMotion;
            leftArm.xRot = -1.0F - flightMotion;
            rightArm.zRot = -0.3F - flightMotion * 0.5F;
            leftArm.zRot = 0.3F + flightMotion * 0.5F;
        } else if (entity.isCastingMagic()) {
            float castSway = Mth.sin(ageInTicks * 0.25F) * 0.08F;
            rightArm.xRot = -1.65F + castSway;
            leftArm.xRot = -1.65F - castSway;
            rightArm.zRot = -0.18F;
            leftArm.zRot = 0.18F;
        } else {
            rightArm.xRot = Mth.cos(swing) * 0.45F * walk - 0.12F;
            leftArm.xRot = Mth.cos(swing + Mth.PI) * 0.45F * walk - 0.12F;
            rightArm.zRot = 0.08F;
            leftArm.zRot = -0.08F;
        }
        float ritual = Mth.sin(ageInTicks * 0.08F) * 0.08F;
        rightArm.zRot += ritual;
        leftArm.zRot -= ritual;
        robe.yRot = Mth.sin(ageInTicks * 0.04F) * 0.025F;
        relic.y = Mth.sin(ageInTicks * 0.08F) * 0.08F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        robe.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        rightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        leftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        relic.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
