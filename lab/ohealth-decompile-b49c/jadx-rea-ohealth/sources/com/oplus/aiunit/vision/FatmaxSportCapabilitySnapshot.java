package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/pi7;", "", "", "queriedOtaVersion", "", "", "sports", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.pi7, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FatmaxSportCapabilitySnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String queriedOtaVersion;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<Integer> sports;

    public FatmaxSportCapabilitySnapshot(@NotNull String queriedOtaVersion, @NotNull Set<Integer> sports) {
        Intrinsics.checkNotNullParameter(queriedOtaVersion, "queriedOtaVersion");
        Intrinsics.checkNotNullParameter(sports, "sports");
        this.queriedOtaVersion = queriedOtaVersion;
        this.sports = sports;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getQueriedOtaVersion() {
        return this.queriedOtaVersion;
    }

    @NotNull
    public final Set<Integer> b() {
        return this.sports;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FatmaxSportCapabilitySnapshot)) {
            return false;
        }
        FatmaxSportCapabilitySnapshot fatmaxSportCapabilitySnapshot = (FatmaxSportCapabilitySnapshot) other;
        return Intrinsics.areEqual(this.queriedOtaVersion, fatmaxSportCapabilitySnapshot.queriedOtaVersion) && Intrinsics.areEqual(this.sports, fatmaxSportCapabilitySnapshot.sports);
    }

    public int hashCode() {
        return (this.queriedOtaVersion.hashCode() * 31) + this.sports.hashCode();
    }

    @NotNull
    public String toString() {
        return "FatmaxSportCapabilitySnapshot(queriedOtaVersion=" + this.queriedOtaVersion + ", sports=" + this.sports + ")";
    }
}
