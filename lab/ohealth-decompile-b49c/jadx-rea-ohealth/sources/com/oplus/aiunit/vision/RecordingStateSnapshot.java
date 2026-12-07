package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001\u0015B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/xmg;", "", "", "isRecording", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "sessionOwner", "", "sportType", "", "sessionId", "isPaused", "<init>", "(ZLcom/heytap/sports/cast/watch/routing/CastEndpoint;IJZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "e", "()Z", "b", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "()Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "c", "I", "d", "J", "()J", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.xmg, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RecordingStateSnapshot {

    @NotNull
    public static final RecordingStateSnapshot g = new RecordingStateSnapshot(false, CastEndpoint.NONE, 0, 0, false, 28, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isRecording;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CastEndpoint sessionOwner;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int sportType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long sessionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isPaused;

    public RecordingStateSnapshot(boolean z, @NotNull CastEndpoint sessionOwner, int i, long j, boolean z2) {
        Intrinsics.checkNotNullParameter(sessionOwner, "sessionOwner");
        this.isRecording = z;
        this.sessionOwner = sessionOwner;
        this.sportType = i;
        this.sessionId = j;
        this.isPaused = z2;
    }

    /* renamed from: a, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CastEndpoint getSessionOwner() {
        return this.sessionOwner;
    }

    /* renamed from: c, reason: from getter */
    public final int getSportType() {
        return this.sportType;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingStateSnapshot)) {
            return false;
        }
        RecordingStateSnapshot recordingStateSnapshot = (RecordingStateSnapshot) other;
        return this.isRecording == recordingStateSnapshot.isRecording && this.sessionOwner == recordingStateSnapshot.sessionOwner && this.sportType == recordingStateSnapshot.sportType && this.sessionId == recordingStateSnapshot.sessionId && this.isPaused == recordingStateSnapshot.isPaused;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isRecording) * 31) + this.sessionOwner.hashCode()) * 31) + Integer.hashCode(this.sportType)) * 31) + Long.hashCode(this.sessionId)) * 31) + Boolean.hashCode(this.isPaused);
    }

    @NotNull
    public String toString() {
        return "RecordingStateSnapshot(isRecording=" + this.isRecording + ", sessionOwner=" + this.sessionOwner + ", sportType=" + this.sportType + ", sessionId=" + this.sessionId + ", isPaused=" + this.isPaused + ")";
    }

    public /* synthetic */ RecordingStateSnapshot(boolean z, CastEndpoint castEndpoint, int i, long j, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, castEndpoint, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? 0L : j, (i2 & 16) != 0 ? false : z2);
    }
}
