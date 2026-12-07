package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/akb;", "", "", "tempDir", "", "Lcom/oplus/aiunit/vision/rrg;", "files", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getTempDir", "b", "Ljava/util/List;", "getFiles", "()Ljava/util/List;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.akb, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class McuBinTempArtifacts {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tempDir;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RelativeBinFile> files;

    public McuBinTempArtifacts(@NotNull String tempDir, @NotNull List<RelativeBinFile> files) {
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        Intrinsics.checkNotNullParameter(files, "files");
        this.tempDir = tempDir;
        this.files = files;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McuBinTempArtifacts)) {
            return false;
        }
        McuBinTempArtifacts mcuBinTempArtifacts = (McuBinTempArtifacts) other;
        return Intrinsics.areEqual(this.tempDir, mcuBinTempArtifacts.tempDir) && Intrinsics.areEqual(this.files, mcuBinTempArtifacts.files);
    }

    public int hashCode() {
        return (this.tempDir.hashCode() * 31) + this.files.hashCode();
    }

    @NotNull
    public String toString() {
        return "McuBinTempArtifacts(tempDir=" + this.tempDir + ", files=" + this.files + ")";
    }
}
