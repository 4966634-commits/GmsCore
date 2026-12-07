package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u0000 $2\u00020\u0001:\u0001\u0019B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u0014¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/qjb;", "", "", "horAdvance", "verAdvance", "boxHeight", "boxWidth", "xOffset", "yOffset", "<init>", "(IIIIII)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", "b", "(Lcom/oplus/aiunit/vision/alb;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getVerAdvance", "c", "getBoxHeight", "d", "getBoxWidth", "e", "getXOffset", "f", "getYOffset", "g", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qjb, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class McuBinBitmapGlyphMetrics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int horAdvance;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int verAdvance;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int boxHeight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int boxWidth;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int xOffset;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int yOffset;

    public McuBinBitmapGlyphMetrics(int i, int i2, int i3, int i4, int i5, int i6) {
        this.horAdvance = i;
        this.verAdvance = i2;
        this.boxHeight = i3;
        this.boxWidth = i4;
        this.xOffset = i5;
        this.yOffset = i6;
    }

    /* renamed from: a, reason: from getter */
    public final int getHorAdvance() {
        return this.horAdvance;
    }

    public final void b(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.h(this.horAdvance);
        writer.h(this.verAdvance);
        writer.h(this.boxHeight);
        writer.h(this.boxWidth);
        writer.h(this.xOffset);
        writer.h(this.yOffset);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McuBinBitmapGlyphMetrics)) {
            return false;
        }
        McuBinBitmapGlyphMetrics mcuBinBitmapGlyphMetrics = (McuBinBitmapGlyphMetrics) other;
        return this.horAdvance == mcuBinBitmapGlyphMetrics.horAdvance && this.verAdvance == mcuBinBitmapGlyphMetrics.verAdvance && this.boxHeight == mcuBinBitmapGlyphMetrics.boxHeight && this.boxWidth == mcuBinBitmapGlyphMetrics.boxWidth && this.xOffset == mcuBinBitmapGlyphMetrics.xOffset && this.yOffset == mcuBinBitmapGlyphMetrics.yOffset;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.horAdvance) * 31) + Integer.hashCode(this.verAdvance)) * 31) + Integer.hashCode(this.boxHeight)) * 31) + Integer.hashCode(this.boxWidth)) * 31) + Integer.hashCode(this.xOffset)) * 31) + Integer.hashCode(this.yOffset);
    }

    @NotNull
    public String toString() {
        return "McuBinBitmapGlyphMetrics(horAdvance=" + this.horAdvance + ", verAdvance=" + this.verAdvance + ", boxHeight=" + this.boxHeight + ", boxWidth=" + this.boxWidth + ", xOffset=" + this.xOffset + ", yOffset=" + this.yOffset + ")";
    }
}
