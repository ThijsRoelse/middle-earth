package net.sevenstars.middleearth.client.model.equipment.head.helmets.humans.dunland;

import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.sevenstars.middleearth.client.model.equipment.head.helmets.HelmetAddonModel;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelPartNames;

public class DunlandIsensteelHelmetModel extends HelmetAddonModel {

    public DunlandIsensteelHelmetModel(ModelPart root) {
        super(root);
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
                .uv(0, 0).cuboid(-0.5F, -9.5F, -5.5F, 1, 5, 11)
                .uv(16, 21).cuboid(-7.5F, -1.696F, -0.5F, 15, 0, 8), ModelTransform.NONE);
        ModelPartData spikes = head.addChild("side_spikes", ModelPartBuilder.create(),
                ModelTransform.of(6.75F, -3.65F, -1F, (float) Math.toRadians(27.5), 0, 0));
        spikes.addChild("right", ModelPartBuilder.create().uv(47, 53).mirrored().cuboid(-0.3F, 1.5F, -7, 3, 0, 11),
                ModelTransform.of(-13.5F, 0, 0, 0, 0, (float) Math.toRadians(-32.5)));
        spikes.addChild("left", ModelPartBuilder.create().uv(47, 53).cuboid(-2.7F, 1.5F, -7, 3, 0, 11),
                ModelTransform.of(0, 0, 0, 0, 0, (float) Math.toRadians(32.5)));

        modelPartData.addChild(EntityModelPartNames.BODY, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        modelPartData.addChild(EntityModelPartNames.RIGHT_ARM, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        modelPartData.addChild(EntityModelPartNames.LEFT_ARM, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        modelPartData.addChild(EntityModelPartNames.RIGHT_LEG, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));
        modelPartData.addChild(EntityModelPartNames.LEFT_LEG, ModelPartBuilder.create(), ModelTransform.origin(0.0F, 0.0F, 0.0F));

        return modelData;
    }
}