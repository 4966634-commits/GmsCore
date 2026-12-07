package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.JsonObject;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageStrokeParamsPersist;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageStrokePersist;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/lql;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "borderPathRelative", "Lcom/google/gson/JsonObject;", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;", "stroke", "Lkotlin/Pair;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokePersist;)Lkotlin/Pair;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokeParamsPersist;", TtmlNode.TAG_P, "b", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokeParamsPersist;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageStrokeParamsPersist;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrokePersistMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StrokePersistMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/install/StrokePersistMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
/* loaded from: classes2.dex */
public final class lql {

    @NotNull
    public static final lql a = new lql();

    @NotNull
    public final Pair<TemplateStrokeParams, String> a(@Nullable ImageStrokePersist stroke) {
        if (stroke == null) {
            return TuplesKt.to(new TemplateStrokeParams(false, 0, 0.0f, 0.0f, 0, 0, 63, null), null);
        }
        String borderPath = stroke.getBorderPath();
        return TuplesKt.to(b(stroke.getParams()), StringsKt.isBlank(borderPath) ? null : borderPath);
    }

    @NotNull
    public final TemplateStrokeParams b(@NotNull ImageStrokeParamsPersist p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return new TemplateStrokeParams(p.getEnabled(), p.getColor(), p.getStrokeWidth(), p.getStrokeOffset(), p.getStyle(), p.getCapStyle());
    }

    @NotNull
    public final ImageStrokeParamsPersist c(@NotNull TemplateStrokeParams p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return new ImageStrokeParamsPersist(p.getEnabled(), p.getColor(), p.getStrokeWidth(), p.getStrokeOffset(), p.getStyle(), p.getCapStyle());
    }

    @NotNull
    public final JsonObject d(@NotNull TemplateImageItem item, @NotNull String borderPathRelative) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(borderPathRelative, "borderPathRelative");
        ImageStrokeParamsPersist imageStrokeParamsPersistC = c(item.getStrokeParams());
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enabled", Boolean.valueOf(imageStrokeParamsPersistC.getEnabled()));
        jsonObject.addProperty("color", Integer.valueOf(imageStrokeParamsPersistC.getColor()));
        jsonObject.addProperty("strokeWidth", Float.valueOf(imageStrokeParamsPersistC.getStrokeWidth()));
        jsonObject.addProperty("strokeOffset", Float.valueOf(imageStrokeParamsPersistC.getStrokeOffset()));
        jsonObject.addProperty("style", Integer.valueOf(imageStrokeParamsPersistC.getStyle()));
        jsonObject.addProperty("capStyle", Integer.valueOf(imageStrokeParamsPersistC.getCapStyle()));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("borderPath", borderPathRelative);
        jsonObject2.add(Constants.EXTRA_PARAMS, jsonObject);
        return jsonObject2;
    }
}
