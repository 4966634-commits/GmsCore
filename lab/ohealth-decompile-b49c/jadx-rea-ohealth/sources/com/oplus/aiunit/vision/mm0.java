package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\u00020\"8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/mm0;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "", "type", "", "u", "(Ljava/lang/String;)Z", "", "index", "language", "t", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;ILjava/lang/String;)Lkotlinx/serialization/json/JsonObject;", "alignStr", "startAngle", "endAngle", "Lkotlin/Pair;", "v", "(Ljava/lang/String;II)Lkotlin/Pair;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArcTextMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcTextMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/ArcTextMcuWidgetEncoder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,157:1\n27#2,4:158\n*S KotlinDebug\n*F\n+ 1 ArcTextMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/ArcTextMcuWidgetEncoder\n*L\n70#1:158,4\n*E\n"})
/* loaded from: classes8.dex */
public final class mm0 extends pb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.ARC_TEXT);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        String strI = i(widget, "attType");
        if (strI == null) {
            strI = i(widget, "type");
        }
        return u(strI) ? CollectionsKt.listOf((Object[]) new JsonObject[]{t(widget, context, context.l(), "0x16"), t(widget, context, context.l(), "0xFFFFFFE9")}) : CollectionsKt.listOf(t(widget, context, context.l(), "0xFFFFFFFF"));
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

    public final JsonObject t(JsonObject widget, EncodingContext context, int index, String language) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(ManifestWidgetType.ARC_TEXT.getWidgetType().getValue())));
        jsonObjectBuilder.put("mode", JsonElementKt.JsonPrimitive("全模式"));
        jsonObjectBuilder.put("language", JsonElementKt.JsonPrimitive(language));
        String strI = i(widget, "color");
        if (strI == null) {
            strI = "";
        }
        if (StringsKt.startsWith$default(strI, "#", false, 2, (Object) null)) {
            jsonObjectBuilder.put("color", JsonElementKt.JsonPrimitive(Integer.valueOf(l(strI, context))));
            jsonObjectBuilder.put("color_id", JsonElementKt.JsonPrimitive((Number) 0));
        } else {
            jsonObjectBuilder.put("color", JsonElementKt.JsonPrimitive((Number) (-1)));
            jsonObjectBuilder.put("color_id", JsonElementKt.JsonPrimitive(Integer.valueOf(k(strI))));
        }
        String strI2 = i(widget, FontOption.TYPE_FONT);
        String str = strI2 == null ? "" : strI2;
        int iH = db1.h(this, widget, "textSize", 0, 2, null);
        if (str.length() > 0 && iH > 0) {
            jsonObjectBuilder.put("font_type_obj", JsonElementKt.JsonPrimitive(Integer.valueOf(context.getFontPool().b(context.getEncodingMode(), str, iH))));
        }
        jsonObjectBuilder.put("baseLine", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "baseLine", 0, 2, null))));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "x", 0, 2, null))));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "y", 0, 2, null))));
        jsonObjectBuilder.put("r", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "radius", 0, 2, null))));
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(index)));
        int iH2 = db1.h(this, widget, "startAngle", 0, 2, null) * 10;
        int iH3 = db1.h(this, widget, "endAngle", 0, 2, null) * 10;
        String strI3 = i(widget, "align");
        Pair<Integer, Integer> pairV = v(strI3 != null ? strI3 : "", iH2, iH3);
        int iIntValue = pairV.component1().intValue();
        int iIntValue2 = pairV.component2().intValue();
        jsonObjectBuilder.put("align", JsonElementKt.JsonPrimitive(Integer.valueOf(iIntValue)));
        if (iH2 > iH3) {
            jsonObjectBuilder.put("clock_dir", JsonElementKt.JsonPrimitive((Number) 1));
            jsonObjectBuilder.put("angle", JsonElementKt.JsonPrimitive(Integer.valueOf(iIntValue2 - 20)));
        } else {
            jsonObjectBuilder.put("clock_dir", JsonElementKt.JsonPrimitive((Number) 0));
            jsonObjectBuilder.put("angle", JsonElementKt.JsonPrimitive(Integer.valueOf(iIntValue2 + 80)));
        }
        return jsonObjectBuilder.build();
    }

    public final boolean u(String type) {
        return Intrinsics.areEqual(type, "DATE_WEEK_0") || Intrinsics.areEqual(type, "DATE_WEEK_1") || Intrinsics.areEqual(type, "DATE_WEEK_2");
    }

    public final Pair<Integer, Integer> v(String alignStr, int startAngle, int endAngle) {
        String upperCase = alignStr.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        int iHashCode = upperCase.hashCode();
        if (iHashCode != 2332679) {
            if (iHashCode != 77974012) {
                if (iHashCode == 1984282709 && upperCase.equals(FontOption.ALIGN_CENTER)) {
                    return new Pair<>(2, Integer.valueOf((startAngle + endAngle) / 2));
                }
            } else if (upperCase.equals(FontOption.ALIGN_RIGHT)) {
                return new Pair<>(3, Integer.valueOf(endAngle));
            }
        } else if (upperCase.equals(FontOption.ALIGN_LEFT)) {
            return new Pair<>(1, Integer.valueOf(startAngle));
        }
        return new Pair<>(21, 0);
    }
}
