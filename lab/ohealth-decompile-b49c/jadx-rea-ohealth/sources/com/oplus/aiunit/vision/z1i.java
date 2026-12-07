package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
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
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/z1i;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSequenceFrameMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SequenceFrameMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/image/SequenceFrameMcuWidgetEncoder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1549#2:98\n1620#2,3:99\n1855#2,2:102\n27#3,4:104\n1#4:108\n*S KotlinDebug\n*F\n+ 1 SequenceFrameMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/image/SequenceFrameMcuWidgetEncoder\n*L\n48#1:98\n48#1:99,3\n54#1:102,2\n61#1:104,4\n*E\n"})
/* loaded from: classes8.dex */
public final class z1i extends pb1 {

    @NotNull
    public static final ud7 d = new ud7("SequenceFrameMcuWidgetEncoder", "toMcuBase", null, 4, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.SEQUENCE_FRAME);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @Nullable
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = widget.get("img_path_arr");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null || jsonArray.isEmpty()) {
            ud7.d(d, "img_path_arr 为空，跳过 widget", null, 2, null);
            return null;
        }
        ukb ukbVar = new ukb(null, null, null, 0, 0, 0, 0, 0, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        ukbVar.f(widget, context);
        return ukbVar;
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        int iL = context.l();
        JsonArray jsonArrayP = p((JsonElement) widget.get("src"));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArrayP, 10));
        Iterator<JsonElement> it = jsonArrayP.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.getJsonPrimitive(it.next()).getContent());
        }
        f1a f1aVar = f1a.a;
        f1aVar.d(arrayList);
        String str = (String) CollectionsKt.firstOrNull((List) arrayList);
        if (str == null) {
            str = "";
        }
        int iE = f1aVar.e(str, context.getDeviceProfile());
        Iterator<JsonElement> it2 = jsonArrayP.iterator();
        while (it2.hasNext()) {
            g3a.j(context.getImagePool(), JsonElementKt.getJsonPrimitive(it2.next()).getContent(), iE, context, 0, 8, null);
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        o(jsonObjectBuilder, widget, iL, ManifestWidgetType.SEQUENCE_FRAME);
        jsonObjectBuilder.put("img_format", JsonElementKt.JsonPrimitive(Integer.valueOf(iE)));
        jsonObjectBuilder.put("img_path_arr", jsonArrayP);
        jsonObjectBuilder.put("loop", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.d(this, widget, "isLoop", false, 2, null) ? 10 : 0)));
        jsonObjectBuilder.put("interval", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "duration", 0, 2, null))));
        jsonObjectBuilder.put("delay", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "delay", 0, 2, null))));
        jsonObjectBuilder.put("tag_click", JsonElementKt.JsonPrimitive((Number) 1));
        jsonObjectBuilder.put("tag_wf_enter", JsonElementKt.JsonPrimitive((Number) 1));
        jsonObjectBuilder.put("align", JsonElementKt.JsonPrimitive((Number) 21));
        jsonObjectBuilder.put("alian_obj", JsonElementKt.JsonPrimitive((Number) 255));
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
