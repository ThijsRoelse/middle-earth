package net.sevenstars.middleearth.client.model.equipment.head.helmets.humans.dunland;

import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.math.Vec3d;
import net.sevenstars.middleearth.client.model.equipment.head.helmets.HelmetAddonModel;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelPartNames;
import net.sevenstars.middleearth.client.renderer.BipedEntityRenderStateAccess;
import net.sevenstars.middleearth.utils.ToRad;

public class DunlendingChiefHelmetModel extends HelmetAddonModel {
    private static final float MAX_ANGLE_HAIR = 75f;

    public final ModelPart hair;

    public DunlendingChiefHelmetModel(ModelPart root) {
        super(root);
        hair = root.getChild("head").getChild("hair");

    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = getModelData();
        return TexturedModelData.of(modelData, 64, 64);
    }

    public static ModelData getModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        ModelPartData head = modelPartData.addChild(EntityModelPartNames.HEAD, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        head.addChild(EntityModelPartNames.HAT, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        head.addChild("crest", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-0.5F, -9.5F, -5.5F, 1, 5, 11), ModelTransform.NONE);
        head.addChild("snout", ModelPartBuilder.create()
                .uv(0, 24).cuboid(-2.5F, -7.4F, -6.5F, 5, 4, 2), ModelTransform.NONE);

        head.addChild("right_ear", ModelPartBuilder.create()
                .uv(0, 16).cuboid(-1, -0.025F, -0.025F, 1, 3, 5, new Dilation(0.001F)),
                ModelTransform.of(-3.55F, -8.475F, -2.475F, (float) Math.toRadians(37.5), 0, 0));
        head.addChild("left_ear", ModelPartBuilder.create()
                .uv(12, 16).cuboid(0, -0.025F, -0.025F, 1, 3, 5, new Dilation(0.001F)),
                ModelTransform.of(3.55F, -8.475F, -2.475F, (float) Math.toRadians(37.5), 0, 0));

        head.addChild("hair", ModelPartBuilder.create()
                .uv(24, 0).cuboid(-1, -3, 0, 2, 3, 18),
                ModelTransform.of(0, -8.5F, 4.5F, (float) Math.toRadians(-90), 0, 0));

        modelPartData.addChild(EntityModelPartNames.BODY, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        modelPartData.addChild(EntityModelPartNames.RIGHT_ARM, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        modelPartData.addChild(EntityModelPartNames.LEFT_ARM, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        modelPartData.addChild(EntityModelPartNames.RIGHT_LEG, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        modelPartData.addChild(EntityModelPartNames.LEFT_LEG, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        return modelData;
    }

    public void setAngles(BipedEntityRenderState bipedEntityRenderState) {
        Vec3d velocity = ((BipedEntityRenderStateAccess) bipedEntityRenderState).getVelocity();
        double sqrVel = velocity == null ? 0.0 : velocity.lengthSquared();
        double speed = (sqrVel * 0.35f) + Math.sqrt(Math.abs(bipedEntityRenderState.limbSwingAmplitude)) * 0.4f;
        double degree = Math.min(MAX_ANGLE_HAIR, MAX_ANGLE_HAIR * speed);
        hair.resetTransform();
        hair.pitch += ToRad.ex(degree);
    }
}
