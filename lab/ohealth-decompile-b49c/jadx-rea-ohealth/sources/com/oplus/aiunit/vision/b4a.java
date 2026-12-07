package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.mcuJsonEncoder.text.GroupTextRuleResolver;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00188\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/b4a;", "Lcom/oplus/aiunit/vision/pb1;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "widget", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "b", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/at9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/at9;", "", "index", "t", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;I)Lkotlinx/serialization/json/JsonObject;", "", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "Ljava/util/Set;", "getSupportedTypes", "()Ljava/util/Set;", "supportedTypes", "Lcom/heytap/facekit/converter/type/AttributeTable;", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageTextMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageTextMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/ImageTextMcuWidgetEncoder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,142:1\n1549#2:143\n1620#2,3:144\n1855#2,2:147\n1855#2,2:155\n27#3,3:149\n50#3,3:152\n53#3:157\n30#3:158\n*S KotlinDebug\n*F\n+ 1 ImageTextMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/text/ImageTextMcuWidgetEncoder\n*L\n65#1:143\n65#1:144,3\n77#1:147,2\n107#1:155,2\n85#1:149,3\n106#1:152,3\n106#1:157\n85#1:158\n*E\n"})
/* loaded from: classes8.dex */
public final class b4a extends pb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<ManifestWidgetType> supportedTypes = SetsKt.setOf(ManifestWidgetType.IMAGE_TEXT);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AttributeTable attributeTable = AttributeTable.NONE;

    @Override // com.oplus.aiunit.vision.pb1, com.oplus.aiunit.vision.mkb
    @NotNull
    public at9 a(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        pkb pkbVar = new pkb(null, null, null, null, 0, 0, null, null, 255, null);
        pkbVar.f(widget, context);
        return pkbVar;
    }

    @Override // com.oplus.aiunit.vision.mkb
    @NotNull
    public List<JsonObject> b(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt.listOf(t(widget, context, context.l()));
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

    /* JADX WARN: Removed duplicated region for block: B:39:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JsonObject t(JsonObject widget, EncodingContext context, int index) {
        int iK;
        int iL;
        String upperCase;
        String strJoinToString$default;
        Set<String> setKeySet;
        Collection<JsonElement> collectionValues;
        String content;
        String strI = i(widget, "color");
        if (strI == null) {
            strI = "";
        }
        int i = 0;
        List<String> listEmptyList = null;
        if (StringsKt.startsWith$default(strI, "#", false, 2, (Object) null)) {
            iL = l(strI, context);
            iK = 0;
        } else {
            iK = k(strI);
            iL = 0;
        }
        Object obj = widget.get("src");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject != null && (collectionValues = jsonObject.values()) != null) {
            Collection<JsonElement> collection = collectionValues;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            for (JsonElement jsonElement : collection) {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
                    content = "";
                }
                arrayList.add(q(content));
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        f1a f1aVar = f1a.a;
        f1aVar.d(listEmptyList);
        f1aVar.b(listEmptyList, "ImageText 烤色需要 alpha PNG");
        int imageFormatTintAlpha = context.getDeviceProfile().getImageFormatTintAlpha();
        List<String> list = listEmptyList;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            context.getImagePool().i((String) it.next(), imageFormatTintAlpha, context, iL);
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(WatchFaceWidgetType.GROUP_PIC.getValue())));
        jsonObjectBuilder.put("img_format", JsonElementKt.JsonPrimitive(Integer.valueOf(imageFormatTintAlpha)));
        jsonObjectBuilder.put("mode", JsonElementKt.JsonPrimitive("全模式"));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "x", 0, 2, null))));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "y", 0, 2, null))));
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(index)));
        String strI2 = i(widget, "align");
        if (strI2 != null) {
            upperCase = strI2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (upperCase == null) {
                upperCase = "";
            }
        }
        int iHashCode = upperCase.hashCode();
        if (iHashCode == 2332679) {
            upperCase.equals(FontOption.ALIGN_LEFT);
        } else if (iHashCode != 77974012) {
            if (iHashCode == 1984282709 && upperCase.equals(FontOption.ALIGN_CENTER)) {
                i = 1;
            }
        } else if (upperCase.equals(FontOption.ALIGN_RIGHT)) {
            i = 2;
        }
        jsonObjectBuilder.put("align", JsonElementKt.JsonPrimitive(Integer.valueOf(i)));
        jsonObjectBuilder.put("color_id", JsonElementKt.JsonPrimitive(Integer.valueOf(iK)));
        jsonObjectBuilder.put("tint_color", JsonElementKt.JsonPrimitive(Integer.valueOf(iL)));
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            jsonArrayBuilder.add(JsonElementKt.JsonPrimitive((String) it2.next()));
        }
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("img_path_arr", jsonArrayBuilder.build());
        if (jsonObject == null || (setKeySet = jsonObject.keySet()) == null || (strJoinToString$default = CollectionsKt.joinToString$default(setKeySet, "", null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        jsonObjectBuilder.put("widget_group_name", JsonElementKt.JsonPrimitive(strJoinToString$default));
        ak8 ak8Var = ak8.a;
        String strR = ak8Var.r(widget);
        ak8Var.l(jsonObjectBuilder, GroupTextRuleResolver.a.s(strR == null ? "" : strR, "0xFFFFFFFF", context.getStringPool(), context.getEncodingMode(), "font_0"));
        return jsonObjectBuilder.build();
    }
}
