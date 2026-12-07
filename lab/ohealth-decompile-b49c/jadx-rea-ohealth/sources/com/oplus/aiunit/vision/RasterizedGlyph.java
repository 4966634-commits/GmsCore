package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/nlf;", "", "", "codePoint", "horAdvance", "verAdvance", "boxHeight", "boxWidth", "xOffset", "yOffset", "", "bitmapBytes", "<init>", "(IIIIIII[B)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "e", "c", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "[B", "()[B", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nlf, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RasterizedGlyph {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int codePoint;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int horAdvance;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int verAdvance;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int boxHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int boxWidth;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int xOffset;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int yOffset;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final byte[] bitmapBytes;

    public RasterizedGlyph(int i, int i2, int i3, int i4, int i5, int i6, int i7, @NotNull byte[] bitmapBytes) {
        Intrinsics.checkNotNullParameter(bitmapBytes, "bitmapBytes");
        this.codePoint = i;
        this.horAdvance = i2;
        this.verAdvance = i3;
        this.boxHeight = i4;
        this.boxWidth = i5;
        this.xOffset = i6;
        this.yOffset = i7;
        this.bitmapBytes = bitmapBytes;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final byte[] getBitmapBytes() {
        return this.bitmapBytes;
    }

    /* renamed from: b, reason: from getter */
    public final int getBoxHeight() {
        return this.boxHeight;
    }

    /* renamed from: c, reason: from getter */
    public final int getBoxWidth() {
        return this.boxWidth;
    }

    /* renamed from: d, reason: from getter */
    public final int getCodePoint() {
        return this.codePoint;
    }

    /* renamed from: e, reason: from getter */
    public final int getHorAdvance() {
        return this.horAdvance;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RasterizedGlyph)) {
            return false;
        }
        RasterizedGlyph rasterizedGlyph = (RasterizedGlyph) other;
        return this.codePoint == rasterizedGlyph.codePoint && this.horAdvance == rasterizedGlyph.horAdvance && this.verAdvance == rasterizedGlyph.verAdvance && this.boxHeight == rasterizedGlyph.boxHeight && this.boxWidth == rasterizedGlyph.boxWidth && this.xOffset == rasterizedGlyph.xOffset && this.yOffset == rasterizedGlyph.yOffset && Intrinsics.areEqual(this.bitmapBytes, rasterizedGlyph.bitmapBytes);
    }

    /* renamed from: f, reason: from getter */
    public final int getVerAdvance() {
        return this.verAdvance;
    }

    /* renamed from: g, reason: from getter */
    public final int getXOffset() {
        return this.xOffset;
    }

    /* renamed from: h, reason: from getter */
    public final int getYOffset() {
        return this.yOffset;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.codePoint) * 31) + Integer.hashCode(this.horAdvance)) * 31) + Integer.hashCode(this.verAdvance)) * 31) + Integer.hashCode(this.boxHeight)) * 31) + Integer.hashCode(this.boxWidth)) * 31) + Integer.hashCode(this.xOffset)) * 31) + Integer.hashCode(this.yOffset)) * 31) + Arrays.hashCode(this.bitmapBytes);
    }

    @NotNull
    public String toString() {
        return "RasterizedGlyph(codePoint=" + this.codePoint + ", horAdvance=" + this.horAdvance + ", verAdvance=" + this.verAdvance + ", boxHeight=" + this.boxHeight + ", boxWidth=" + this.boxWidth + ", xOffset=" + this.xOffset + ", yOffset=" + this.yOffset + ", bitmapBytes=" + Arrays.toString(this.bitmapBytes) + ")";
    }
}
