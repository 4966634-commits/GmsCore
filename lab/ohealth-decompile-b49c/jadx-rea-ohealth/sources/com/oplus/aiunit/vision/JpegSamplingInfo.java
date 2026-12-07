package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/fia;", "", "", "formatName", "", "isYuv422", "isProgressive", "<init>", "(Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Z", "d", "()Z", "c", "isBaseline", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fia, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class JpegSamplingInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formatName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isYuv422;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isProgressive;

    public JpegSamplingInfo(@NotNull String formatName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(formatName, "formatName");
        this.formatName = formatName;
        this.isYuv422 = z;
        this.isProgressive = z2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getFormatName() {
        return this.formatName;
    }

    public final boolean b() {
        return !this.isProgressive;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsProgressive() {
        return this.isProgressive;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsYuv422() {
        return this.isYuv422;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JpegSamplingInfo)) {
            return false;
        }
        JpegSamplingInfo jpegSamplingInfo = (JpegSamplingInfo) other;
        return Intrinsics.areEqual(this.formatName, jpegSamplingInfo.formatName) && this.isYuv422 == jpegSamplingInfo.isYuv422 && this.isProgressive == jpegSamplingInfo.isProgressive;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.formatName.hashCode() * 31;
        boolean z = this.isYuv422;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.isProgressive;
        return i2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "JpegSamplingInfo(formatName=" + this.formatName + ", isYuv422=" + this.isYuv422 + ", isProgressive=" + this.isProgressive + ")";
    }
}
