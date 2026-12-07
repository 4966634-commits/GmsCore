package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.motion.widget.Key;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.mcuJsonEncoder.text.GroupTextRuleResolver;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u0015*\u00020\u001e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u0015*\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/ak8;", "Lcom/oplus/aiunit/vision/db1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "index", "", "language", "groupType", "colorInt", "colorId", "n", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;ILjava/lang/String;Ljava/lang/String;II)Lkotlinx/serialization/json/JsonObject;", "", "Lcom/oplus/aiunit/vision/xj8;", "slots", "fontName", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;Ljava/util/List;Ljava/lang/String;)V", TtmlNode.TAG_P, "(Lkotlinx/serialization/json/JsonObject;)Ljava/lang/String;", "r", "align", "o", "(Ljava/lang/String;)I", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", CmcdData.STREAM_TYPE_LIVE, "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/util/List;)V", "q", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/lang/String;", "k", "(Lkotlinx/serialization/json/JsonObjectBuilder;Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGroupTextEncodingSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupTextEncodingSupport.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/GroupTextEncodingSupport\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n27#2,4:201\n378#3,7:205\n1#4:212\n*S KotlinDebug\n*F\n+ 1 GroupTextEncodingSupport.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/GroupTextEncodingSupport\n*L\n54#1:201,4\n106#1:205,7\n*E\n"})
/* loaded from: classes8.dex */
public final class ak8 extends db1 {

    @NotNull
    public static final ak8 a = new ak8();

    public final void k(JsonObjectBuilder jsonObjectBuilder, JsonObject jsonObject, EncodingContext encodingContext) {
        String strI = i(jsonObject, FontOption.TYPE_FONT);
        if (strI == null) {
            strI = "";
        }
        int iH = db1.h(this, jsonObject, "textSize", 0, 2, null);
        if (strI.length() != 0 && iH > 0) {
            jsonObjectBuilder.put("font_type_obj", JsonElementKt.JsonPrimitive(Integer.valueOf(encodingContext.getFontPool().b(encodingContext.getEncodingMode(), strI, iH))));
        }
    }

    public final void l(@NotNull JsonObjectBuilder jsonObjectBuilder, @NotNull List<GroupSlot> slots) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        Intrinsics.checkNotNullParameter(slots, "slots");
        int i = 0;
        while (i < 4) {
            GroupSlot groupSlot = (i < 0 || i > CollectionsKt.getLastIndex(slots)) ? new GroupSlot(0, false, false, false, 0, 0, 0, 0, 0, 511, null) : slots.get(i);
            jsonObjectBuilder.put("group[" + i + "].group_type_combox", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getAtt())));
            int i2 = 2;
            jsonObjectBuilder.put("group[" + i + "].group_cont_checkbox0", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getCheckbox0En() ? 2 : 0)));
            jsonObjectBuilder.put("group[" + i + "].group_cont_text0", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getText0Id())));
            jsonObjectBuilder.put("group[" + i + "].group_cont_checkbox1", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getCheckbox1En() ? 2 : 0)));
            jsonObjectBuilder.put("group[" + i + "].group_cont_text1", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getText1Id())));
            String str = "group[" + i + "].group_cont_checkbox";
            if (!groupSlot.getCheckboxEn()) {
                i2 = 0;
            }
            jsonObjectBuilder.put(str, JsonElementKt.JsonPrimitive(Integer.valueOf(i2)));
            jsonObjectBuilder.put("group[" + i + "].group_cont_text", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getTextId())));
            jsonObjectBuilder.put("group[" + i + "].group_digit_en_combox", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getDigitEn())));
            jsonObjectBuilder.put("group[" + i + "].group_show_byte_combox", JsonElementKt.JsonPrimitive(Integer.valueOf(groupSlot.getShowByte())));
            i++;
        }
    }

    public final void m(@NotNull JsonObject widget, @NotNull EncodingContext context, @NotNull List<GroupSlot> slots, @NotNull String fontName) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slots, "slots");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        if (slots.isEmpty()) {
            return;
        }
        Object obj = widget.get("group");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return;
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) jsonArray);
        JsonObject jsonObject = objFirstOrNull instanceof JsonObject ? (JsonObject) objFirstOrNull : null;
        Object objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) jsonArray);
        JsonObject jsonObject2 = objLastOrNull instanceof JsonObject ? (JsonObject) objLastOrNull : null;
        String strI = jsonObject != null ? i(jsonObject, TypedValues.Custom.S_STRING) : null;
        if (strI == null) {
            strI = "";
        }
        if (strI.length() > 0) {
            slots.set(0, GroupSlot.b(slots.get(0), 0, false, true, false, 0, context.getStringPool().e(context.getEncodingMode(), ck8.j(strI), fontName), 0, 0, 0, 475, null));
        }
        String strI2 = jsonObject2 != null ? i(jsonObject2, TypedValues.Custom.S_STRING) : null;
        String str = strI2 != null ? strI2 : "";
        if (str.length() > 0) {
            ListIterator<GroupSlot> listIterator = slots.listIterator(slots.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else if (listIterator.previous().getAtt() != 0) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(iNextIndex, 0);
            slots.set(iCoerceAtLeast, GroupSlot.b(slots.get(iCoerceAtLeast), 0, false, false, true, 0, 0, context.getStringPool().e(context.getEncodingMode(), ck8.j(str), fontName), 0, 0, 439, null));
        }
    }

    @NotNull
    public final JsonObject n(@NotNull JsonObject widget, @NotNull EncodingContext context, int index, @NotNull String language, @Nullable String groupType, int colorInt, int colorId) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(language, "language");
        int iH = db1.h(this, widget, "x", 0, 2, null);
        int iH2 = db1.h(this, widget, "y", 0, 2, null);
        int iH3 = db1.h(this, widget, "w", 0, 2, null);
        int iH4 = db1.h(this, widget, CmcdData.STREAMING_FORMAT_HLS, 0, 2, null);
        int iO = o(i(widget, "align"));
        String strQ = q(widget, context);
        List<GroupSlot> mutableList = CollectionsKt.toMutableList((Collection) GroupTextRuleResolver.a.s(groupType == null ? "" : groupType, language, context.getStringPool(), context.getEncodingMode(), strQ));
        m(widget, context, mutableList, strQ);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(WatchFaceWidgetType.GROUP_TEXT.getValue())));
        jsonObjectBuilder.put("mode", JsonElementKt.JsonPrimitive("全模式"));
        jsonObjectBuilder.put("language", JsonElementKt.JsonPrimitive(language));
        jsonObjectBuilder.put("color", JsonElementKt.JsonPrimitive(Integer.valueOf(colorInt)));
        jsonObjectBuilder.put("color_id", JsonElementKt.JsonPrimitive(Integer.valueOf(colorId)));
        ak8 ak8Var = a;
        ak8Var.k(jsonObjectBuilder, widget, context);
        jsonObjectBuilder.put("font_space", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(ak8Var, widget, "letterspace", 0, 2, null))));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(iH)));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(iH2)));
        jsonObjectBuilder.put("w", JsonElementKt.JsonPrimitive(Integer.valueOf(iH3)));
        jsonObjectBuilder.put(CmcdData.STREAMING_FORMAT_HLS, JsonElementKt.JsonPrimitive(Integer.valueOf(iH4)));
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(index)));
        jsonObjectBuilder.put("align", JsonElementKt.JsonPrimitive(Integer.valueOf(iO)));
        jsonObjectBuilder.put("alian_obj", JsonElementKt.JsonPrimitive((Number) 255));
        jsonObjectBuilder.put("angle", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(ak8Var, widget, Key.ROTATION, 0, 2, null))));
        jsonObjectBuilder.put("canvas_flag", JsonElementKt.JsonPrimitive((Number) 0));
        ak8Var.l(jsonObjectBuilder, mutableList);
        return jsonObjectBuilder.build();
    }

    public final int o(@Nullable String align) {
        String upperCase;
        if (align != null) {
            upperCase = align.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        } else {
            upperCase = null;
        }
        if (upperCase == null) {
            return 21;
        }
        int iHashCode = upperCase.hashCode();
        return iHashCode != 2332679 ? iHashCode != 77974012 ? (iHashCode == 1984282709 && upperCase.equals(FontOption.ALIGN_CENTER)) ? 2 : 21 : !upperCase.equals(FontOption.ALIGN_RIGHT) ? 21 : 3 : !upperCase.equals(FontOption.ALIGN_LEFT) ? 21 : 1;
    }

    @Nullable
    public final String p(@NotNull JsonObject widget) {
        String strI;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Object obj = widget.get("group");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return null;
        }
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            JsonObject jsonObject = next instanceof JsonObject ? (JsonObject) next : null;
            if (jsonObject != null && (strI = i(jsonObject, "type")) != null && !StringsKt.isBlank(strI)) {
                return strI;
            }
        }
        return null;
    }

    public final String q(JsonObject widget, EncodingContext context) {
        String strI = i(widget, FontOption.TYPE_FONT);
        if (strI == null) {
            strI = "";
        }
        return "font_" + context.getFontPool().b(context.getEncodingMode(), strI, db1.h(this, widget, "textSize", 0, 2, null));
    }

    @Nullable
    public final String r(@NotNull JsonObject widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        String strP = p(widget);
        if (strP != null && !StringsKt.isBlank(strP)) {
            return strP;
        }
        String strI = i(widget, "type");
        if (strI == null || StringsKt.isBlank(strI)) {
            return null;
        }
        return strI;
    }
}
