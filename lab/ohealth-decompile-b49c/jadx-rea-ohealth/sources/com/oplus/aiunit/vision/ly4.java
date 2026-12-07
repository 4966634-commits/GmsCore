package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/ly4;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "Lkotlinx/serialization/json/JsonArray;", "u", "(Lkotlinx/serialization/json/JsonObject;)Lkotlinx/serialization/json/JsonArray;", "srcArray", "", "t", "(Lkotlinx/serialization/json/JsonArray;)Ljava/util/List;", "frameNames", "", "v", "(Ljava/util/List;Lcom/oplus/aiunit/vision/ix6;)I", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataLinkageSequenceFrameMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataLinkageSequenceFrameMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/data/DataLinkageSequenceFrameMcuWidgetEncoder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1855#2,2:184\n1864#2,2:190\n1866#2:193\n1864#2,2:194\n1864#2,3:196\n1866#2:199\n27#3,4:186\n1#4:192\n*S KotlinDebug\n*F\n+ 1 DataLinkageSequenceFrameMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/data/DataLinkageSequenceFrameMcuWidgetEncoder\n*L\n65#1:184,2\n110#1:190,2\n110#1:193\n146#1:194,2\n150#1:196,3\n146#1:199\n70#1:186,4\n*E\n"})
/* loaded from: classes8.dex */
public final class ly4 extends pb1 {

    @NotNull
    public static final ud7 d = new ud7("DataLinkageSequenceFrameMcuWidgetEncoder", "toMcuBase", null, 4, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.DATA_LINKAGE_SEQUENCE_FRAME);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.PIC;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        String content;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = widget.get("src");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null || jsonArray.isEmpty()) {
            ud7.d(d, "src 为空，跳过 widget", null, 2, null);
            return null;
        }
        if (jsonArray.size() > 10) {
            throw new IllegalStateException("DataLinkageSequenceFrame state 总数超上界 10：实际 N=" + jsonArray.size());
        }
        int i = 0;
        for (JsonElement jsonElement2 : jsonArray) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement3 = jsonElement2;
            JsonObject jsonObject = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
            if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get((Object) "dataValue")) == null) {
                content = "";
            } else {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
                }
            }
            if (StringsKt.toIntOrNull(content) == null) {
                throw new IllegalStateException("DataLinkageSequenceFrame state[" + i + "] dataValue 非数字: " + content);
            }
            JsonElement jsonElement4 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "frames") : null;
            JsonArray jsonArray2 = jsonElement4 instanceof JsonArray ? (JsonArray) jsonElement4 : null;
            if (jsonArray2 == null || jsonArray2.isEmpty()) {
                throw new IllegalStateException("DataLinkageSequenceFrame state[" + i + "] frames 为空数组");
            }
            i = i2;
        }
        kkb kkbVar = new kkb(null, null, 0, 0, 0, 0, 0, 0, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        kkbVar.d(widget, context);
        return kkbVar;
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        WatchFaceAttributeType mcuType;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        int iL = context.l();
        ResolvedAttribute resolvedAttributeR = r(widget);
        JsonArray jsonArrayU = u(widget);
        List<String> listT = t(jsonArrayU);
        f1a.a.d(listT);
        int iV = v(listT, context);
        Iterator<T> it = listT.iterator();
        while (it.hasNext()) {
            g3a.j(context.getImagePool(), (String) it.next(), iV, context, 0, 8, null);
        }
        boolean zD = db1.d(this, widget, "isLoop", false, 2, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(iL)));
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(WatchFaceWidgetType.CUSTOM_SELECT_PIC.getValue())));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "x", 0, 2, null))));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "y", 0, 2, null))));
        jsonObjectBuilder.put("type", JsonElementKt.JsonPrimitive(Integer.valueOf((resolvedAttributeR == null || (mcuType = resolvedAttributeR.getMcuType()) == null) ? 0 : mcuType.getValue())));
        jsonObjectBuilder.put("img_format", JsonElementKt.JsonPrimitive(Integer.valueOf(iV)));
        jsonObjectBuilder.put("jump_mode", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("jump_id", JsonElementKt.JsonPrimitive((Number) 1));
        jsonObjectBuilder.put("jump_argument", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("src", jsonArrayU);
        jsonObjectBuilder.put("frame_interval", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "interval", 0, 2, null))));
        jsonObjectBuilder.put("is_loop_mode", JsonElementKt.JsonPrimitive(Integer.valueOf(zD ? 1 : 0)));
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

    public final List<String> t(JsonArray srcArray) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int i = 0;
        for (JsonElement jsonElement : srcArray) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement2 = jsonElement;
            JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "frames") : null;
            JsonArray jsonArray = jsonElement3 instanceof JsonArray ? (JsonArray) jsonElement3 : null;
            if (jsonArray != null) {
                int i3 = 0;
                for (JsonElement jsonElement4 : jsonArray) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    JsonElement jsonElement5 = jsonElement4;
                    JsonPrimitive jsonPrimitive = jsonElement5 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement5 : null;
                    String strQ = q(jsonPrimitive != null ? jsonPrimitive.getContent() : null);
                    if (strQ.length() == 0) {
                        throw new IllegalStateException("DataLinkageSequenceFrame state[" + i + "] frame[" + i3 + "] 路径为空");
                    }
                    listCreateListBuilder.add(strQ);
                    i3 = i4;
                }
            }
            i = i2;
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final JsonArray u(JsonObject widget) {
        Object obj = widget.get("src");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        return jsonArray == null ? new JsonArray(CollectionsKt.emptyList()) : jsonArray;
    }

    public final int v(List<String> frameNames, EncodingContext context) {
        String str = (String) CollectionsKt.firstOrNull((List) frameNames);
        if (str == null) {
            return 0;
        }
        return f1a.a.e(str, context.getDeviceProfile());
    }
}
