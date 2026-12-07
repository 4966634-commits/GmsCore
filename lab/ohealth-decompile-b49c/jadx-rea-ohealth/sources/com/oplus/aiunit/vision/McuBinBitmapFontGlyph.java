package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/njb;", "", "", "codePoint", "Lcom/oplus/aiunit/vision/qjb;", "metrics", "", "bitmapBytes", "<init>", "(ILcom/oplus/aiunit/vision/qjb;[B)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Lcom/oplus/aiunit/vision/qjb;", "c", "()Lcom/oplus/aiunit/vision/qjb;", "[B", "()[B", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.njb, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class McuBinBitmapFontGlyph {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int codePoint;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final McuBinBitmapGlyphMetrics metrics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final byte[] bitmapBytes;

    public McuBinBitmapFontGlyph(int i, @NotNull McuBinBitmapGlyphMetrics metrics, @NotNull byte[] bitmapBytes) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(bitmapBytes, "bitmapBytes");
        this.codePoint = i;
        this.metrics = metrics;
        this.bitmapBytes = bitmapBytes;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final byte[] getBitmapBytes() {
        return this.bitmapBytes;
    }

    /* renamed from: b, reason: from getter */
    public final int getCodePoint() {
        return this.codePoint;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final McuBinBitmapGlyphMetrics getMetrics() {
        return this.metrics;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McuBinBitmapFontGlyph)) {
            return false;
        }
        McuBinBitmapFontGlyph mcuBinBitmapFontGlyph = (McuBinBitmapFontGlyph) other;
        return this.codePoint == mcuBinBitmapFontGlyph.codePoint && Intrinsics.areEqual(this.metrics, mcuBinBitmapFontGlyph.metrics) && Intrinsics.areEqual(this.bitmapBytes, mcuBinBitmapFontGlyph.bitmapBytes);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.codePoint) * 31) + this.metrics.hashCode()) * 31) + Arrays.hashCode(this.bitmapBytes);
    }

    @NotNull
    public String toString() {
        return "McuBinBitmapFontGlyph(codePoint=" + this.codePoint + ", metrics=" + this.metrics + ", bitmapBytes=" + Arrays.toString(this.bitmapBytes) + ")";
    }
}
