package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/on1;", "", "Ljava/io/File;", "outputFile", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "frameRate", "frameCount", "", "durationUs", "elapsedMs", "<init>", "(Ljava/io/File;IIIIJJ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "c", "()Ljava/io/File;", "b", "I", "d", "e", "getFrameCount", "f", "J", "getDurationUs", "()J", "g", "getElapsedMs", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.on1, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class BlackVideoExportResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final File outputFile;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int frameRate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int frameCount;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long durationUs;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final long elapsedMs;

    public BlackVideoExportResult(@NotNull File outputFile, int i, int i2, int i3, int i4, long j, long j2) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        this.outputFile = outputFile;
        this.width = i;
        this.height = i2;
        this.frameRate = i3;
        this.frameCount = i4;
        this.durationUs = j;
        this.elapsedMs = j2;
    }

    /* renamed from: a, reason: from getter */
    public final int getFrameRate() {
        return this.frameRate;
    }

    /* renamed from: b, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final File getOutputFile() {
        return this.outputFile;
    }

    /* renamed from: d, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlackVideoExportResult)) {
            return false;
        }
        BlackVideoExportResult blackVideoExportResult = (BlackVideoExportResult) other;
        return Intrinsics.areEqual(this.outputFile, blackVideoExportResult.outputFile) && this.width == blackVideoExportResult.width && this.height == blackVideoExportResult.height && this.frameRate == blackVideoExportResult.frameRate && this.frameCount == blackVideoExportResult.frameCount && this.durationUs == blackVideoExportResult.durationUs && this.elapsedMs == blackVideoExportResult.elapsedMs;
    }

    public int hashCode() {
        return (((((((((((this.outputFile.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.frameRate)) * 31) + Integer.hashCode(this.frameCount)) * 31) + Long.hashCode(this.durationUs)) * 31) + Long.hashCode(this.elapsedMs);
    }

    @NotNull
    public String toString() {
        return "BlackVideoExportResult(outputFile=" + this.outputFile + ", width=" + this.width + ", height=" + this.height + ", frameRate=" + this.frameRate + ", frameCount=" + this.frameCount + ", durationUs=" + this.durationUs + ", elapsedMs=" + this.elapsedMs + ")";
    }
}
