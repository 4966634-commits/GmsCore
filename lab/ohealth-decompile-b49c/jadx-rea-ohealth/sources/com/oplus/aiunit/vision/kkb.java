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

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\b\u0000\u0018\u0000 K2\u00020\u0001:\u0002%\u001bBq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u0006*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u00106R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00102\u001a\u0004\b<\u00104\"\u0004\b=\u00106R\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00102\u001a\u0004\b\u000b\u00104\"\u0004\b?\u00106R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00102\u001a\u0004\b\f\u00104\"\u0004\bA\u00106R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010.\"\u0004\bD\u00100R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/oplus/aiunit/vision/kkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "", "picNum", "", "jumpId", "mode", "jumpArgument", "interval", "isLoopMode", "isTouchMode", "arsv", "", "Lcom/oplus/aiunit/vision/kkb$b;", "info", "<init>", "(Lcom/oplus/aiunit/vision/vq8;[BIIIIII[BLjava/util/List;)V", "Lkotlinx/serialization/json/JsonPrimitive;", "value", "e", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "Lkotlinx/serialization/json/JsonObject;", "", "key", "default", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "jsonObject", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "d", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "[B", "getPicNum", "()[B", "setPicNum", "([B)V", "c", "I", "getJumpId", "()I", "setJumpId", "(I)V", "getMode", "setMode", "getJumpArgument", "setJumpArgument", "f", "getInterval", "setInterval", "g", "setLoopMode", CmcdData.STREAMING_FORMAT_HLS, "setTouchMode", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getArsv", "setArsv", "j", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "setInfo", "(Ljava/util/List;)V", "k", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetDataLinkageStateFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetDataLinkageStateFrame.kt\ncom/heytap/facekit/mcuWidget/McuWidgetDataLinkageStateFrame\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1864#2,2:247\n1855#2,2:249\n1866#2:251\n1855#2,2:256\n13586#3,2:252\n13586#3,2:254\n1#4:258\n*S KotlinDebug\n*F\n+ 1 McuWidgetDataLinkageStateFrame.kt\ncom/heytap/facekit/mcuWidget/McuWidgetDataLinkageStateFrame\n*L\n80#1:247,2\n86#1:249,2\n80#1:251\n158#1:256,2\n148#1:252,2\n156#1:254,2\n*E\n"})
/* loaded from: classes8.dex */
public final class kkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType l = WatchFaceWidgetType.STATE_FRAME_ANIMATE;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public byte[] picNum;

    /* renamed from: c, reason: from kotlin metadata */
    public int jumpId;

    /* renamed from: d, reason: from kotlin metadata */
    public int mode;

    /* renamed from: e, reason: from kotlin metadata */
    public int jumpArgument;

    /* renamed from: f, reason: from kotlin metadata */
    public int interval;

    /* renamed from: g, reason: from kotlin metadata */
    public int isLoopMode;

    /* renamed from: h, reason: from kotlin metadata */
    public int isTouchMode;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public byte[] arsv;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<StateFrameInfo> info;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/kkb$b;", "", "", "x", "y", "picIdx", "endValue", "<init>", "(IIII)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getX", "b", "getY", "c", "getPicIdx", "d", "getEndValue", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.kkb$b, reason: from toString */
    public static final /* data */ class StateFrameInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int picIdx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int endValue;

        public StateFrameInfo() {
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
            if (!(other instanceof StateFrameInfo)) {
                return false;
            }
            StateFrameInfo stateFrameInfo = (StateFrameInfo) other;
            return this.x == stateFrameInfo.x && this.y == stateFrameInfo.y && this.picIdx == stateFrameInfo.picIdx && this.endValue == stateFrameInfo.endValue;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.picIdx)) * 31) + Integer.hashCode(this.endValue);
        }

        @NotNull
        public String toString() {
            return "StateFrameInfo(x=" + this.x + ", y=" + this.y + ", picIdx=" + this.picIdx + ", endValue=" + this.endValue + ")";
        }

        public StateFrameInfo(int i, int i2, int i3, int i4) {
            this.x = i;
            this.y = i2;
            this.picIdx = i3;
            this.endValue = i4;
        }

        public /* synthetic */ StateFrameInfo(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
        }
    }

    public kkb(@NotNull Header header, @NotNull byte[] picNum, int i, int i2, int i3, int i4, int i5, int i6, @NotNull byte[] arsv, @NotNull List<StateFrameInfo> info) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(picNum, "picNum");
        Intrinsics.checkNotNullParameter(arsv, "arsv");
        Intrinsics.checkNotNullParameter(info, "info");
        this.header = header;
        this.picNum = picNum;
        this.jumpId = i;
        this.mode = i2;
        this.jumpArgument = i3;
        this.interval = i4;
        this.isLoopMode = i5;
        this.isTouchMode = i6;
        this.arsv = arsv;
        this.info = info;
    }

    private final int b(JsonObject jsonObject, String str, int i) {
        return eb1.f(jsonObject, str, i);
    }

    public static /* synthetic */ int c(kkb kkbVar, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return kkbVar.b(jsonObject, str, i);
    }

    private final int e(JsonPrimitive value) {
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

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (this.picNum.length != 10) {
            throw new IllegalStateException("McuWidgetDataLinkageStateFrame picNum size mismatch, expect=10 actual=" + this.picNum.length);
        }
        if (this.arsv.length != 32) {
            throw new IllegalStateException("McuWidgetDataLinkageStateFrame arsv size mismatch, expect=32 actual=" + this.arsv.length);
        }
        if (this.info.isEmpty()) {
            throw new IllegalStateException("McuWidgetDataLinkageStateFrame info empty: 至少需要 1 条帧记录");
        }
        this.header.b(writer);
        for (byte b : this.picNum) {
            writer.c(b);
        }
        writer.g(2);
        writer.f(this.jumpId);
        writer.c(this.mode);
        writer.c(this.jumpArgument);
        writer.c(this.interval);
        writer.c(this.isLoopMode);
        writer.c(this.isTouchMode);
        for (byte b2 : this.arsv) {
            writer.c(b2);
        }
        writer.g(3);
        Iterator<T> it = this.info.iterator();
        while (it.hasNext()) {
            ((StateFrameInfo) it.next()).a(writer);
        }
    }

    public void d(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        int i;
        String content;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = jsonObject.get("src");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            jsonArray = new JsonArray(CollectionsKt.emptyList());
        }
        JsonArray jsonArray2 = jsonArray;
        int iC = c(this, jsonObject, "img_format", 0, 2, null);
        Object obj2 = jsonObject.get("id");
        int iE = e(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null);
        int i2 = 10;
        byte[] bArr = new byte[10];
        List<StateFrameInfo> arrayList = new ArrayList<>();
        int i3 = 0;
        for (JsonElement jsonElement : jsonArray2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement2 = jsonElement;
            if (i3 < i2) {
                JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject2 != null) {
                    Object obj3 = jsonObject2.get((Object) "dataValue");
                    JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    int iIntValue = (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (intOrNull = StringsKt.toIntOrNull(content)) == null) ? 0 : intOrNull.intValue();
                    Object obj4 = jsonObject2.get((Object) "frames");
                    JsonArray jsonArray3 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
                    if (jsonArray3 == null) {
                        jsonArray3 = new JsonArray(CollectionsKt.emptyList());
                    }
                    bArr[i3] = (byte) jsonArray3.size();
                    for (JsonElement jsonElement3 : jsonArray3) {
                        JsonPrimitive jsonPrimitive2 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                        String content2 = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
                        String string = (content2 == null || StringsKt.isBlank(content2)) ? "" : StringsKt.trim((CharSequence) content2).toString();
                        if (string.length() == 0) {
                            i = iIntValue;
                        } else {
                            i = iIntValue;
                            arrayList.add(new StateFrameInfo(0, 0, g3a.e(context.getImagePool(), string, iC, context.getEncodingMode(), 0, 8, null), i));
                        }
                        iIntValue = i;
                    }
                }
            }
            i3 = i4;
            i2 = 10;
        }
        this.header = new Header(l.getValue(), b(jsonObject, "type", 0), 0, (arrayList.size() * 12) + 80, iE, 0, b(jsonObject, "color_id", 0), 0, 0);
        this.picNum = bArr;
        this.mode = b(jsonObject, "jump_mode", 0);
        this.jumpId = b(jsonObject, "jump_id", 0);
        this.jumpArgument = b(jsonObject, "jump_argument", 0);
        this.interval = b(jsonObject, "frame_interval", 0);
        this.isLoopMode = b(jsonObject, "is_loop_mode", 0);
        this.isTouchMode = 0;
        this.arsv = new byte[32];
        if (arrayList.isEmpty()) {
            arrayList = CollectionsKt.listOf(new StateFrameInfo(0, 0, 0, 0, 15, null));
        }
        this.info = arrayList;
    }

    public /* synthetic */ kkb(Header header, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr2, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Header(l.getValue(), 0, 0, 92, 0, 0, 0, 0, 0, 502, null) : header, (i7 & 2) != 0 ? new byte[10] : bArr, (i7 & 4) != 0 ? 0 : i, (i7 & 8) != 0 ? 0 : i2, (i7 & 16) != 0 ? 0 : i3, (i7 & 32) != 0 ? 0 : i4, (i7 & 64) != 0 ? 0 : i5, (i7 & 128) == 0 ? i6 : 0, (i7 & 256) != 0 ? new byte[32] : bArr2, (i7 & 512) != 0 ? CollectionsKt.listOf(new StateFrameInfo(0, 0, 0, 0, 15, null)) : list);
    }
}
