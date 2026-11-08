package com.Woshi68.TianjingFumie.entity.model;

import com.Woshi68.TianjingFumie.TianjingFumieMod;
import com.Woshi68.TianjingFumie.entity.minion.TuridSpiritEntity;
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

public class TuridSpiritModel extends EntityModel<TuridSpiritEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(TianjingFumieMod.MOD_ID, "turid_spirit"),
            "main"
    );

    private final ModelPart bone;
    private final ModelPart bone2;
    private final ModelPart bone3;
    private final ModelPart bone4;
    private final ModelPart bone5;
    private final ModelPart bone6;
    private final ModelPart bone7;

    private final float[] baseX = new float[6];
    private final float[] baseY = new float[6];
    private final float[] baseZ = new float[6];

    public TuridSpiritModel(ModelPart root) {
        this.bone = root.getChild("bone");
        this.bone2 = root.getChild("bone2");
        this.bone3 = root.getChild("bone3");
        this.bone4 = root.getChild("bone4");
        this.bone5 = root.getChild("bone5");
        this.bone6 = root.getChild("bone6");
        this.bone7 = root.getChild("bone7");

        ModelPart[] appendages = {bone2, bone3, bone4, bone5, bone6, bone7};
        for (int i = 0; i < appendages.length; i++) {
            baseX[i] = appendages[i].x;
            baseY[i] = appendages[i].y;
            baseZ[i] = appendages[i].z;
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("bone",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-2.5F, -3.5F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-0.5F, 11.5F, 1.5F));

        root.addOrReplaceChild("bone2",
                CubeListBuilder.create().texOffs(0, 12)
                        .addBox(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.5F, 13.0F, 0.5F));

        root.addOrReplaceChild("bone3",
                CubeListBuilder.create().texOffs(12, 12)
                        .addBox(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-6.5F, 14.0F, 2.5F));

        root.addOrReplaceChild("bone4",
                CubeListBuilder.create().texOffs(0, 19)
                        .addBox(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.5F, 20.0F, 2.5F));

        root.addOrReplaceChild("bone5",
                CubeListBuilder.create().texOffs(20, 5)
                        .addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-1.0F, 18.5F, -4.0F));

        root.addOrReplaceChild("bone6",
                CubeListBuilder.create().texOffs(20, 0)
                        .addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-0.4342F, 18.5F, 6.0798F));

        root.addOrReplaceChild("bone7",
                CubeListBuilder.create().texOffs(12, 19)
                        .addBox(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-4.5F, 20.0F, 0.5F));

        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public void setupAnim(TuridSpiritEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        bone.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        bone.xRot = headPitch * Mth.DEG_TO_RAD;

        ModelPart[] appendages = {bone2, bone3, bone4, bone5, bone6, bone7};
        float[] phases = {0.0F, Mth.PI / 3.0F, 2.0F * Mth.PI / 3.0F,
                Mth.PI, 4.0F * Mth.PI / 3.0F, 5.0F * Mth.PI / 3.0F};
        float[] speeds = {0.11F, -0.09F, 0.13F, -0.12F, 0.08F, -0.10F};

        for (int i = 0; i < appendages.length; i++) {
            ModelPart part = appendages[i];
            float phase = ageInTicks * speeds[i] + phases[i];
            float secondary = ageInTicks * (speeds[i] * 0.7F) + phases[i] + Mth.HALF_PI;

            part.x = baseX[i] + Mth.cos(phase) * 0.7F;
            part.y = baseY[i] + Mth.sin(phase) * 0.55F;
            part.z = baseZ[i] + Mth.sin(phase) * 0.7F;
            part.xRot = Mth.sin(secondary) * 0.35F;
            part.yRot = phase;
            part.zRot = Mth.cos(secondary) * 0.35F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        poseStack.translate(0.0F, -0.6F, 0.0F);
        poseStack.scale(1.5F, 1.5F, 1.5F);
        bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        bone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        bone6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        bone7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
