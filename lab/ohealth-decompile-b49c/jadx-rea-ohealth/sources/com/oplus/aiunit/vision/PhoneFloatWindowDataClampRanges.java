package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/hfe;", "", "", "minDataX", "maxDataX", "minDataY", "maxDataY", "<init>", "(IIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIII)Lcom/oplus/aiunit/vision/hfe;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "e", "b", "c", "f", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.hfe, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class PhoneFloatWindowDataClampRanges {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int minDataX;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int maxDataX;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int minDataY;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxDataY;

    public PhoneFloatWindowDataClampRanges(int i, int i2, int i3, int i4) {
        this.minDataX = i;
        this.maxDataX = i2;
        this.minDataY = i3;
        this.maxDataY = i4;
    }

    public static /* synthetic */ PhoneFloatWindowDataClampRanges b(PhoneFloatWindowDataClampRanges phoneFloatWindowDataClampRanges, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = phoneFloatWindowDataClampRanges.minDataX;
        }
        if ((i5 & 2) != 0) {
            i2 = phoneFloatWindowDataClampRanges.maxDataX;
        }
        if ((i5 & 4) != 0) {
            i3 = phoneFloatWindowDataClampRanges.minDataY;
        }
        if ((i5 & 8) != 0) {
            i4 = phoneFloatWindowDataClampRanges.maxDataY;
        }
        return phoneFloatWindowDataClampRanges.a(i, i2, i3, i4);
    }

    @NotNull
    public final PhoneFloatWindowDataClampRanges a(int minDataX, int maxDataX, int minDataY, int maxDataY) {
        return new PhoneFloatWindowDataClampRanges(minDataX, maxDataX, minDataY, maxDataY);
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxDataX() {
        return this.maxDataX;
    }

    /* renamed from: d, reason: from getter */
    public final int getMaxDataY() {
        return this.maxDataY;
    }

    /* renamed from: e, reason: from getter */
    public final int getMinDataX() {
        return this.minDataX;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneFloatWindowDataClampRanges)) {
            return false;
        }
        PhoneFloatWindowDataClampRanges phoneFloatWindowDataClampRanges = (PhoneFloatWindowDataClampRanges) other;
        return this.minDataX == phoneFloatWindowDataClampRanges.minDataX && this.maxDataX == phoneFloatWindowDataClampRanges.maxDataX && this.minDataY == phoneFloatWindowDataClampRanges.minDataY && this.maxDataY == phoneFloatWindowDataClampRanges.maxDataY;
    }

    /* renamed from: f, reason: from getter */
    public final int getMinDataY() {
        return this.minDataY;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.minDataX) * 31) + Integer.hashCode(this.maxDataX)) * 31) + Integer.hashCode(this.minDataY)) * 31) + Integer.hashCode(this.maxDataY);
    }

    @NotNull
    public String toString() {
        return "PhoneFloatWindowDataClampRanges(minDataX=" + this.minDataX + ", maxDataX=" + this.maxDataX + ", minDataY=" + this.minDataY + ", maxDataY=" + this.maxDataY + ")";
    }
}
