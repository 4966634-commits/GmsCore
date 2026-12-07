package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ia7;", "", "Ljava/io/File;", "outputRootDir", "bgDir", "portraitDir", "", "frameCount", "", "Lcom/oplus/aiunit/vision/sb7;", "outputs", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "getOutputRootDir", "()Ljava/io/File;", "b", "c", "d", "I", "getFrameCount", "e", "Ljava/util/List;", "()Ljava/util/List;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ia7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportFramesResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final File outputRootDir;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final File bgDir;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final File portraitDir;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int frameCount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ExportTrackOutput> outputs;

    public ExportFramesResult(@NotNull File outputRootDir, @NotNull File bgDir, @NotNull File portraitDir, int i, @NotNull List<ExportTrackOutput> outputs) {
        Intrinsics.checkNotNullParameter(outputRootDir, "outputRootDir");
        Intrinsics.checkNotNullParameter(bgDir, "bgDir");
        Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        this.outputRootDir = outputRootDir;
        this.bgDir = bgDir;
        this.portraitDir = portraitDir;
        this.frameCount = i;
        this.outputs = outputs;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final File getBgDir() {
        return this.bgDir;
    }

    @NotNull
    public final List<ExportTrackOutput> b() {
        return this.outputs;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final File getPortraitDir() {
        return this.portraitDir;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportFramesResult)) {
            return false;
        }
        ExportFramesResult exportFramesResult = (ExportFramesResult) other;
        return Intrinsics.areEqual(this.outputRootDir, exportFramesResult.outputRootDir) && Intrinsics.areEqual(this.bgDir, exportFramesResult.bgDir) && Intrinsics.areEqual(this.portraitDir, exportFramesResult.portraitDir) && this.frameCount == exportFramesResult.frameCount && Intrinsics.areEqual(this.outputs, exportFramesResult.outputs);
    }

    public int hashCode() {
        return (((((((this.outputRootDir.hashCode() * 31) + this.bgDir.hashCode()) * 31) + this.portraitDir.hashCode()) * 31) + Integer.hashCode(this.frameCount)) * 31) + this.outputs.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExportFramesResult(outputRootDir=" + this.outputRootDir + ", bgDir=" + this.bgDir + ", portraitDir=" + this.portraitDir + ", frameCount=" + this.frameCount + ", outputs=" + this.outputs + ")";
    }

    public /* synthetic */ ExportFramesResult(File file, File file2, File file3, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, file2, file3, i, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list);
    }
}
