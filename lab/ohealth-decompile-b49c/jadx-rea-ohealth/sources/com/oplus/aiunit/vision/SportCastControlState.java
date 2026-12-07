package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastEndState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJV\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\u001e\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b#\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010&\u001a\u0004\b$\u0010'¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/f0k;", "", "", "exerciseActive", "isPaused", "", "lastSportStatus", "Lcom/heytap/sports/cast/manager/SportCastEndState;", "endState", "suppressEndWaitingAfterInvalid", "terminalLatched", "", "phonePauseResumeAppliedAtMs", "<init>", "(ZZILcom/heytap/sports/cast/manager/SportCastEndState;ZZJ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZILcom/heytap/sports/cast/manager/SportCastEndState;ZZJ)Lcom/oplus/aiunit/vision/f0k;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "I", "e", "Lcom/heytap/sports/cast/manager/SportCastEndState;", "()Lcom/heytap/sports/cast/manager/SportCastEndState;", "g", "f", CmcdData.STREAMING_FORMAT_HLS, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.f0k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastControlState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean exerciseActive;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isPaused;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int lastSportStatus;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastEndState endState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean suppressEndWaitingAfterInvalid;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean terminalLatched;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final long phonePauseResumeAppliedAtMs;

    public SportCastControlState() {
        this(false, false, 0, null, false, false, 0L, 127, null);
    }

    public static /* synthetic */ SportCastControlState b(SportCastControlState sportCastControlState, boolean z, boolean z2, int i, SportCastEndState sportCastEndState, boolean z3, boolean z4, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = sportCastControlState.exerciseActive;
        }
        if ((i2 & 2) != 0) {
            z2 = sportCastControlState.isPaused;
        }
        if ((i2 & 4) != 0) {
            i = sportCastControlState.lastSportStatus;
        }
        if ((i2 & 8) != 0) {
            sportCastEndState = sportCastControlState.endState;
        }
        if ((i2 & 16) != 0) {
            z3 = sportCastControlState.suppressEndWaitingAfterInvalid;
        }
        if ((i2 & 32) != 0) {
            z4 = sportCastControlState.terminalLatched;
        }
        if ((i2 & 64) != 0) {
            j = sportCastControlState.phonePauseResumeAppliedAtMs;
        }
        long j2 = j;
        boolean z5 = z3;
        boolean z6 = z4;
        return sportCastControlState.a(z, z2, i, sportCastEndState, z5, z6, j2);
    }

    @NotNull
    public final SportCastControlState a(boolean exerciseActive, boolean isPaused, int lastSportStatus, @NotNull SportCastEndState endState, boolean suppressEndWaitingAfterInvalid, boolean terminalLatched, long phonePauseResumeAppliedAtMs) {
        Intrinsics.checkNotNullParameter(endState, "endState");
        return new SportCastControlState(exerciseActive, isPaused, lastSportStatus, endState, suppressEndWaitingAfterInvalid, terminalLatched, phonePauseResumeAppliedAtMs);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SportCastEndState getEndState() {
        return this.endState;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getExerciseActive() {
        return this.exerciseActive;
    }

    /* renamed from: e, reason: from getter */
    public final int getLastSportStatus() {
        return this.lastSportStatus;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastControlState)) {
            return false;
        }
        SportCastControlState sportCastControlState = (SportCastControlState) other;
        return this.exerciseActive == sportCastControlState.exerciseActive && this.isPaused == sportCastControlState.isPaused && this.lastSportStatus == sportCastControlState.lastSportStatus && this.endState == sportCastControlState.endState && this.suppressEndWaitingAfterInvalid == sportCastControlState.suppressEndWaitingAfterInvalid && this.terminalLatched == sportCastControlState.terminalLatched && this.phonePauseResumeAppliedAtMs == sportCastControlState.phonePauseResumeAppliedAtMs;
    }

    /* renamed from: f, reason: from getter */
    public final long getPhonePauseResumeAppliedAtMs() {
        return this.phonePauseResumeAppliedAtMs;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getSuppressEndWaitingAfterInvalid() {
        return this.suppressEndWaitingAfterInvalid;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getTerminalLatched() {
        return this.terminalLatched;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.exerciseActive) * 31) + Boolean.hashCode(this.isPaused)) * 31) + Integer.hashCode(this.lastSportStatus)) * 31) + this.endState.hashCode()) * 31) + Boolean.hashCode(this.suppressEndWaitingAfterInvalid)) * 31) + Boolean.hashCode(this.terminalLatched)) * 31) + Long.hashCode(this.phonePauseResumeAppliedAtMs);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    @NotNull
    public String toString() {
        return "SportCastControlState(exerciseActive=" + this.exerciseActive + ", isPaused=" + this.isPaused + ", lastSportStatus=" + this.lastSportStatus + ", endState=" + this.endState + ", suppressEndWaitingAfterInvalid=" + this.suppressEndWaitingAfterInvalid + ", terminalLatched=" + this.terminalLatched + ", phonePauseResumeAppliedAtMs=" + this.phonePauseResumeAppliedAtMs + ")";
    }

    public SportCastControlState(boolean z, boolean z2, int i, @NotNull SportCastEndState endState, boolean z3, boolean z4, long j) {
        Intrinsics.checkNotNullParameter(endState, "endState");
        this.exerciseActive = z;
        this.isPaused = z2;
        this.lastSportStatus = i;
        this.endState = endState;
        this.suppressEndWaitingAfterInvalid = z3;
        this.terminalLatched = z4;
        this.phonePauseResumeAppliedAtMs = j;
    }

    public /* synthetic */ SportCastControlState(boolean z, boolean z2, int i, SportCastEndState sportCastEndState, boolean z3, boolean z4, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? -1 : i, (i2 & 8) != 0 ? SportCastEndState.NONE : sportCastEndState, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? 0L : j);
    }
}
