package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/ufi;", "", "Ljava/io/File;", "outputFile", "", "frameCount", "outputWidth", "outputHeight", "", "elapsedMs", "<init>", "(Ljava/io/File;IIIJ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "getOutputFile", "()Ljava/io/File;", "b", "I", "getFrameCount", "c", "getOutputWidth", "d", "getOutputHeight", "e", "J", "getElapsedMs", "()J", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ufi, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class SideBySideVideoExportResult {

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

    public SideBySideVideoExportResult(@NotNull File outputFile, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        this.outputFile = outputFile;
        this.frameCount = i;
        this.outputWidth = i2;
        this.outputHeight = i3;
        this.elapsedMs = j;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SideBySideVideoExportResult)) {
            return false;
        }
        SideBySideVideoExportResult sideBySideVideoExportResult = (SideBySideVideoExportResult) other;
        return Intrinsics.areEqual(this.outputFile, sideBySideVideoExportResult.outputFile) && this.frameCount == sideBySideVideoExportResult.frameCount && this.outputWidth == sideBySideVideoExportResult.outputWidth && this.outputHeight == sideBySideVideoExportResult.outputHeight && this.elapsedMs == sideBySideVideoExportResult.elapsedMs;
    }

    public int hashCode() {
        return (((((((this.outputFile.hashCode() * 31) + Integer.hashCode(this.frameCount)) * 31) + Integer.hashCode(this.outputWidth)) * 31) + Integer.hashCode(this.outputHeight)) * 31) + Long.hashCode(this.elapsedMs);
    }

    @NotNull
    public String toString() {
        return "SideBySideVideoExportResult(outputFile=" + this.outputFile + ", frameCount=" + this.frameCount + ", outputWidth=" + this.outputWidth + ", outputHeight=" + this.outputHeight + ", elapsedMs=" + this.elapsedMs + ")";
    }
}
