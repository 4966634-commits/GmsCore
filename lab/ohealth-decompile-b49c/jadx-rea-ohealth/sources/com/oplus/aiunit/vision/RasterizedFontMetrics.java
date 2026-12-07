package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/mlf;", "", "", "lineHeight", "baseLine", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mlf, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RasterizedFontMetrics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int lineHeight;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int baseLine;

    public RasterizedFontMetrics(int i, int i2) {
        this.lineHeight = i;
        this.baseLine = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getBaseLine() {
        return this.baseLine;
    }

    /* renamed from: b, reason: from getter */
    public final int getLineHeight() {
        return this.lineHeight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RasterizedFontMetrics)) {
            return false;
        }
        RasterizedFontMetrics rasterizedFontMetrics = (RasterizedFontMetrics) other;
        return this.lineHeight == rasterizedFontMetrics.lineHeight && this.baseLine == rasterizedFontMetrics.baseLine;
    }

    public int hashCode() {
        return (Integer.hashCode(this.lineHeight) * 31) + Integer.hashCode(this.baseLine);
    }

    @NotNull
    public String toString() {
        return "RasterizedFontMetrics(lineHeight=" + this.lineHeight + ", baseLine=" + this.baseLine + ")";
    }
}
