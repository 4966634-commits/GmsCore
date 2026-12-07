package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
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

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00128\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/uua;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLineProgressMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LineProgressMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/progress/LineProgressMcuWidgetEncoder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,51:1\n27#2,4:52\n*S KotlinDebug\n*F\n+ 1 LineProgressMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/progress/LineProgressMcuWidgetEncoder\n*L\n40#1:52,4\n*E\n"})
/* loaded from: classes8.dex */
public final class uua extends pb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.LINE_PROGRESS);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.PROGRESS;

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        WatchFaceAttributeType mcuType;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        int iL = context.l();
        ResolvedAttribute resolvedAttributeR = r(widget);
        int iH = db1.h(this, widget, "x", 0, 2, null);
        int iH2 = db1.h(this, widget, "y", 0, 2, null);
        int iH3 = db1.h(this, widget, "w", 0, 2, null);
        int iH4 = db1.h(this, widget, CmcdData.STREAMING_FORMAT_HLS, 0, 2, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        o(jsonObjectBuilder, widget, iL, ManifestWidgetType.LINE_PROGRESS);
        jsonObjectBuilder.put("type", JsonElementKt.JsonPrimitive(Integer.valueOf((resolvedAttributeR == null || (mcuType = resolvedAttributeR.getMcuType()) == null) ? 0 : mcuType.getValue())));
        jsonObjectBuilder.put("x2", JsonElementKt.JsonPrimitive(Integer.valueOf(iH + iH3)));
        jsonObjectBuilder.put("y2", JsonElementKt.JsonPrimitive(Integer.valueOf(iH2 + iH4)));
        jsonObjectBuilder.put("fg_color", JsonElementKt.JsonPrimitive(Integer.valueOf(l(i(widget, "startColor"), context))));
        jsonObjectBuilder.put("bg_color", JsonElementKt.JsonPrimitive(Integer.valueOf(l(i(widget, "bgColor"), context))));
        jsonObjectBuilder.put("path_width", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "lineWidth", 0, 2, null))));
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
