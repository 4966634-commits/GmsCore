package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00128\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/s9b;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMashCoverMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MashCoverMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/misc/MashCoverMcuWidgetEncoder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,63:1\n27#2,4:64\n*S KotlinDebug\n*F\n+ 1 MashCoverMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/misc/MashCoverMcuWidgetEncoder\n*L\n40#1:64,4\n*E\n"})
/* loaded from: classes8.dex */
public final class s9b extends pb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.MASH_COVER);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        int iL = context.l();
        DeviceProfile deviceProfile = context.getDeviceProfile();
        String strI = i(widget, "color");
        if (strI == null) {
            strI = "";
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(WatchFaceWidgetType.RECTANGLE.getValue())));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("w", JsonElementKt.JsonPrimitive(Integer.valueOf(deviceProfile.getScreenWidth())));
        jsonObjectBuilder.put(CmcdData.STREAMING_FORMAT_HLS, JsonElementKt.JsonPrimitive(Integer.valueOf(deviceProfile.getScreenHeight())));
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(iL)));
        jsonObjectBuilder.put("rect_border", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("rect_redius", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("fg_color", JsonElementKt.JsonPrimitive((Number) 0));
        if (StringsKt.startsWith$default(strI, "#", false, 2, (Object) null)) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(strI, (CharSequence) "#"), 16);
            jsonObjectBuilder.put("bg_color", JsonElementKt.JsonPrimitive(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0)));
            jsonObjectBuilder.put("color_id", JsonElementKt.JsonPrimitive((Number) 0));
        } else {
            jsonObjectBuilder.put("bg_color", JsonElementKt.JsonPrimitive((Number) (-1)));
            jsonObjectBuilder.put("color_id", JsonElementKt.JsonPrimitive(Integer.valueOf(k(strI))));
        }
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
