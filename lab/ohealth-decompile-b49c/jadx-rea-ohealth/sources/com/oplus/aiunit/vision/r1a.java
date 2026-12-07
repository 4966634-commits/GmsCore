package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import com.oplus.aiunit.vision.pb1;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/r1a;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/image/ImageMcuWidgetEncoder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,70:1\n27#2,4:71\n*S KotlinDebug\n*F\n+ 1 ImageMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/image/ImageMcuWidgetEncoder\n*L\n46#1:71,4\n*E\n"})
/* loaded from: classes8.dex */
public final class r1a extends pb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.IMAGE);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @NotNull
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        tkb tkbVar = new tkb(null, null, null, 0, 0, 31, null);
        tkbVar.d(widget, context);
        return tkbVar;
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        WatchFaceAttributeType mcuType;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        if (q(i(widget, "src")).length() == 0) {
            return CollectionsKt.emptyList();
        }
        pb1.ImageEncodeParams imageEncodeParamsS = s(widget, context);
        g3a.j(context.getImagePool(), imageEncodeParamsS.getRawPath(), imageEncodeParamsS.getImgFormat(), context, 0, 8, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        o(jsonObjectBuilder, widget, imageEncodeParamsS.getIndex(), ManifestWidgetType.IMAGE);
        ResolvedAttribute attributeType = imageEncodeParamsS.getAttributeType();
        jsonObjectBuilder.put("type", JsonElementKt.JsonPrimitive(Integer.valueOf((attributeType == null || (mcuType = attributeType.getMcuType()) == null) ? 0 : mcuType.getValue())));
        n(jsonObjectBuilder, imageEncodeParamsS.getRawPath(), imageEncodeParamsS.getImgFormat());
        jsonObjectBuilder.put("img_zoom", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("align", JsonElementKt.JsonPrimitive((Number) 21));
        jsonObjectBuilder.put("alian_obj", JsonElementKt.JsonPrimitive((Number) 255));
        jsonObjectBuilder.put("widget_id", JsonElementKt.JsonPrimitive(""));
        jsonObjectBuilder.put("jump_txt", JsonElementKt.JsonPrimitive(""));
        jsonObjectBuilder.put("color_id", JsonElementKt.JsonPrimitive(Integer.valueOf(l(i(widget, "color"), context))));
        return CollectionsKt.listOf(jsonObjectBuilder.build());
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public Set<ManifestWidgetType> getSupportedTypes() {
        return this.supportedTypes;
    }

    @Override // com.oplus.aiunit.vision.pb1
    @NotNull
    /* renamed from: m, reason: from getter */
    public AttributeTable getAttributeTable() {
        return this.attributeTable;
    }
}
