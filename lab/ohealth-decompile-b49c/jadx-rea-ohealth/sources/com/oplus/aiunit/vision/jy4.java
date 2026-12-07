package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/jy4;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataLinkageImageMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataLinkageImageMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/data/DataLinkageImageMcuWidgetEncoder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,119:1\n1549#2:120\n1620#2,3:121\n1864#2,2:127\n1866#2:133\n50#3,3:124\n27#3,4:129\n53#3:134\n27#3,4:135\n*S KotlinDebug\n*F\n+ 1 DataLinkageImageMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/data/DataLinkageImageMcuWidgetEncoder\n*L\n52#1:120\n52#1:121,3\n62#1:127,2\n62#1:133\n61#1:124,3\n71#1:129,4\n61#1:134\n82#1:135,4\n*E\n"})
/* loaded from: classes8.dex */
public final class jy4 extends pb1 {
    public static final int d = Integer.MAX_VALUE;

    @NotNull
    public static final ud7 e = new ud7("DataLinkageImageMcuWidgetEncoder", "toMcuBase", null, 4, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.DATA_LINKAGE_IMAGE);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.PIC;

    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @Nullable
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = widget.get("img_path_arr");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null || jsonArray.isEmpty()) {
            ud7.d(e, "img_path_arr 为空，跳过 widget", null, 2, null);
            return null;
        }
        jkb jkbVar = new jkb(null, 0, 0, 0, 0, null, null, 127, null);
        jkbVar.d(widget, context);
        return jkbVar;
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        WatchFaceAttributeType mcuType;
        int i;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonPrimitive jsonPrimitive4;
        Intrinsics.checkNotNullParameter(widget, "widget");
        EncodingContext context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        int iL = context2.l();
        ResolvedAttribute resolvedAttributeR = r(widget);
        jy4 jy4Var = this;
        int iH = db1.h(jy4Var, widget, "x", 0, 2, null);
        int iH2 = db1.h(jy4Var, widget, "y", 0, 2, null);
        JsonElement jsonElement = (JsonElement) widget.get("src");
        JsonArray jsonArray = jsonElement != null ? JsonElementKt.getJsonArray(jsonElement) : null;
        String strI = jy4Var.i(widget, "color");
        if (strI == null) {
            strI = "";
        }
        int iK = jy4Var.k(strI);
        List listEmptyList = jsonArray == null ? CollectionsKt.emptyList() : jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            JsonElement jsonElement2 = (JsonElement) JsonElementKt.getJsonObject((JsonElement) it.next()).get((Object) "pic");
            arrayList.add(jy4Var.q((jsonElement2 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : jsonPrimitive4.getContent()));
        }
        f1a f1aVar = f1a.a;
        f1aVar.d(arrayList);
        String str = (String) CollectionsKt.firstOrNull((List) arrayList);
        int iE = f1aVar.e(str != null ? str : "", context2.getDeviceProfile());
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        if (jsonArray != null) {
            int i2 = 0;
            for (Object obj : jsonArray) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonObject jsonObject = JsonElementKt.getJsonObject((JsonElement) obj);
                JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "pic");
                String strQ = jy4Var.q((jsonElement3 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? null : jsonPrimitive3.getContent());
                JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
                int i4 = i2;
                int i5 = iL;
                g3a.j(context2.getImagePool(), strQ, iE, context, 0, 8, null);
                if (i4 == jsonArray.size() - 1) {
                    i = d;
                } else {
                    JsonElement jsonElement4 = (JsonElement) jsonObject.get((Object) "rangeTo");
                    i = (jsonElement4 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? 0 : JsonElementKt.getInt(jsonPrimitive);
                }
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                jsonObjectBuilder.put("img_select", JsonElementKt.JsonPrimitive(strQ));
                jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(iH)));
                jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(iH2)));
                JsonElement jsonElement5 = (JsonElement) jsonObject.get((Object) "rangeFrom");
                jsonObjectBuilder.put("start_value", JsonElementKt.JsonPrimitive(Integer.valueOf((jsonElement5 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null) ? 0 : JsonElementKt.getInt(jsonPrimitive2))));
                jsonObjectBuilder.put("end_value", JsonElementKt.JsonPrimitive(Integer.valueOf(i)));
                jsonArrayBuilder2.add(jsonObjectBuilder.build());
                jy4Var = this;
                context2 = context;
                jsonArrayBuilder = jsonArrayBuilder2;
                i2 = i3;
                iL = i5;
            }
        }
        int i6 = iL;
        JsonArray jsonArrayBuild = jsonArrayBuilder.build();
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        jsonObjectBuilder2.put("type", JsonElementKt.JsonPrimitive(Integer.valueOf((resolvedAttributeR == null || (mcuType = resolvedAttributeR.getMcuType()) == null) ? 0 : mcuType.getValue())));
        jsonObjectBuilder2.put("img_format", JsonElementKt.JsonPrimitive(Integer.valueOf(iE)));
        jsonObjectBuilder2.put("id", JsonElementKt.JsonPrimitive(String.valueOf(i6)));
        jsonObjectBuilder2.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(ManifestWidgetType.DATA_LINKAGE_IMAGE.getWidgetType().getValue())));
        jsonObjectBuilder2.put("img_path_arr", jsonArrayBuild);
        jsonObjectBuilder2.put("color_id", JsonElementKt.JsonPrimitive(Integer.valueOf(iK)));
        jsonObjectBuilder2.put("jump_support", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder2.put("big_app_id", JsonElementKt.JsonPrimitive((Number) 1));
        jsonObjectBuilder2.put("jump_mode", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder2.put("small_app_id", JsonElementKt.JsonPrimitive((Number) 1));
        return CollectionsKt.listOf(jsonObjectBuilder2.build());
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
