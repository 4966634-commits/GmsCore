package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/kf0;", "", "", "x", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.kf0, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class AodLayout {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int x;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int y;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int w;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int h;

    public AodLayout(int i, int i2, int i3, int i4) {
        this.x = i;
        this.y = i2;
        this.w = i3;
        this.h = i4;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("AodLayout 坐标非法: x=" + i + ", y=" + i2);
        }
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException("AodLayout 尺寸非法: w=" + i3 + ", h=" + i4);
        }
    }

    /* renamed from: a, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: b, reason: from getter */
    public final int getW() {
        return this.w;
    }

    /* renamed from: c, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* renamed from: d, reason: from getter */
    public final int getY() {
        return this.y;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AodLayout)) {
            return false;
        }
        AodLayout aodLayout = (AodLayout) other;
        return this.x == aodLayout.x && this.y == aodLayout.y && this.w == aodLayout.w && this.h == aodLayout.h;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h);
    }

    @NotNull
    public String toString() {
        return "AodLayout(x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ")";
    }
}
