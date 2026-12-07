package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u0000 %2\u00020\u0001:\u0001\u000eBC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u0014¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/zjb;", "", "", "crc32", "widgetCount", "widgetLen", "imageLen", "styleIndex", "fontNum", "<init>", "(IIIIII)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getCrc32", "b", "getWidgetCount", "c", "getWidgetLen", "d", "getImageLen", "e", "getStyleIndex", "f", "getFontNum", "g", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.zjb, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class McuBinStyleHead {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int crc32;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int widgetCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int widgetLen;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int imageLen;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int styleIndex;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int fontNum;

    public McuBinStyleHead() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public final void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.f(this.crc32);
        writer.f(this.widgetCount);
        writer.f(this.widgetLen);
        writer.f(this.imageLen);
        writer.c(this.styleIndex);
        writer.c(this.fontNum);
        writer.g(6);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McuBinStyleHead)) {
            return false;
        }
        McuBinStyleHead mcuBinStyleHead = (McuBinStyleHead) other;
        return this.crc32 == mcuBinStyleHead.crc32 && this.widgetCount == mcuBinStyleHead.widgetCount && this.widgetLen == mcuBinStyleHead.widgetLen && this.imageLen == mcuBinStyleHead.imageLen && this.styleIndex == mcuBinStyleHead.styleIndex && this.fontNum == mcuBinStyleHead.fontNum;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.crc32) * 31) + Integer.hashCode(this.widgetCount)) * 31) + Integer.hashCode(this.widgetLen)) * 31) + Integer.hashCode(this.imageLen)) * 31) + Integer.hashCode(this.styleIndex)) * 31) + Integer.hashCode(this.fontNum);
    }

    @NotNull
    public String toString() {
        return "McuBinStyleHead(crc32=" + this.crc32 + ", widgetCount=" + this.widgetCount + ", widgetLen=" + this.widgetLen + ", imageLen=" + this.imageLen + ", styleIndex=" + this.styleIndex + ", fontNum=" + this.fontNum + ")";
    }

    public McuBinStyleHead(int i, int i2, int i3, int i4, int i5, int i6) {
        this.crc32 = i;
        this.widgetCount = i2;
        this.widgetLen = i3;
        this.imageLen = i4;
        this.styleIndex = i5;
        this.fontNum = i6;
    }

    public /* synthetic */ McuBinStyleHead(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0 : i6);
    }
}
