package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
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

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\b\u0000\u0018\u0000 ^2\u00020\u0001:\u00013Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\b*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020.2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010D\u001a\u0004\bL\u0010F\"\u0004\bM\u0010HR\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010D\u001a\u0004\bN\u0010F\"\u0004\bO\u0010HR\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010D\u001a\u0004\bP\u0010F\"\u0004\bQ\u0010HR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/oplus/aiunit/vision/ukb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", "tag", "num", "repeat", "fps", "delay", "", "reserved", "", "picIdx", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;IIIII[BLjava/util/List;)V", "Lkotlinx/serialization/json/JsonArray;", "imgPathArr", "Lcom/oplus/aiunit/vision/ix6;", "context", "imgFormat", "g", "(Lkotlinx/serialization/json/JsonArray;Lcom/oplus/aiunit/vision/ix6;I)Ljava/util/List;", "Lkotlinx/serialization/json/JsonPrimitive;", "value", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/serialization/json/JsonPrimitive;)I", "Lkotlinx/serialization/json/JsonObject;", "", "key", "default", "d", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "loop", "c", "(I)I", "", "click", "wfEnter", "b", "(ZZ)I", "jsonObject", "", "f", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "I", "getTag", "()I", "setTag", "(I)V", "e", "getNum", "setNum", "getRepeat", "setRepeat", "getFps", "setFps", "getDelay", "setDelay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "[B", "getReserved", "()[B", "setReserved", "([B)V", "j", "Ljava/util/List;", "getPicIdx", "()Ljava/util/List;", "setPicIdx", "(Ljava/util/List;)V", "k", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetPicAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetPicAnimation.kt\ncom/heytap/facekit/mcuWidget/McuWidgetPicAnimation\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n13586#2,2:239\n1855#3,2:241\n1549#3:243\n1620#3,3:244\n1#4:247\n*S KotlinDebug\n*F\n+ 1 McuWidgetPicAnimation.kt\ncom/heytap/facekit/mcuWidget/McuWidgetPicAnimation\n*L\n144#1:239,2\n145#1:241,2\n170#1:243\n170#1:244,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ukb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType l = WatchFaceWidgetType.FRAME_ANIMATE;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Position position;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Align align;

    /* renamed from: d, reason: from kotlin metadata */
    public int tag;

    /* renamed from: e, reason: from kotlin metadata */
    public int num;

    /* renamed from: f, reason: from kotlin metadata */
    public int repeat;

    /* renamed from: g, reason: from kotlin metadata */
    public int fps;

    /* renamed from: h, reason: from kotlin metadata */
    public int delay;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public byte[] reserved;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<Integer> picIdx;

    public ukb(@NotNull Header header, @NotNull Position position, @NotNull Align align, int i, int i2, int i3, int i4, int i5, @NotNull byte[] reserved, @NotNull List<Integer> picIdx) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(reserved, "reserved");
        Intrinsics.checkNotNullParameter(picIdx, "picIdx");
        this.header = header;
        this.position = position;
        this.align = align;
        this.tag = i;
        this.num = i2;
        this.repeat = i3;
        this.fps = i4;
        this.delay = i5;
        this.reserved = reserved;
        this.picIdx = picIdx;
    }

    private final int b(boolean click, boolean wfEnter) {
        return wfEnter ? (click ? 1 : 0) | 2 : click ? 1 : 0;
    }

    private final int d(JsonObject jsonObject, String str, int i) {
        return eb1.f(jsonObject, str, i);
    }

    public static /* synthetic */ int e(ukb ukbVar, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return ukbVar.d(jsonObject, str, i);
    }

    private final int h(JsonPrimitive value) {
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
        if (this.reserved.length != 2) {
            throw new IllegalStateException("McuWidgetPicAnimation reserved size mismatch, expect=2 actual=" + this.reserved.length);
        }
        if (this.num != this.picIdx.size()) {
            throw new IllegalStateException("McuWidgetPicAnimation num mismatch, num=" + this.num + " picIdxSize=" + this.picIdx.size());
        }
        int i = this.num;
        if (1 > i || i >= 256) {
            throw new IllegalStateException("McuWidgetPicAnimation num out of range, expect 1..255 actual=" + this.num);
        }
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        writer.f(this.tag);
        writer.c(this.num);
        writer.c(this.repeat);
        writer.h(this.fps);
        writer.h(this.delay);
        for (byte b : this.reserved) {
            writer.c(b);
        }
        Iterator<T> it = this.picIdx.iterator();
        while (it.hasNext()) {
            writer.f(((Number) it.next()).intValue());
        }
    }

    public final int c(int loop) {
        if (loop >= 10) {
            return 255;
        }
        return loop + 1;
    }

    public void f(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iA = rkb.a.a(d(jsonObject, "align", 65535));
        Object obj = jsonObject.get("id");
        int iH = h(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        Object obj2 = jsonObject.get("widget_id");
        int iH2 = h(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null);
        Object obj3 = jsonObject.get("img_path_arr");
        List<Integer> listG = g(obj3 instanceof JsonArray ? (JsonArray) obj3 : null, context, e(this, jsonObject, "img_format", 0, 2, null));
        int size = listG.size();
        this.header = new Header(d(jsonObject, "widget_type", l.getValue()), d(jsonObject, "type", 0), d(jsonObject, DBTableConstants.PhysicalFitnessTable.TYPE_ID, 0), (size * 4) + 44, iH, iH2, d(jsonObject, "color_id", 0), 0, 0);
        this.position = new Position(e(this, jsonObject, "x", 0, 2, null), e(this, jsonObject, "y", 0, 2, null));
        this.align = new Align(iA, d(jsonObject, "alian_obj", 0));
        this.tag = b(d(jsonObject, "tag_click", 0) != 0, d(jsonObject, "tag_wf_enter", 0) != 0);
        this.fps = d(jsonObject, "interval", 0);
        this.delay = d(jsonObject, "delay", 0);
        this.repeat = c(d(jsonObject, "loop", 0));
        this.num = size;
        this.reserved = new byte[2];
        this.picIdx = listG;
    }

    public final List<Integer> g(JsonArray imgPathArr, EncodingContext context, int imgFormat) {
        if (imgPathArr == null || imgPathArr.isEmpty()) {
            return CollectionsKt.listOf(0);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(imgPathArr, 10));
        Iterator<JsonElement> it = imgPathArr.iterator();
        while (it.hasNext()) {
            int i = imgFormat;
            arrayList.add(Integer.valueOf(g3a.e(context.getImagePool(), JsonElementKt.getJsonPrimitive(it.next()).getContent(), i, context.getEncodingMode(), 0, 8, null)));
            imgFormat = i;
        }
        return arrayList;
    }

    public /* synthetic */ ukb(Header header, Position position, Align align, int i, int i2, int i3, int i4, int i5, byte[] bArr, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new Header(l.getValue(), 0, 0, 48, 0, 0, 0, 0, 0, 502, null) : header, (i6 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i6 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i6 & 8) != 0 ? 0 : i, (i6 & 16) != 0 ? 1 : i2, (i6 & 32) != 0 ? 0 : i3, (i6 & 64) != 0 ? 0 : i4, (i6 & 128) != 0 ? 0 : i5, (i6 & 256) != 0 ? new byte[2] : bArr, (i6 & 512) != 0 ? CollectionsKt.listOf(0) : list);
    }
}
