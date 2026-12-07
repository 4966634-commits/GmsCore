package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJO\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/ja3;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "", "imgPath", "srcPath", "", "type", "id", "centerX", "centerY", "imgFormat", "t", "(Ljava/lang/String;Ljava/lang/String;IIIIILcom/oplus/aiunit/vision/ix6;)Lkotlinx/serialization/json/JsonObject;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "Lcom/oplus/aiunit/vision/o3a;", "c", "Lcom/oplus/aiunit/vision/o3a;", "imageSizeReader", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClockMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClockMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/clock/ClockMcuWidgetEncoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,168:1\n1#2:169\n27#3,4:170\n*S KotlinDebug\n*F\n+ 1 ClockMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/clock/ClockMcuWidgetEncoder\n*L\n138#1:170,4\n*E\n"})
/* loaded from: classes8.dex */
public final class ja3 extends pb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.CLOCK);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final o3a imageSizeReader = new o3a();

    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @Nullable
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        xkb xkbVar = new xkb(null, null, null, 0, 0, 0, 0, 0, 255, null);
        xkbVar.d(widget, context);
        return xkbVar;
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        int iH = db1.h(this, widget, "center_x", 0, 2, null);
        int iH2 = db1.h(this, widget, "center_y", 0, 2, null);
        ArrayList arrayList = new ArrayList();
        String strI = i(widget, "hourSrc");
        if (strI == null) {
            strI = "";
        }
        String strI2 = i(widget, "minuteSrc");
        String str = strI2 == null ? "" : strI2;
        String strI3 = i(widget, "secondSrc");
        if (strI3 == null) {
            strI3 = "";
        }
        String strQ = q(strI);
        int value = WatchFaceAttributeType.HOUR.getValue();
        int iL = context.l();
        f1a f1aVar = f1a.a;
        arrayList.add(t(strQ, strI, value, iL, iH, iH2, f1aVar.e(q(strI), context.getDeviceProfile()), context));
        arrayList.add(t(q(str), str, WatchFaceAttributeType.MINUTE_INDEX.getValue(), context.l(), iH, iH2, f1aVar.e(q(str), context.getDeviceProfile()), context));
        if (!StringsKt.isBlank(strI3)) {
            arrayList.add(t(q(strI3), strI3, WatchFaceAttributeType.SECOND.getValue(), context.l(), iH, iH2, f1aVar.e(q(strI3), context.getDeviceProfile()), context));
        }
        return arrayList;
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

    public final JsonObject t(String imgPath, String srcPath, int type, int id, int centerX, int centerY, int imgFormat, EncodingContext context) {
        g3a.j(context.getImagePool(), imgPath, imgFormat, context, 0, 8, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        ImageSize imageSizeA = this.imageSizeReader.a(r0h.a.e(context.getPackageResourceRoot(), srcPath));
        int width = imageSizeA != null ? imageSizeA.getWidth() / 2 : 0;
        int height = imageSizeA != null ? imageSizeA.getHeight() / 2 : 0;
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(ManifestWidgetType.CLOCK.getWidgetType().getValue())));
        jsonObjectBuilder.put("widget_id", JsonElementKt.JsonPrimitive(""));
        jsonObjectBuilder.put("align", JsonElementKt.JsonPrimitive((Number) 21));
        jsonObjectBuilder.put("alian_obj", JsonElementKt.JsonPrimitive((Number) 255));
        jsonObjectBuilder.put("start_angle", JsonElementKt.JsonPrimitive((Number) 0));
        jsonObjectBuilder.put("end_angle", JsonElementKt.JsonPrimitive(Integer.valueOf(LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE)));
        jsonObjectBuilder.put("img_format", JsonElementKt.JsonPrimitive(Integer.valueOf(imgFormat)));
        jsonObjectBuilder.put("img_path", JsonElementKt.JsonPrimitive(imgPath));
        jsonObjectBuilder.put("type", JsonElementKt.JsonPrimitive(Integer.valueOf(type)));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(centerX - width)));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(centerY - height)));
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(id)));
        jsonObjectBuilder.put("rx", JsonElementKt.JsonPrimitive(Integer.valueOf(width)));
        jsonObjectBuilder.put("ry", JsonElementKt.JsonPrimitive(Integer.valueOf(height)));
        return jsonObjectBuilder.build();
    }
}
