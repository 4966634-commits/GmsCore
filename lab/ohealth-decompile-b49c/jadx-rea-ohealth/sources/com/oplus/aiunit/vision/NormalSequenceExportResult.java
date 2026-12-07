package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/gwc;", "", "Ljava/io/File;", "outputRootDir", "framesDir", "", "frameCount", "<init>", "(Ljava/io/File;Ljava/io/File;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "getOutputRootDir", "()Ljava/io/File;", "b", "getFramesDir", "c", "I", "getFrameCount", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gwc, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class NormalSequenceExportResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final File outputRootDir;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final File framesDir;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int frameCount;

    public NormalSequenceExportResult(@NotNull File outputRootDir, @NotNull File framesDir, int i) {
        Intrinsics.checkNotNullParameter(outputRootDir, "outputRootDir");
        Intrinsics.checkNotNullParameter(framesDir, "framesDir");
        this.outputRootDir = outputRootDir;
        this.framesDir = framesDir;
        this.frameCount = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NormalSequenceExportResult)) {
            return false;
        }
        NormalSequenceExportResult normalSequenceExportResult = (NormalSequenceExportResult) other;
        return Intrinsics.areEqual(this.outputRootDir, normalSequenceExportResult.outputRootDir) && Intrinsics.areEqual(this.framesDir, normalSequenceExportResult.framesDir) && this.frameCount == normalSequenceExportResult.frameCount;
    }

    public int hashCode() {
        return (((this.outputRootDir.hashCode() * 31) + this.framesDir.hashCode()) * 31) + Integer.hashCode(this.frameCount);
    }

    @NotNull
    public String toString() {
        return "NormalSequenceExportResult(outputRootDir=" + this.outputRootDir + ", framesDir=" + this.framesDir + ", frameCount=" + this.frameCount + ")";
    }
}
