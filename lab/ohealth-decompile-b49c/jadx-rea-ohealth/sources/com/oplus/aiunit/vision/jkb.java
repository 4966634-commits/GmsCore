package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\"\b\u0000\u0018\u0000 E2\u00020\u0001:\u0002\u0019'BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u00020\u0004*\u00020\u00102\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010.\u001a\u0004\b6\u00100\"\u0004\b7\u00102R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010.\u001a\u0004\b8\u00100\"\u0004\b9\u00102R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/oplus/aiunit/vision/jkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "", "num", "jumpId", "mode", "jumpArgument", "", "arsv", "", "Lcom/oplus/aiunit/vision/jkb$b;", "infoList", "<init>", "(Lcom/oplus/aiunit/vision/vq8;IIII[BLjava/util/List;)V", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "d", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lkotlinx/serialization/json/JsonArray;", "imgPathArr", "imgFormat", "e", "(Lkotlinx/serialization/json/JsonArray;Lcom/oplus/aiunit/vision/ix6;I)Ljava/util/List;", "Lkotlinx/serialization/json/JsonPrimitive;", "value", "f", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "", "key", "default", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "I", "getNum", "()I", "setNum", "(I)V", "c", "getJumpId", "setJumpId", "getMode", "setMode", "getJumpArgument", "setJumpArgument", "[B", "getArsv", "()[B", "setArsv", "([B)V", "g", "Ljava/util/List;", "getInfoList", "()Ljava/util/List;", "setInfoList", "(Ljava/util/List;)V", CmcdData.STREAMING_FORMAT_HLS, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetCustomPicSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetCustomPicSelect.kt\ncom/heytap/facekit/mcuWidget/McuWidgetCustomPicSelect\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n13586#2,2:214\n1855#3,2:216\n1549#3:218\n1620#3,2:219\n1622#3:222\n1#4:221\n*S KotlinDebug\n*F\n+ 1 McuWidgetCustomPicSelect.kt\ncom/heytap/facekit/mcuWidget/McuWidgetCustomPicSelect\n*L\n113#1:214,2\n115#1:216,2\n135#1:218\n135#1:219,2\n135#1:222\n*E\n"})
/* loaded from: classes8.dex */
public final class jkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType i = WatchFaceWidgetType.CUSTOM_SELECT_PIC;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    public int num;

    /* renamed from: c, reason: from kotlin metadata */
    public int jumpId;

    /* renamed from: d, reason: from kotlin metadata */
    public int mode;

    /* renamed from: e, reason: from kotlin metadata */
    public int jumpArgument;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public byte[] arsv;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<CustomPicInfo> infoList;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/jkb$b;", "", "", "x", "y", "picIdx", "endValue", "<init>", "(IIII)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getX", "b", "getY", "c", "getPicIdx", "d", "getEndValue", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.jkb$b, reason: from toString */
    public static final /* data */ class CustomPicInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int picIdx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int endValue;

        public CustomPicInfo() {
            this(0, 0, 0, 0, 15, null);
        }

        public final void a(@NotNull alb writer) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            writer.h(this.x);
            writer.h(this.y);
            writer.f(this.picIdx);
            writer.f(this.endValue);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomPicInfo)) {
                return false;
            }
            CustomPicInfo customPicInfo = (CustomPicInfo) other;
            return this.x == customPicInfo.x && this.y == customPicInfo.y && this.picIdx == customPicInfo.picIdx && this.endValue == customPicInfo.endValue;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.picIdx)) * 31) + Integer.hashCode(this.endValue);
        }

        @NotNull
        public String toString() {
            return "CustomPicInfo(x=" + this.x + ", y=" + this.y + ", picIdx=" + this.picIdx + ", endValue=" + this.endValue + ")";
        }

        public CustomPicInfo(int i, int i2, int i3, int i4) {
            this.x = i;
            this.y = i2;
            this.picIdx = i3;
            this.endValue = i4;
        }

        public /* synthetic */ CustomPicInfo(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
        }
    }

    public jkb(@NotNull Header header, int i2, int i3, int i4, int i5, @NotNull byte[] arsv, @NotNull List<CustomPicInfo> infoList) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(arsv, "arsv");
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        this.header = header;
        this.num = i2;
        this.jumpId = i3;
        this.mode = i4;
        this.jumpArgument = i5;
        this.arsv = arsv;
        this.infoList = infoList;
    }

    public static /* synthetic */ int c(jkb jkbVar, JsonObject jsonObject, String str, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return jkbVar.b(jsonObject, str, i2);
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        byte[] bArr = this.arsv;
        if (bArr.length != 32) {
            throw new IllegalStateException(("McuWidgetCustomPicSelect arsv size mismatch, expect=32 actual=" + bArr.length).toString());
        }
        if (this.num != this.infoList.size()) {
            throw new IllegalStateException(("McuWidgetCustomPicSelect num mismatch, num=" + this.num + " infoSize=" + this.infoList.size()).toString());
        }
        int i2 = this.num;
        if (1 > i2 || i2 >= 256) {
            throw new IllegalStateException(("McuWidgetCustomPicSelect num out of range, expect 1..255 actual=" + i2).toString());
        }
        this.header.b(writer);
        writer.c(this.num);
        writer.g(3);
        writer.f(this.jumpId);
        writer.c(this.mode);
        writer.c(this.jumpArgument);
        for (byte b : this.arsv) {
            writer.c(b);
        }
        writer.g(2);
        Iterator<T> it = this.infoList.iterator();
        while (it.hasNext()) {
            ((CustomPicInfo) it.next()).a(writer);
        }
    }

    public final int b(JsonObject jsonObject, String str, int i2) {
        return eb1.f(jsonObject, str, i2);
    }

    public void d(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = jsonObject.get("id");
        int iF = f(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        Object obj2 = jsonObject.get("img_path_arr");
        List<CustomPicInfo> listE = e(obj2 instanceof JsonArray ? (JsonArray) obj2 : null, context, c(this, jsonObject, "img_format", 0, 2, null));
        int size = listE.size();
        int iB = b(jsonObject, "jump_support", 0);
        this.header = new Header(b(jsonObject, "widget_type", i.getValue()), b(jsonObject, "type", 0), 0, (size * 12) + 68, iF, 0, b(jsonObject, "color_id", 0), 0, 0);
        if (iB == 0) {
            this.jumpId = 0;
            this.mode = 0;
            this.jumpArgument = 0;
        } else {
            this.jumpId = b(jsonObject, "small_app_id", 0);
            this.mode = b(jsonObject, "jump_mode", 0);
            this.jumpArgument = 0;
        }
        this.num = size;
        this.arsv = new byte[32];
        this.infoList = listE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<CustomPicInfo> e(JsonArray imgPathArr, EncodingContext context, int imgFormat) {
        String content;
        if (imgPathArr == null || imgPathArr.isEmpty()) {
            return CollectionsKt.listOf(new CustomPicInfo(0, 0, 0, 0, 15, null));
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(imgPathArr, 10));
        Iterator<JsonElement> it = imgPathArr.iterator();
        while (it.hasNext()) {
            JsonObject jsonObject = JsonElementKt.getJsonObject(it.next());
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "img_select");
            if (jsonElement != null) {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                if (content == null) {
                    content = "";
                }
            }
            arrayList.add(new CustomPicInfo(c(this, jsonObject, "x", 0, 2, null), c(this, jsonObject, "y", 0, 2, null), g3a.e(context.getImagePool(), content, imgFormat, context.getEncodingMode(), 0, 8, null), c(this, jsonObject, "end_value", 0, 2, null)));
        }
        return arrayList;
    }

    public final int f(JsonPrimitive value) {
        if (value == null) {
            return 0;
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(value);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        Integer intOrNull2 = StringsKt.toIntOrNull(value.getContent());
        if (intOrNull2 != null) {
            return intOrNull2.intValue();
        }
        return 0;
    }

    public /* synthetic */ jkb(Header header, int i2, int i3, int i4, int i5, byte[] bArr, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new Header(i.getValue(), 0, 0, 80, 0, 0, 0, 0, 0, 502, null) : header, (i6 & 2) != 0 ? 1 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) == 0 ? i5 : 0, (i6 & 32) != 0 ? new byte[32] : bArr, (i6 & 64) != 0 ? CollectionsKt.listOf(new CustomPicInfo(0, 0, 0, 0, 15, null)) : list);
    }
}
