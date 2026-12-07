package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.ExportImageFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ca7;", "", "Lcom/heytap/health/video/model/ExportImageFormat;", "imageFormat", "", "maxImageBytes", "bgImageFormat", "<init>", "(Lcom/heytap/health/video/model/ExportImageFormat;ILcom/heytap/health/video/model/ExportImageFormat;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/model/ExportImageFormat;", "b", "()Lcom/heytap/health/video/model/ExportImageFormat;", "I", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ca7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportEncodingSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExportImageFormat imageFormat;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int maxImageBytes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final ExportImageFormat bgImageFormat;

    public ExportEncodingSpec() {
        this(null, 0, null, 7, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final ExportImageFormat getBgImageFormat() {
        return this.bgImageFormat;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ExportImageFormat getImageFormat() {
        return this.imageFormat;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxImageBytes() {
        return this.maxImageBytes;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportEncodingSpec)) {
            return false;
        }
        ExportEncodingSpec exportEncodingSpec = (ExportEncodingSpec) other;
        return this.imageFormat == exportEncodingSpec.imageFormat && this.maxImageBytes == exportEncodingSpec.maxImageBytes && this.bgImageFormat == exportEncodingSpec.bgImageFormat;
    }

    public int hashCode() {
        int iHashCode = ((this.imageFormat.hashCode() * 31) + Integer.hashCode(this.maxImageBytes)) * 31;
        ExportImageFormat exportImageFormat = this.bgImageFormat;
        return iHashCode + (exportImageFormat == null ? 0 : exportImageFormat.hashCode());
    }

    @NotNull
    public String toString() {
        return "ExportEncodingSpec(imageFormat=" + this.imageFormat + ", maxImageBytes=" + this.maxImageBytes + ", bgImageFormat=" + this.bgImageFormat + ")";
    }

    public ExportEncodingSpec(@NotNull ExportImageFormat imageFormat, int i, @Nullable ExportImageFormat exportImageFormat) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        this.imageFormat = imageFormat;
        this.maxImageBytes = i;
        this.bgImageFormat = exportImageFormat;
    }

    public /* synthetic */ ExportEncodingSpec(ExportImageFormat exportImageFormat, int i, ExportImageFormat exportImageFormat2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExportImageFormat.PNG : exportImageFormat, (i2 & 2) != 0 ? 524288 : i, (i2 & 4) != 0 ? null : exportImageFormat2);
    }
}
