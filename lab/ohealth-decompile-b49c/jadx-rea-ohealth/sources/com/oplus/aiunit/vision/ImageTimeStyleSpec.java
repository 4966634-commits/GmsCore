package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.model.style.TimeType;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b\n\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b&\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010)\u001a\u0004\b#\u0010\u0014R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b\u001b\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010*\u001a\u0004\b(\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b\u001f\u0010-¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/c4a;", "", "Lcom/heytap/facekit/api/model/style/TimeType;", "timeType", "Lkotlinx/serialization/json/JsonObject;", "src", "", "x", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "", "color", "align", "spacing", "Lcom/oplus/aiunit/vision/kf0;", "aodLayout", "<init>", "(Lcom/heytap/facekit/api/model/style/TimeType;Lkotlinx/serialization/json/JsonObject;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/kf0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/facekit/api/model/style/TimeType;", "g", "()Lcom/heytap/facekit/api/model/style/TimeType;", "b", "Lkotlinx/serialization/json/JsonObject;", "f", "()Lkotlinx/serialization/json/JsonObject;", "c", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "d", "j", "e", "Ljava/lang/String;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lcom/oplus/aiunit/vision/kf0;", "()Lcom/oplus/aiunit/vision/kf0;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageTimeStyleSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageTimeStyleSpec.kt\ncom/heytap/facekit/api/model/imagetime/ImageTimeStyleSpec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,117:1\n1855#2,2:118\n1238#2,4:122\n442#3:120\n392#3:121\n*S KotlinDebug\n*F\n+ 1 ImageTimeStyleSpec.kt\ncom/heytap/facekit/api/model/imagetime/ImageTimeStyleSpec\n*L\n63#1:118,2\n106#1:122,4\n106#1:120\n106#1:121\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.c4a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ImageTimeStyleSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeType timeType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final JsonObject src;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int x;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int y;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int w;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int h;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String color;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String align;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer spacing;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final AodLayout aodLayout;

    public ImageTimeStyleSpec(@NotNull TimeType timeType, @NotNull JsonObject src, int i, int i2, int i3, int i4, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable AodLayout aodLayout) {
        Intrinsics.checkNotNullParameter(timeType, "timeType");
        Intrinsics.checkNotNullParameter(src, "src");
        this.timeType = timeType;
        this.src = src;
        this.x = i;
        this.y = i2;
        this.w = i3;
        this.h = i4;
        this.color = str;
        this.align = str2;
        this.spacing = num;
        this.aodLayout = aodLayout;
        if (src.isEmpty()) {
            throw new IllegalArgumentException("ImageTimeStyleSpec src 不能为空");
        }
        Iterator<T> it = src.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null) {
                throw new IllegalArgumentException("ImageTimeStyleSpec src[\"" + str3 + "\"] 必须为字符串字面量");
            }
            if (!jsonPrimitive.isString()) {
                throw new IllegalArgumentException("ImageTimeStyleSpec src[\"" + str3 + "\"] 必须为字符串字面量");
            }
        }
        if (this.x < 0 || this.y < 0) {
            throw new IllegalArgumentException("ImageTimeStyleSpec 坐标非法: x=" + this.x + ", y=" + this.y);
        }
        if (this.w < 0 || this.h < 0) {
            throw new IllegalArgumentException("ImageTimeStyleSpec 尺寸非法: w=" + this.w + ", h=" + this.h);
        }
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final AodLayout getAodLayout() {
        return this.aodLayout;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* renamed from: d, reason: from getter */
    public final int getH() {
        return this.h;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Integer getSpacing() {
        return this.spacing;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageTimeStyleSpec)) {
            return false;
        }
        ImageTimeStyleSpec imageTimeStyleSpec = (ImageTimeStyleSpec) other;
        return this.timeType == imageTimeStyleSpec.timeType && Intrinsics.areEqual(this.src, imageTimeStyleSpec.src) && this.x == imageTimeStyleSpec.x && this.y == imageTimeStyleSpec.y && this.w == imageTimeStyleSpec.w && this.h == imageTimeStyleSpec.h && Intrinsics.areEqual(this.color, imageTimeStyleSpec.color) && Intrinsics.areEqual(this.align, imageTimeStyleSpec.align) && Intrinsics.areEqual(this.spacing, imageTimeStyleSpec.spacing) && Intrinsics.areEqual(this.aodLayout, imageTimeStyleSpec.aodLayout);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final JsonObject getSrc() {
        return this.src;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TimeType getTimeType() {
        return this.timeType;
    }

    /* renamed from: h, reason: from getter */
    public final int getW() {
        return this.w;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.timeType.hashCode() * 31) + this.src.hashCode()) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
        String str = this.color;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.align;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.spacing;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        AodLayout aodLayout = this.aodLayout;
        return iHashCode4 + (aodLayout != null ? aodLayout.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* renamed from: j, reason: from getter */
    public final int getY() {
        return this.y;
    }

    @NotNull
    public String toString() {
        return "ImageTimeStyleSpec(timeType=" + this.timeType + ", src=" + this.src + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", color=" + this.color + ", align=" + this.align + ", spacing=" + this.spacing + ", aodLayout=" + this.aodLayout + ")";
    }
}
