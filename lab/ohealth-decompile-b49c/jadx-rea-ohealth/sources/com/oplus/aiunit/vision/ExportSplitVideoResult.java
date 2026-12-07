package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/pb7;", "", "Ljava/io/File;", "outputRootDir", "bgVideoFile", "portraitVideoFile", "", "frameCount", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "getOutputRootDir", "()Ljava/io/File;", "b", "getBgVideoFile", "c", "getPortraitVideoFile", "d", "I", "getFrameCount", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.pb7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportSplitVideoResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final File outputRootDir;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final File bgVideoFile;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final File portraitVideoFile;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int frameCount;

    public ExportSplitVideoResult(@NotNull File outputRootDir, @NotNull File bgVideoFile, @NotNull File portraitVideoFile, int i) {
        Intrinsics.checkNotNullParameter(outputRootDir, "outputRootDir");
        Intrinsics.checkNotNullParameter(bgVideoFile, "bgVideoFile");
        Intrinsics.checkNotNullParameter(portraitVideoFile, "portraitVideoFile");
        this.outputRootDir = outputRootDir;
        this.bgVideoFile = bgVideoFile;
        this.portraitVideoFile = portraitVideoFile;
        this.frameCount = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportSplitVideoResult)) {
            return false;
        }
        ExportSplitVideoResult exportSplitVideoResult = (ExportSplitVideoResult) other;
        return Intrinsics.areEqual(this.outputRootDir, exportSplitVideoResult.outputRootDir) && Intrinsics.areEqual(this.bgVideoFile, exportSplitVideoResult.bgVideoFile) && Intrinsics.areEqual(this.portraitVideoFile, exportSplitVideoResult.portraitVideoFile) && this.frameCount == exportSplitVideoResult.frameCount;
    }

    public int hashCode() {
        return (((((this.outputRootDir.hashCode() * 31) + this.bgVideoFile.hashCode()) * 31) + this.portraitVideoFile.hashCode()) * 31) + Integer.hashCode(this.frameCount);
    }

    @NotNull
    public String toString() {
        return "ExportSplitVideoResult(outputRootDir=" + this.outputRootDir + ", bgVideoFile=" + this.bgVideoFile + ", portraitVideoFile=" + this.portraitVideoFile + ", frameCount=" + this.frameCount + ")";
    }
}
