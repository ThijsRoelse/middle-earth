package net.sevenstars.middleearth.entity.beasts.warg.features;

import com.google.common.collect.Maps;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.sevenstars.middleearth.MiddleEarth;
import net.sevenstars.middleearth.client.RenderUtil;
import net.sevenstars.middleearth.entity.beasts.warg.WargEyeVariant;
import net.sevenstars.middleearth.entity.beasts.warg.WargEntityRenderState;
import net.sevenstars.middleearth.entity.beasts.warg.WargModel;
import java.util.Map;

public class WargEyesFeatureRenderer extends FeatureRenderer<WargEntityRenderState, WargModel> {
    private static final String PATH = "textures/entities/warg/eyes/";
    private static final Identifier EMISSIVE_TEXTURE = Identifier.of(MiddleEarth.MOD_ID, PATH + "warg_eyes_emissive.png");
    private static final Map<WargEyeVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(WargEyeVariant.class), (map) -> {
                map.put(WargEyeVariant.BLUE,
                        Identifier.of(MiddleEarth.MOD_ID, PATH + "warg_eyes_blue.png"));
                map.put(WargEyeVariant.ORANGE,
                        Identifier.of(MiddleEarth.MOD_ID, PATH + "warg_eyes_orange.png"));
            });

    public WargEyesFeatureRenderer(FeatureRendererContext<WargEntityRenderState, WargModel> featureRendererContext) {
        super(featureRendererContext);
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, WargEntityRenderState state, float limbAngle, float limbDistance) {
        if(state.haveEmissiveEyes) {
            queue.getBatchingQueue(1).submitModel(this.getContextModel(), state, matrices,
                    RenderLayers.entityTranslucentEmissive(EMISSIVE_TEXTURE),
                    light, OverlayTexture.DEFAULT_UV, -1, null, state.outlineColor, null);
        }
        else {
            queue.getBatchingQueue(1).submitModel(this.getContextModel(), state, matrices,
                    RenderLayers.entityCutoutNoCull(LOCATION_BY_VARIANT.get(state.eyeVariant)),
                    light, OverlayTexture.DEFAULT_UV, -1, null, state.outlineColor, null);
        }
    }
}
