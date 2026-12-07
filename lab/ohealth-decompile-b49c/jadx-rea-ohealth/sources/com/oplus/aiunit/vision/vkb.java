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

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\b\u0000\u0018\u0000 H2\u00020\u0001:\u0001'BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001f\u001a\u00020\b*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/oplus/aiunit/vision/vkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", "num", "", "arsv", "", "picIdx", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;I[BLjava/util/List;)V", "Lkotlinx/serialization/json/JsonArray;", "imgPathArr", "Lcom/oplus/aiunit/vision/ix6;", "context", "imgFormat", "e", "(Lkotlinx/serialization/json/JsonArray;Lcom/oplus/aiunit/vision/ix6;I)Ljava/util/List;", "Lkotlinx/serialization/json/JsonPrimitive;", "value", "f", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "Lkotlinx/serialization/json/JsonObject;", "", "key", "default", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "jsonObject", "", "d", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "c", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "I", "getNum", "()I", "setNum", "(I)V", "[B", "getArsv", "()[B", "setArsv", "([B)V", "Ljava/util/List;", "getPicIdx", "()Ljava/util/List;", "setPicIdx", "(Ljava/util/List;)V", "g", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetPicSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetPicSelect.kt\ncom/heytap/facekit/mcuWidget/McuWidgetPicSelect\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n13586#2,2:170\n1855#3,2:172\n1549#3:174\n1620#3,3:175\n1#4:178\n*S KotlinDebug\n*F\n+ 1 McuWidgetPicSelect.kt\ncom/heytap/facekit/mcuWidget/McuWidgetPicSelect\n*L\n105#1:170,2\n106#1:172,2\n128#1:174\n128#1:175,3\n*E\n"})
/* loaded from: classes8.dex */
public final class vkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType h = WatchFaceWidgetType.SELECT_PIC;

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
    public int num;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public byte[] arsv;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<Integer> picIdx;

    public vkb(@NotNull Header header, @NotNull Position position, @NotNull Align align, int i, @NotNull byte[] arsv, @NotNull List<Integer> picIdx) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(arsv, "arsv");
        Intrinsics.checkNotNullParameter(picIdx, "picIdx");
        this.header = header;
        this.position = position;
        this.align = align;
        this.num = i;
        this.arsv = arsv;
        this.picIdx = picIdx;
    }

    private final int b(JsonObject jsonObject, String str, int i) {
        return eb1.f(jsonObject, str, i);
    }

    public static /* synthetic */ int c(vkb vkbVar, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return vkbVar.b(jsonObject, str, i);
    }

    private final List<Integer> e(JsonArray imgPathArr, EncodingContext context, int imgFormat) {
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

    private final int f(JsonPrimitive value) {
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
        byte[] bArr = this.arsv;
        if (bArr.length != 3) {
            throw new IllegalStateException(("McuWidgetPicSelect arsv size mismatch, expect=3 actual=" + bArr.length).toString());
        }
        if (this.num != this.picIdx.size()) {
            throw new IllegalStateException(("McuWidgetPicSelect num mismatch, num=" + this.num + " picIdxSize=" + this.picIdx.size()).toString());
        }
        int i = this.num;
        if (1 > i || i >= 256) {
            throw new IllegalStateException(("McuWidgetPicSelect num out of range, expect 1..255 actual=" + i).toString());
        }
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        writer.c(this.num);
        for (byte b : this.arsv) {
            writer.c(b);
        }
        Iterator<T> it = this.picIdx.iterator();
        while (it.hasNext()) {
            writer.f(((Number) it.next()).intValue());
        }
    }

    public void d(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iA = rkb.a.a(b(jsonObject, "align", 65535));
        Object obj = jsonObject.get("id");
        int iF = f(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        Object obj2 = jsonObject.get("widget_id");
        int iF2 = f(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null);
        Object obj3 = jsonObject.get("img_path_arr");
        List<Integer> listE = e(obj3 instanceof JsonArray ? (JsonArray) obj3 : null, context, c(this, jsonObject, "img_format", 0, 2, null));
        int size = listE.size();
        this.header = new Header(b(jsonObject, "widget_type", h.getValue()), b(jsonObject, "type", 0), b(jsonObject, DBTableConstants.PhysicalFitnessTable.TYPE_ID, 0), (size * 4) + 36, iF, iF2, b(jsonObject, "color_id", 0), 0, 0);
        this.position = new Position(c(this, jsonObject, "x", 0, 2, null), c(this, jsonObject, "y", 0, 2, null));
        this.align = new Align(iA, b(jsonObject, "alian_obj", 0));
        this.num = size;
        this.arsv = new byte[3];
        this.picIdx = listE;
    }

    public /* synthetic */ vkb(Header header, Position position, Align align, int i, byte[] bArr, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new Header(h.getValue(), 0, 0, 40, 0, 0, 0, 0, 0, 502, null) : header, (i2 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i2 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i2 & 8) != 0 ? 1 : i, (i2 & 16) != 0 ? new byte[3] : bArr, (i2 & 32) != 0 ? CollectionsKt.listOf(0) : list);
    }
}
