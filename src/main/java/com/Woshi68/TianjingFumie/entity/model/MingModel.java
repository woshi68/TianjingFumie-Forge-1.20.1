package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.elitemonster.MingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class MingModel extends EntityModel<MingEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "ming"),
            "main"
    );

    private final ModelPart core;
    private final ModelPart body;
    private final ModelPart arms;
    private final ModelPart legs;
    private final ModelPart ring;
    private final ModelPart secondRing;

    public MingModel(ModelPart root) {
        this.core = root.getChild("head");
        this.body = root.getChild("body");
        this.arms = root.getChild("arm");
        this.legs = root.getChild("leg");
        this.ring = root.getChild("ring");
        this.secondRing = root.getChild("ring2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-3.0F, -2.4167F, -3.0F, 6.0F, 6.0F, 6.0F)
                        .texOffs(42, 44).addBox(-2.0F, -1.4167F, 3.0F, 4.0F, 4.0F, 1.0F)
                        .texOffs(0, 45).addBox(-2.0F, -1.4167F, -4.0F, 4.0F, 4.0F, 1.0F)
                        .texOffs(38, 21).addBox(3.0F, -1.4167F, -2.0F, 1.0F, 4.0F, 4.0F)
                        .texOffs(32, 44).addBox(-4.0F, -1.4167F, -2.0F, 1.0F, 4.0F, 4.0F)
                        .texOffs(18, 30).addBox(-2.0F, -3.4167F, -2.0F, 4.0F, 1.0F, 4.0F),
                PartPose.offset(0.0F, 3.4167F, 2.0F)
        );

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 15)
                        .addBox(-3.0F, -4.0F, -3.0F, 6.0F, 8.0F, 6.0F),
                PartPose.offset(0.0F, 11.0F, 2.0F)
        );

        root.addOrReplaceChild(
                "arm",
                CubeListBuilder.create().texOffs(34, 34).addBox(-5.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F)
                        .texOffs(0, 35).addBox(-1.0F, -4.0F, 3.0F, 2.0F, 8.0F, 2.0F)
                        .texOffs(16, 35).addBox(-1.0F, -4.0F, -5.0F, 2.0F, 8.0F, 2.0F)
                        .texOffs(8, 35).addBox(3.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F),
                PartPose.offset(0.0F, 11.0F, 2.0F)
        );

        root.addOrReplaceChild(
                "leg",
                CubeListBuilder.create().texOffs(24, 35).addBox(1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F)
                        .texOffs(38, 11).addBox(-3.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F)
                        .texOffs(42, 0).addBox(-1.0F, -4.0F, -3.0F, 2.0F, 8.0F, 2.0F)
                        .texOffs(42, 34).addBox(-1.0F, -4.0F, 1.0F, 2.0F, 8.0F, 2.0F),
                PartPose.offset(0.0F, 19.0F, 2.0F)
        );

        root.addOrReplaceChild(
                "ring",
                CubeListBuilder.create().texOffs(24, 9).addBox(-4.0F, -0.5F, -7.0F, 8.0F, 1.0F, 1.0F)
                        .texOffs(0, 33).addBox(-4.0F, -0.5F, 6.0F, 8.0F, 1.0F, 1.0F)
                        .texOffs(10, 45).addBox(-5.0F, -0.5F, -6.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(14, 45).addBox(-6.0F, -0.5F, -5.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(45, 46).addBox(-7.0F, -0.5F, -4.0F, 1.0F, 1.0F, 8.0F)
                        .texOffs(18, 45).addBox(-6.0F, -0.5F, 4.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(22, 45).addBox(-5.0F, -0.5F, 5.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(18, 55).addBox(6.0F, -0.5F, -4.0F, 1.0F, 1.0F, 8.0F)
                        .texOffs(26, 45).addBox(5.0F, -0.5F, -5.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(46, 10).addBox(4.0F, -0.5F, -6.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(46, 12).addBox(5.0F, -0.5F, 4.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(46, 14).addBox(4.0F, -0.5F, 5.0F, 1.0F, 1.0F, 1.0F),
                PartPose.offset(0.0F, 12.5F, 2.0F)
        );

        root.addOrReplaceChild(
                "ring2",
                CubeListBuilder.create().texOffs(34, 30).addBox(-4.0F, -0.5F, -8.0F, 8.0F, 1.0F, 1.0F)
                        .texOffs(34, 32).addBox(-4.0F, -0.5F, 7.0F, 8.0F, 1.0F, 1.0F)
                        .texOffs(46, 16).addBox(-5.0F, -0.5F, -7.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(46, 18).addBox(-6.0F, -0.5F, -6.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(0, 55).addBox(-8.0F, -0.5F, -4.0F, 1.0F, 1.0F, 8.0F)
                        .texOffs(10, 47).addBox(-7.0F, -0.5F, 4.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(14, 47).addBox(-6.0F, -0.5F, 5.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(24, 0).addBox(7.0F, -0.5F, -4.0F, 1.0F, 1.0F, 8.0F)
                        .texOffs(18, 47).addBox(6.0F, -0.5F, -5.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(22, 47).addBox(5.0F, -0.5F, -6.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(26, 47).addBox(5.0F, -0.5F, 5.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(48, 20).addBox(4.0F, -0.5F, 6.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(48, 22).addBox(-5.0F, -0.5F, 6.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(48, 24).addBox(6.0F, -0.5F, 4.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(48, 26).addBox(4.0F, -0.5F, -7.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(48, 28).addBox(-7.0F, -0.5F, -5.0F, 1.0F, 1.0F, 1.0F),
                PartPose.offset(0.0F, 14.5F, 2.0F)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(MingEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float time = ageInTicks * 0.08F;
        float drift = ageInTicks * 0.12F + limbSwing * 0.12F;
        float movement = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        float bob = Mth.sin(drift) * (0.12F + movement * 0.12F);
        float attack = entity.getAttackProgress(ageInTicks - entity.tickCount);
        float attackSpin = attack >= 0.0F
                ? (1.0F - attack / MingEntity.ATTACK_ANIMATION_TICKS) * 0.45F
                : 0.0F;

        this.core.xRot = 0.0F;
        this.core.yRot = 0.0F;
        this.core.zRot = Mth.sin(drift * 0.5F) * 0.025F;
        this.core.y = 3.4167F + bob;
        this.body.xRot = 0.0F;
        this.body.yRot = 0.0F;
        this.body.zRot = Mth.sin(drift * 0.5F + 0.6F) * 0.035F;
        this.body.y = 11.0F + bob;
        this.arms.xRot = 0.0F;
        this.arms.yRot = 0.0F;
        this.arms.zRot = Mth.sin(drift * 0.5F + 1.0F) * 0.025F;
        this.arms.y = 11.0F + bob;
        this.legs.xRot = 0.0F;
        this.legs.yRot = 0.0F;
        this.legs.zRot = Mth.sin(drift * 0.5F + 1.8F) * 0.02F;
        this.legs.y = 19.0F + bob;

        this.ring.yRot = time + attackSpin;
        this.secondRing.yRot = -time * 1.25F - attackSpin;
        this.ring.y = 12.5F + bob + Mth.sin(time) * 1.0F;
        this.secondRing.y = 14.5F + bob - Mth.sin(time) * 1.0F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        this.core.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.arms.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.ring.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.secondRing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
