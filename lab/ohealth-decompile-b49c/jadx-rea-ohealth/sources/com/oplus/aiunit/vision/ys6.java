package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ys6;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "obj", "", "arrayKey", "", "index", "t", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditWidgetMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditWidgetMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/edit/EditWidgetMcuWidgetEncoder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,104:1\n1549#2:105\n1620#2,2:106\n1622#2:112\n27#3,4:108\n*S KotlinDebug\n*F\n+ 1 EditWidgetMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/edit/EditWidgetMcuWidgetEncoder\n*L\n44#1:105\n44#1:106,2\n44#1:112\n47#1:108,4\n*E\n"})
/* loaded from: classes8.dex */
public final class ys6 extends pb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.EDIT_WIDGET);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @NotNull
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        lkb lkbVar = new lkb(null, null, 0, 0, 0, 31, null);
        lkbVar.b(widget, context);
        return lkbVar;
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonElement jsonElement = (JsonElement) widget.get("group");
        if (jsonElement == null) {
            return CollectionsKt.emptyList();
        }
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArray != null && !jsonArray.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
            for (JsonElement jsonElement2 : jsonArray) {
                JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject == null) {
                    jsonObject = new JsonObject(MapsKt.emptyMap());
                }
                JsonObject jsonObject2 = jsonObject;
                int iL = context.l();
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(WatchFaceWidgetType.EDIT_WIDGET.getValue())));
                jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(this.t(jsonObject2, "mCoordinates", 0))));
                jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(this.t(jsonObject2, "mCoordinates", 1))));
                jsonObjectBuilder.put("w", JsonElementKt.JsonPrimitive(Integer.valueOf(this.t(jsonObject2, "mSizes", 0))));
                jsonObjectBuilder.put(CmcdData.STREAMING_FORMAT_HLS, JsonElementKt.JsonPrimitive(Integer.valueOf(this.t(jsonObject2, "mSizes", 1))));
                jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(iL)));
                ys6 ys6Var = this;
                jsonObjectBuilder.put("widget_id", JsonElementKt.JsonPrimitive(String.valueOf(db1.h(ys6Var, jsonObject2, "mId", 0, 2, null))));
                jsonObjectBuilder.put("alpha", JsonElementKt.JsonPrimitive((Number) 0));
                int iL2 = ys6Var.l(ys6Var.i(jsonObject2, "mFixedColor"), context);
                jsonObjectBuilder.put("color", JsonElementKt.JsonPrimitive((Number) 0));
                jsonObjectBuilder.put("edit_widget_mProviderMode", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(ys6Var, jsonObject2, "mProviderMode", 0, 2, null))));
                jsonObjectBuilder.put("edit_widget_mProviderId", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(ys6Var, jsonObject2, "mProviderId", 0, 2, null))));
                jsonObjectBuilder.put("edit_widget_font_size", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(ys6Var, jsonObject2, "mFontSize", 0, 2, null))));
                jsonObjectBuilder.put("edit_widget_icon_size", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(ys6Var, jsonObject2, "mIconSize", 0, 2, null))));
                jsonObjectBuilder.put("edit_widget_space_size", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(ys6Var, jsonObject2, "mSeparate", 0, 2, null))));
                if (iL2 != 0) {
                    jsonObjectBuilder.put("edit_widget_bg", JsonElementKt.JsonPrimitive(Integer.valueOf(iL2)));
                    jsonObjectBuilder.put("edit_widget_text_color", JsonElementKt.JsonPrimitive(Integer.valueOf(iL2)));
                }
                arrayList.add(jsonObjectBuilder.build());
                this = ys6Var;
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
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

    public final int t(JsonObject obj, String arrayKey, int index) {
        Object obj2 = obj.get((Object) arrayKey);
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray == null || index >= jsonArray.size()) {
            return 0;
        }
        JsonElement jsonElement = jsonArray.get(index);
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return 0;
        }
        Integer intOrNull = StringsKt.toIntOrNull(jsonPrimitive.getContent());
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        Integer intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive);
        if (intOrNull2 != null) {
            return intOrNull2.intValue();
        }
        return 0;
    }
}
