package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.AttributeTable;
import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.oplus.aiunit.vision.mkb;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\r\u001a\u00020\f*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001eH\u0004¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\f*\u00020\u00052\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\bH\u0004¢\u0006\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8 X \u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/pb1;", "Lcom/oplus/aiunit/vision/db1;", "Lcom/oplus/aiunit/vision/mkb;", "<init>", "()V", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlinx/serialization/json/JsonObject;", "widget", "", "index", "Lcom/heytap/facekit/converter/type/ManifestWidgetType;", "manifestWidgetType", "", "o", "(Lkotlinx/serialization/json/JsonObjectBuilder;Lkotlinx/serialization/json/JsonObject;ILcom/heytap/facekit/converter/type/ManifestWidgetType;)V", "", "src", "q", "(Ljava/lang/String;)Ljava/lang/String;", "value", "Lcom/oplus/aiunit/vision/ix6;", "context", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/ix6;)I", "color", "k", "(Ljava/lang/String;)I", "Lcom/oplus/aiunit/vision/c0h;", "r", "(Lkotlinx/serialization/json/JsonObject;)Lcom/oplus/aiunit/vision/c0h;", "Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonArray;", TtmlNode.TAG_P, "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonArray;", "Lcom/oplus/aiunit/vision/pb1$a;", CmcdData.STREAMING_FORMAT_SS, "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Lcom/oplus/aiunit/vision/pb1$a;", "rawPath", "imgFormat", "n", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;I)V", "Lcom/heytap/facekit/converter/type/AttributeTable;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/facekit/converter/type/AttributeTable;", "attributeTable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseMcuWidgetEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/BaseMcuWidgetEncoder\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n50#2,3:170\n53#2:175\n50#2,4:176\n1855#3,2:173\n*S KotlinDebug\n*F\n+ 1 BaseMcuWidgetEncoder.kt\ncom/heytap/facekit/converter/mcuJsonEncoder/BaseMcuWidgetEncoder\n*L\n117#1:170,3\n117#1:175\n123#1:176,4\n118#1:173,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class pb1 extends db1 implements mkb {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0084\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/pb1$a;", "", "", "index", "Lcom/oplus/aiunit/vision/c0h;", "attributeType", "imgFormat", "", "rawPath", "<init>", "(ILcom/oplus/aiunit/vision/c0h;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Lcom/oplus/aiunit/vision/c0h;", "()Lcom/oplus/aiunit/vision/c0h;", "d", "Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pb1$a, reason: from toString */
    public static final /* data */ class ImageEncodeParams {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final ResolvedAttribute attributeType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int imgFormat;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String rawPath;

        public ImageEncodeParams(int i, @Nullable ResolvedAttribute resolvedAttribute, int i2, @NotNull String rawPath) {
            Intrinsics.checkNotNullParameter(rawPath, "rawPath");
            this.index = i;
            this.attributeType = resolvedAttribute;
            this.imgFormat = i2;
            this.rawPath = rawPath;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final ResolvedAttribute getAttributeType() {
            return this.attributeType;
        }

        /* renamed from: b, reason: from getter */
        public final int getImgFormat() {
            return this.imgFormat;
        }

        /* renamed from: c, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getRawPath() {
            return this.rawPath;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageEncodeParams)) {
                return false;
            }
            ImageEncodeParams imageEncodeParams = (ImageEncodeParams) other;
            return this.index == imageEncodeParams.index && Intrinsics.areEqual(this.attributeType, imageEncodeParams.attributeType) && this.imgFormat == imageEncodeParams.imgFormat && Intrinsics.areEqual(this.rawPath, imageEncodeParams.rawPath);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.index) * 31;
            ResolvedAttribute resolvedAttribute = this.attributeType;
            return ((((iHashCode + (resolvedAttribute == null ? 0 : resolvedAttribute.hashCode())) * 31) + Integer.hashCode(this.imgFormat)) * 31) + this.rawPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageEncodeParams(index=" + this.index + ", attributeType=" + this.attributeType + ", imgFormat=" + this.imgFormat + ", rawPath=" + this.rawPath + ")";
        }
    }

    @Nullable
    public at9 a(@NotNull JsonObject jsonObject, @NotNull EncodingContext encodingContext) {
        return mkb.a.a(this, jsonObject, encodingContext);
    }

    public final int k(@NotNull String color) {
        Integer intOrNull;
        int iIntValue;
        Intrinsics.checkNotNullParameter(color, "color");
        String string = StringsKt.trim((CharSequence) StringsKt.removePrefix(color, (CharSequence) "@")).toString();
        if (string.length() == 0 || (intOrNull = StringsKt.toIntOrNull(string)) == null || (iIntValue = intOrNull.intValue()) < 0) {
            return 0;
        }
        return iIntValue + 4;
    }

    public final int l(@Nullable String value, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return nr5.b(value, context.getDeviceProfile());
    }

    @NotNull
    public abstract AttributeTable m();

    public final void n(@NotNull JsonObjectBuilder jsonObjectBuilder, @NotNull String rawPath, int i) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        Intrinsics.checkNotNullParameter(rawPath, "rawPath");
        jsonObjectBuilder.put("img_path", JsonElementKt.JsonPrimitive(rawPath));
        jsonObjectBuilder.put("img_format", JsonElementKt.JsonPrimitive(Integer.valueOf(i)));
    }

    public final void o(@NotNull JsonObjectBuilder jsonObjectBuilder, @NotNull JsonObject widget, int i, @NotNull ManifestWidgetType manifestWidgetType) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(manifestWidgetType, "manifestWidgetType");
        jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(String.valueOf(i)));
        jsonObjectBuilder.put("widget_type", JsonElementKt.JsonPrimitive(Integer.valueOf(manifestWidgetType.getWidgetType().getValue())));
        jsonObjectBuilder.put("x", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "x", 0, 2, null))));
        jsonObjectBuilder.put("y", JsonElementKt.JsonPrimitive(Integer.valueOf(db1.h(this, widget, "y", 0, 2, null))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final JsonArray p(@Nullable JsonElement src) {
        if (!(src instanceof JsonArray)) {
            if (!(src instanceof JsonPrimitive)) {
                return new JsonArray(CollectionsKt.emptyList());
            }
            JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
            jsonArrayBuilder.add(JsonElementKt.JsonPrimitive(q(((JsonPrimitive) src).getContent())));
            return jsonArrayBuilder.build();
        }
        JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
        for (JsonElement jsonElement : (Iterable) src) {
            String content = null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null) {
                content = jsonPrimitive.getContent();
            }
            jsonArrayBuilder2.add(JsonElementKt.JsonPrimitive(q(content)));
        }
        return jsonArrayBuilder2.build();
    }

    @NotNull
    public final String q(@Nullable String src) {
        return (src == null || StringsKt.isBlank(src)) ? "" : StringsKt.trim((CharSequence) src).toString();
    }

    @Nullable
    public final ResolvedAttribute r(@NotNull JsonObject widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        String strI = i(widget, "type");
        if (strI == null || StringsKt.isBlank(strI)) {
            return null;
        }
        return bto.a.b(gc4.a(strI), m());
    }

    @NotNull
    public final ImageEncodeParams s(@NotNull JsonObject widget, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        String strQ = q(i(widget, "src"));
        return new ImageEncodeParams(context.l(), r(widget), f1a.a.e(strQ, context.getDeviceProfile()), strQ);
    }
}
