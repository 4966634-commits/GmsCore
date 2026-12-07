package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/yl6;", "", "Ljava/io/File;", "outputFile", "", "frameCount", "outputWidth", "outputHeight", "", "elapsedMs", "", "cached", "<init>", "(Ljava/io/File;IIIJZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "getOutputFile", "()Ljava/io/File;", "b", "I", "getFrameCount", "c", "getOutputWidth", "d", "getOutputHeight", "e", "J", "getElapsedMs", "()J", "f", "Z", "getCached", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.yl6, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class DualMaskPackExportResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final File outputFile;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int frameCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int outputWidth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int outputHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long elapsedMs;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean cached;

    public DualMaskPackExportResult(@NotNull File outputFile, int i, int i2, int i3, long j, boolean z) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        this.outputFile = outputFile;
        this.frameCount = i;
        this.outputWidth = i2;
        this.outputHeight = i3;
        this.elapsedMs = j;
        this.cached = z;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DualMaskPackExportResult)) {
            return false;
        }
        DualMaskPackExportResult dualMaskPackExportResult = (DualMaskPackExportResult) other;
        return Intrinsics.areEqual(this.outputFile, dualMaskPackExportResult.outputFile) && this.frameCount == dualMaskPackExportResult.frameCount && this.outputWidth == dualMaskPackExportResult.outputWidth && this.outputHeight == dualMaskPackExportResult.outputHeight && this.elapsedMs == dualMaskPackExportResult.elapsedMs && this.cached == dualMaskPackExportResult.cached;
    }

    public int hashCode() {
        return (((((((((this.outputFile.hashCode() * 31) + Integer.hashCode(this.frameCount)) * 31) + Integer.hashCode(this.outputWidth)) * 31) + Integer.hashCode(this.outputHeight)) * 31) + Long.hashCode(this.elapsedMs)) * 31) + Boolean.hashCode(this.cached);
    }

    @NotNull
    public String toString() {
        return "DualMaskPackExportResult(outputFile=" + this.outputFile + ", frameCount=" + this.frameCount + ", outputWidth=" + this.outputWidth + ", outputHeight=" + this.outputHeight + ", elapsedMs=" + this.elapsedMs + ", cached=" + this.cached + ")";
    }

    public /* synthetic */ DualMaskPackExportResult(File file, int i, int i2, int i3, long j, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, i, i2, i3, j, (i4 & 32) != 0 ? false : z);
    }
}
