package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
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
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/apo;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVjaAnimationMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VjaAnimationMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/image/VjaAnimationMcuWidgetEncoder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n27#2,4:129\n1#3:133\n*S KotlinDebug\n*F\n+ 1 VjaAnimationMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/image/VjaAnimationMcuWidgetEncoder\n*L\n47#1:129,4\n*E\n"})
/* loaded from: classes8.dex */
public final class apo extends pb1 {

    @NotNull
    public static final ud7 d = new ud7("VjaAnimationEncoder", "toMcuBase", null, 4, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.VJA_ANIMATION);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @Nullable
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!cpp.INSTANCE.a(g(widget, "bound_type", 0))) {
            String strI = i(widget, "frame_folder");
            String string = strI != null ? StringsKt.trim((CharSequence) strI).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                ud7.d(d, "frame_folder 为空，跳过 widget: frame=\"" + string + "\"", null, 2, null);
                return null;
            }
        }
        try {
            zkb zkbVar = new zkb(null, null, null, 0, 0, 0, 0, 0, 0, null, null, 2047, null);
            zkbVar.h(widget, context);
            return zkbVar;
        } catch (IllegalStateException e) {
            ud7.d(d, "McuWidgetVjaAnimation.load 失败: " + e.getMessage(), null, 2, null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        int iL = context.l();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        o(jsonObjectBuilder, widget, iL, ManifestWidgetType.VJA_ANIMATION);
        jsonObjectBuilder.put("fps", JsonElementKt.JsonPrimitive(Integer.valueOf(g(widget, "fps", 30))));
        jsonObjectBuilder.put("jpeg_quality", JsonElementKt.JsonPrimitive(Integer.valueOf(g(widget, "jpeg_quality", 85))));
        jsonObjectBuilder.put("loop", JsonElementKt.JsonPrimitive(Integer.valueOf(g(widget, "loop", 1))));
        jsonObjectBuilder.put("align", JsonElementKt.JsonPrimitive(Integer.valueOf(g(widget, "align", 21))));
        jsonObjectBuilder.put("alian_obj", JsonElementKt.JsonPrimitive(Integer.valueOf(g(widget, "alian_obj", 0))));
        jsonObjectBuilder.put("tag_click", JsonElementKt.JsonPrimitive(Integer.valueOf(c(widget, "tag_click", true) ? 1 : 0)));
        jsonObjectBuilder.put("tag_wf_enter", JsonElementKt.JsonPrimitive(Integer.valueOf(c(widget, "tag_wf_enter", true) ? 1 : 0)));
        String strI = i(widget, "frame_folder");
        if (strI == null) {
            strI = "";
        }
        jsonObjectBuilder.put("frame_folder", JsonElementKt.JsonPrimitive(strI));
        jsonObjectBuilder.put("bound_type", JsonElementKt.JsonPrimitive(Integer.valueOf(g(widget, "bound_type", 0))));
        String strI2 = i(widget, "health_root");
        if (strI2 == null) {
            strI2 = "";
        }
        jsonObjectBuilder.put("health_root", JsonElementKt.JsonPrimitive(strI2));
        String strI3 = i(widget, "health_end_values");
        jsonObjectBuilder.put("health_end_values", JsonElementKt.JsonPrimitive(strI3 != null ? strI3 : ""));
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
