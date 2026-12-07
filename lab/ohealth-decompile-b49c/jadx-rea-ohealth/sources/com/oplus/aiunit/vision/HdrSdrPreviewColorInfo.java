package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJB\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/nq8;", "", "", "colorStandard", "colorTransfer", "colorRange", "bitDepth", "", "hdrPeakLuminance", "<init>", "(IIIIF)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIIIF)Lcom/oplus/aiunit/vision/nq8;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "e", "b", "f", "c", "d", UserInfo.SEX_FEMALE, "g", "()F", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nq8, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class HdrSdrPreviewColorInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int colorStandard;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int colorTransfer;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int colorRange;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int bitDepth;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float hdrPeakLuminance;

    public HdrSdrPreviewColorInfo(int i, int i2, int i3, int i4, float f) {
        this.colorStandard = i;
        this.colorTransfer = i2;
        this.colorRange = i3;
        this.bitDepth = i4;
        this.hdrPeakLuminance = f;
    }

    public static /* synthetic */ HdrSdrPreviewColorInfo b(HdrSdrPreviewColorInfo hdrSdrPreviewColorInfo, int i, int i2, int i3, int i4, float f, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = hdrSdrPreviewColorInfo.colorStandard;
        }
        if ((i5 & 2) != 0) {
            i2 = hdrSdrPreviewColorInfo.colorTransfer;
        }
        if ((i5 & 4) != 0) {
            i3 = hdrSdrPreviewColorInfo.colorRange;
        }
        if ((i5 & 8) != 0) {
            i4 = hdrSdrPreviewColorInfo.bitDepth;
        }
        if ((i5 & 16) != 0) {
            f = hdrSdrPreviewColorInfo.hdrPeakLuminance;
        }
        float f2 = f;
        int i6 = i3;
        return hdrSdrPreviewColorInfo.a(i, i2, i6, i4, f2);
    }

    @NotNull
    public final HdrSdrPreviewColorInfo a(int colorStandard, int colorTransfer, int colorRange, int bitDepth, float hdrPeakLuminance) {
        return new HdrSdrPreviewColorInfo(colorStandard, colorTransfer, colorRange, bitDepth, hdrPeakLuminance);
    }

    /* renamed from: c, reason: from getter */
    public final int getBitDepth() {
        return this.bitDepth;
    }

    /* renamed from: d, reason: from getter */
    public final int getColorRange() {
        return this.colorRange;
    }

    /* renamed from: e, reason: from getter */
    public final int getColorStandard() {
        return this.colorStandard;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HdrSdrPreviewColorInfo)) {
            return false;
        }
        HdrSdrPreviewColorInfo hdrSdrPreviewColorInfo = (HdrSdrPreviewColorInfo) other;
        return this.colorStandard == hdrSdrPreviewColorInfo.colorStandard && this.colorTransfer == hdrSdrPreviewColorInfo.colorTransfer && this.colorRange == hdrSdrPreviewColorInfo.colorRange && this.bitDepth == hdrSdrPreviewColorInfo.bitDepth && Float.compare(this.hdrPeakLuminance, hdrSdrPreviewColorInfo.hdrPeakLuminance) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final int getColorTransfer() {
        return this.colorTransfer;
    }

    /* renamed from: g, reason: from getter */
    public final float getHdrPeakLuminance() {
        return this.hdrPeakLuminance;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.colorStandard) * 31) + Integer.hashCode(this.colorTransfer)) * 31) + Integer.hashCode(this.colorRange)) * 31) + Integer.hashCode(this.bitDepth)) * 31) + Float.hashCode(this.hdrPeakLuminance);
    }

    @NotNull
    public String toString() {
        return "HdrSdrPreviewColorInfo(colorStandard=" + this.colorStandard + ", colorTransfer=" + this.colorTransfer + ", colorRange=" + this.colorRange + ", bitDepth=" + this.bitDepth + ", hdrPeakLuminance=" + this.hdrPeakLuminance + ")";
    }
}
