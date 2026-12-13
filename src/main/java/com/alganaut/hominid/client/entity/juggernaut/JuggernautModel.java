package com.alganaut.hominid.client.entity.juggernaut;

import com.alganaut.hominid.client.entity.ModelHeadRotation;
import com.alganaut.hominid.entity.juggernaut.Juggernaut;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class JuggernautModel<T extends Juggernaut> extends HierarchicalModel<T> {

    private final ModelPart juggernaut;
    private final ModelPart body;
    private final ModelPart upper_body;
    private final ModelPart head;

    public JuggernautModel(ModelPart root) {
        this.juggernaut = root.getChild("juggernaut");
        this.body = this.juggernaut.getChild("body");
        this.upper_body = this.body.getChild("upper_body");
        this.head = this.upper_body.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition juggernaut = partdefinition.addOrReplaceChild("juggernaut", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body = juggernaut.addOrReplaceChild("body", CubeListBuilder.create().texOffs(36, 18).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 3.0F, 6.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, -16.0F, 0.0F));

        PartDefinition upper_body = body.addOrReplaceChild("upper_body", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -10.0F, -4.0F, 12.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition head = upper_body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 18).addBox(-5.0F, -12.0F, -4.0F, 10.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 0.0F));

        PartDefinition left_arm = upper_body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 38).mirror().addBox(0.0F, -2.5F, -2.5F, 5.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(28, 38).addBox(5.0F, 2.5F, -1.5F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -7.5F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition right_arm = upper_body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 38).addBox(-5.0F, -2.5F, -2.5F, 5.0F, 14.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(28, 38).addBox(-6.0F, 2.5F, -1.5F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -7.5F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition left_leg = juggernaut.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(40, 0).addBox(-2.0F, 0.0F, -3.0F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -13.0F, 0.5F));

        PartDefinition right_leg = juggernaut.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(40, 0).mirror().addBox(-3.0F, 0.0F, -3.0F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.0F, -13.0F, 0.5F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(Juggernaut entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        ModelHeadRotation.apply(this.head, netHeadYaw, headPitch);

        this.animateWalk(JuggernautAnimations.ANIM_JUGGERNAUT_WALK, limbSwing, limbSwingAmount, 4f, 54);
        this.animate(entity.idleAnimationState,JuggernautAnimations.ANIM_JUGGERNAUT_IDLE,ageInTicks, 1f);
        this.animate(entity.attackAnimationState,JuggernautAnimations.ANIM_JUGGERNAUT_ATTACK,ageInTicks, 1f);

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        juggernaut.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public ModelPart root() {
        return juggernaut;
    }
}