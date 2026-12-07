package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/rrg;", "", "", "extractPath", "absolutePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getExtractPath", "b", "getAbsolutePath", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rrg, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RelativeBinFile {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String extractPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String absolutePath;

    public RelativeBinFile(@NotNull String extractPath, @NotNull String absolutePath) {
        Intrinsics.checkNotNullParameter(extractPath, "extractPath");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        this.extractPath = extractPath;
        this.absolutePath = absolutePath;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RelativeBinFile)) {
            return false;
        }
        RelativeBinFile relativeBinFile = (RelativeBinFile) other;
        return Intrinsics.areEqual(this.extractPath, relativeBinFile.extractPath) && Intrinsics.areEqual(this.absolutePath, relativeBinFile.absolutePath);
    }

    public int hashCode() {
        return (this.extractPath.hashCode() * 31) + this.absolutePath.hashCode();
    }

    @NotNull
    public String toString() {
        return "RelativeBinFile(extractPath=" + this.extractPath + ", absolutePath=" + this.absolutePath + ")";
    }
}
