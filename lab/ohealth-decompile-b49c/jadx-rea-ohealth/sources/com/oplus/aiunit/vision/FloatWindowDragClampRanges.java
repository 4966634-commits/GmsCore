package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/rz7;", "", "", "minDataX", "maxDataX", "minWindowY", "maxWindowY", "<init>", "(IIII)V", "dataOffsetY", "Lkotlin/ranges/IntRange;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lkotlin/ranges/IntRange;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "d", "b", "c", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rz7, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FloatWindowDragClampRanges {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int minDataX;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int maxDataX;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int minWindowY;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxWindowY;

    public FloatWindowDragClampRanges(int i, int i2, int i3, int i4) {
        this.minDataX = i;
        this.maxDataX = i2;
        this.minWindowY = i3;
        this.maxWindowY = i4;
    }

    @NotNull
    public final IntRange a(int dataOffsetY) {
        int i = this.minWindowY + dataOffsetY;
        return new IntRange(i, RangesKt.coerceAtLeast(this.maxWindowY + dataOffsetY, i));
    }

    /* renamed from: b, reason: from getter */
    public final int getMaxDataX() {
        return this.maxDataX;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxWindowY() {
        return this.maxWindowY;
    }

    /* renamed from: d, reason: from getter */
    public final int getMinDataX() {
        return this.minDataX;
    }

    /* renamed from: e, reason: from getter */
    public final int getMinWindowY() {
        return this.minWindowY;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatWindowDragClampRanges)) {
            return false;
        }
        FloatWindowDragClampRanges floatWindowDragClampRanges = (FloatWindowDragClampRanges) other;
        return this.minDataX == floatWindowDragClampRanges.minDataX && this.maxDataX == floatWindowDragClampRanges.maxDataX && this.minWindowY == floatWindowDragClampRanges.minWindowY && this.maxWindowY == floatWindowDragClampRanges.maxWindowY;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.minDataX) * 31) + Integer.hashCode(this.maxDataX)) * 31) + Integer.hashCode(this.minWindowY)) * 31) + Integer.hashCode(this.maxWindowY);
    }

    @NotNull
    public String toString() {
        return "FloatWindowDragClampRanges(minDataX=" + this.minDataX + ", maxDataX=" + this.maxDataX + ", minWindowY=" + this.minWindowY + ", maxWindowY=" + this.maxWindowY + ")";
    }
}
