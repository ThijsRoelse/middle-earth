package net.sevenstars.middleearth.client.model.equipment.chest.backAttachments.unarmored;

import net.sevenstars.middleearth.client.model.equipment.chest.backAttachments.CloakCapeModel;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelPartNames;

public class UnarmoredWolfCapeModel extends CloakCapeModel {

    public UnarmoredWolfCapeModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        ModelPartData head = modelPartData.addChild(EntityModelPartNames.HEAD, ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));
        head.addChild(EntityModelPartNames.HAT, ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));

        head.addChild("hood3", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-4.0F, -8.21F, -3.984F, 8.0F, 8.0F, 8.0F, new Dilation(0.6F))
                .uv(32, 0).cuboid(-4.0F, -8.3F, -3.984F, 8.0F, 8.0F, 8.0F, new Dilation(0.9F))
                .uv(0, 73).cuboid(-4.0F, -7.8F, -4.61F, 8.0F, 5.0F, 2.0F, new Dilation(0.1F)),
                ModelTransform.NONE);

        head.addChild("wolf_head", ModelPartBuilder.create()
                .uv(32, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(1.0F))
                .uv(32, 80).cuboid(-3.0F, -13.5F, -3.0F, 6.0F, 5.0F, 6.0F)
                .uv(50, 80).cuboid(-3.0F, -15.5F, -1.0F, 2.0F, 2.0F, 1.0F)
                .uv(50, 80).mirrored().cuboid(1.0F, -15.5F, -1.0F, 2.0F, 2.0F, 1.0F).mirrored(false)
                .uv(56, 80).cuboid(-1.5F, -10.5F, -7.0F, 3.0F, 4.0F, 4.0F),
                ModelTransform.NONE);

        ModelPartData body = modelPartData.addChild(EntityModelPartNames.BODY, ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));
        body.addChild("cape_shoulder", ModelPartBuilder.create().uv(0, 16).cuboid(-4.0F, -23.5F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.55F)),
                ModelTransform.origin(0.0F, 23.0F, 0.016F));

        body.addChild("fur", ModelPartBuilder.create()
                .uv(76, 68).cuboid(-9.49F, -2.0F, -3.75F, 19.0F, 5.0F, 7.0F, new Dilation(0.3F))
                .uv(24, 66).cuboid(-9.5F, -2.0F, -3.75F, 19.0F, 7.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0f, 0.0f));

        ModelPartData cape = body.addChild("cape", ModelPartBuilder.create()
                .uv(0, 32).mirrored().cuboid(-9F, 0.5F, -3F, 18.0F, 13.0F, 6.0F, new Dilation(0.4F)).mirrored(false)
                .uv(0, 94).mirrored().cuboid(-9F, 0.5F, -3F, 18.0F, 13.0F, 6.0F, new Dilation(0.39F)).mirrored(false),
                ModelTransform.origin(0.0F, 1.0f, 0.0f));

        cape.addChild("cape_low", ModelPartBuilder.create()
                .uv(0, 51).mirrored().cuboid(-9F, 0.7F, -3F, 18.0F, 9.0F, 6.0F, new Dilation(0.4F)).mirrored(false)
                .uv(0, 113).mirrored().cuboid(-9F, 0.7F, -3F, 18.0F, 9.0F, 6.0F, new Dilation(0.39F)).mirrored(false),
                ModelTransform.origin(0.0f, 13.3158f, 0.0f));

        ModelPartData right_arm = modelPartData.addChild(EntityModelPartNames.RIGHT_ARM, ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));
        right_arm.addChild("right_arm_shoulder_cape", ModelPartBuilder.create().uv(24, 16).cuboid(-4.0F, -2.5F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)),
                ModelTransform.origin(-0.0F, -0.0F, 0.0F));

        ModelPartData left_arm = modelPartData.addChild(EntityModelPartNames.LEFT_ARM, ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));
        left_arm.addChild("left_arm_shoulder_cape", ModelPartBuilder.create().uv(40, 16).mirrored().cuboid(0.0F, -2.5F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.25F)).mirrored(false),
                ModelTransform.origin(0.0F, -0.0F, 0.0F));

        ModelPartData right_leg = modelPartData.addChild(EntityModelPartNames.RIGHT_LEG, ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));
        right_leg.addChild("right_leg", ModelPartBuilder.create().uv(72, 16).cuboid(-2.1F, -1.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.55F)),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));

        ModelPartData left_leg = modelPartData.addChild(EntityModelPartNames.LEFT_LEG, ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));
        left_leg.addChild("left_leg", ModelPartBuilder.create().uv(56, 16).mirrored().cuboid(-1.968F, -1.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.55F)).mirrored(false),
                ModelTransform.origin(0.0F, 0.0F, 0.0F));

        return TexturedModelData.of(modelData, 128, 128);
    }
}
