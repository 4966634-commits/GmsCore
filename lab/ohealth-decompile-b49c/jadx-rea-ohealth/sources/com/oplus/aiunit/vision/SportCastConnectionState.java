package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/d0k;", "", "", "exerciseActive", "isWatchConnected", "Lcom/oplus/aiunit/vision/o3p;", "lastDisplayData", "<init>", "(ZZLcom/oplus/aiunit/vision/o3p;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZLcom/oplus/aiunit/vision/o3p;)Lcom/oplus/aiunit/vision/d0k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "b", "e", "Lcom/oplus/aiunit/vision/o3p;", "d", "()Lcom/oplus/aiunit/vision/o3p;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.d0k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastConnectionState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean exerciseActive;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isWatchConnected;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final WatchSportDisplayData lastDisplayData;

    public SportCastConnectionState() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ SportCastConnectionState b(SportCastConnectionState sportCastConnectionState, boolean z, boolean z2, WatchSportDisplayData watchSportDisplayData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sportCastConnectionState.exerciseActive;
        }
        if ((i & 2) != 0) {
            z2 = sportCastConnectionState.isWatchConnected;
        }
        if ((i & 4) != 0) {
            watchSportDisplayData = sportCastConnectionState.lastDisplayData;
        }
        return sportCastConnectionState.a(z, z2, watchSportDisplayData);
    }

    @NotNull
    public final SportCastConnectionState a(boolean exerciseActive, boolean isWatchConnected, @Nullable WatchSportDisplayData lastDisplayData) {
        return new SportCastConnectionState(exerciseActive, isWatchConnected, lastDisplayData);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getExerciseActive() {
        return this.exerciseActive;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final WatchSportDisplayData getLastDisplayData() {
        return this.lastDisplayData;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsWatchConnected() {
        return this.isWatchConnected;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastConnectionState)) {
            return false;
        }
        SportCastConnectionState sportCastConnectionState = (SportCastConnectionState) other;
        return this.exerciseActive == sportCastConnectionState.exerciseActive && this.isWatchConnected == sportCastConnectionState.isWatchConnected && Intrinsics.areEqual(this.lastDisplayData, sportCastConnectionState.lastDisplayData);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.exerciseActive) * 31) + Boolean.hashCode(this.isWatchConnected)) * 31;
        WatchSportDisplayData watchSportDisplayData = this.lastDisplayData;
        return iHashCode + (watchSportDisplayData == null ? 0 : watchSportDisplayData.hashCode());
    }

    @NotNull
    public String toString() {
        return "SportCastConnectionState(exerciseActive=" + this.exerciseActive + ", isWatchConnected=" + this.isWatchConnected + ", lastDisplayData=" + this.lastDisplayData + ")";
    }

    public SportCastConnectionState(boolean z, boolean z2, @Nullable WatchSportDisplayData watchSportDisplayData) {
        this.exerciseActive = z;
        this.isWatchConnected = z2;
        this.lastDisplayData = watchSportDisplayData;
    }

    public /* synthetic */ SportCastConnectionState(boolean z, boolean z2, WatchSportDisplayData watchSportDisplayData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? null : watchSportDisplayData);
    }
}
