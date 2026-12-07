package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \n2\u00020\u0001:\u0001\u0016B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/dxd;", "", "", "colorArgb", "", "thicknessPx", "threshold", "softness", "<init>", "(IFFF)V", "e", "()F", "f", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", UserInfo.SEX_FEMALE, "c", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.dxd, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class OutlineMaskParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int colorArgb;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float thicknessPx;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float threshold;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float softness;

    public OutlineMaskParams() {
        this(0, 0.0f, 0.0f, 0.0f, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getColorArgb() {
        return this.colorArgb;
    }

    /* renamed from: b, reason: from getter */
    public final float getSoftness() {
        return this.softness;
    }

    /* renamed from: c, reason: from getter */
    public final float getThicknessPx() {
        return this.thicknessPx;
    }

    /* renamed from: d, reason: from getter */
    public final float getThreshold() {
        return this.threshold;
    }

    public final float e() {
        return Math.abs(this.thicknessPx) / 2.0f;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutlineMaskParams)) {
            return false;
        }
        OutlineMaskParams outlineMaskParams = (OutlineMaskParams) other;
        return this.colorArgb == outlineMaskParams.colorArgb && Float.compare(this.thicknessPx, outlineMaskParams.thicknessPx) == 0 && Float.compare(this.threshold, outlineMaskParams.threshold) == 0 && Float.compare(this.softness, outlineMaskParams.softness) == 0;
    }

    public final float f() {
        return this.thicknessPx < 0.0f ? -1.0f : 1.0f;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.colorArgb) * 31) + Float.hashCode(this.thicknessPx)) * 31) + Float.hashCode(this.threshold)) * 31) + Float.hashCode(this.softness);
    }

    @NotNull
    public String toString() {
        return "OutlineMaskParams(colorArgb=" + this.colorArgb + ", thicknessPx=" + this.thicknessPx + ", threshold=" + this.threshold + ", softness=" + this.softness + ")";
    }

    public OutlineMaskParams(int i, float f, float f2, float f3) {
        this.colorArgb = i;
        this.thicknessPx = f;
        this.threshold = f2;
        this.softness = f3;
    }

    public /* synthetic */ OutlineMaskParams(int i, float f, float f2, float f3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -65281 : i, (i2 & 2) != 0 ? 0.0f : f, (i2 & 4) != 0 ? 0.5f : f2, (i2 & 8) != 0 ? 0.2f : f3);
    }
}
