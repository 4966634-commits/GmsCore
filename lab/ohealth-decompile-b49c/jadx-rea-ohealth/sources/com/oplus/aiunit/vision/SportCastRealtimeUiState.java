package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJR\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b$\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0015R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001f¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/x1k;", "", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "active", "", "Lcom/oplus/aiunit/vision/h13;", "trackPoints", "", "startCountdownToken", "trackCameraFitToken", "frozenForEndWaiting", "<init>", "(Lcom/oplus/aiunit/vision/o3p;ZLjava/util/List;IIZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;ZLjava/util/List;IIZ)Lcom/oplus/aiunit/vision/x1k;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/o3p;", "d", "()Lcom/oplus/aiunit/vision/o3p;", "b", "Z", "c", "()Z", "Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "I", "f", "e", "g", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.x1k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastRealtimeUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchSportDisplayData data;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean active;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CastTrackPoint> trackPoints;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int startCountdownToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int trackCameraFitToken;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean frozenForEndWaiting;

    public SportCastRealtimeUiState() {
        this(null, false, null, 0, 0, false, 63, null);
    }

    public static /* synthetic */ SportCastRealtimeUiState b(SportCastRealtimeUiState sportCastRealtimeUiState, WatchSportDisplayData watchSportDisplayData, boolean z, List list, int i, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            watchSportDisplayData = sportCastRealtimeUiState.data;
        }
        if ((i3 & 2) != 0) {
            z = sportCastRealtimeUiState.active;
        }
        if ((i3 & 4) != 0) {
            list = sportCastRealtimeUiState.trackPoints;
        }
        if ((i3 & 8) != 0) {
            i = sportCastRealtimeUiState.startCountdownToken;
        }
        if ((i3 & 16) != 0) {
            i2 = sportCastRealtimeUiState.trackCameraFitToken;
        }
        if ((i3 & 32) != 0) {
            z2 = sportCastRealtimeUiState.frozenForEndWaiting;
        }
        int i4 = i2;
        boolean z3 = z2;
        return sportCastRealtimeUiState.a(watchSportDisplayData, z, list, i, i4, z3);
    }

    @NotNull
    public final SportCastRealtimeUiState a(@NotNull WatchSportDisplayData data, boolean active, @NotNull List<CastTrackPoint> trackPoints, int startCountdownToken, int trackCameraFitToken, boolean frozenForEndWaiting) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
        return new SportCastRealtimeUiState(data, active, trackPoints, startCountdownToken, trackCameraFitToken, frozenForEndWaiting);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final WatchSportDisplayData getData() {
        return this.data;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getFrozenForEndWaiting() {
        return this.frozenForEndWaiting;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastRealtimeUiState)) {
            return false;
        }
        SportCastRealtimeUiState sportCastRealtimeUiState = (SportCastRealtimeUiState) other;
        return Intrinsics.areEqual(this.data, sportCastRealtimeUiState.data) && this.active == sportCastRealtimeUiState.active && Intrinsics.areEqual(this.trackPoints, sportCastRealtimeUiState.trackPoints) && this.startCountdownToken == sportCastRealtimeUiState.startCountdownToken && this.trackCameraFitToken == sportCastRealtimeUiState.trackCameraFitToken && this.frozenForEndWaiting == sportCastRealtimeUiState.frozenForEndWaiting;
    }

    /* renamed from: f, reason: from getter */
    public final int getStartCountdownToken() {
        return this.startCountdownToken;
    }

    /* renamed from: g, reason: from getter */
    public final int getTrackCameraFitToken() {
        return this.trackCameraFitToken;
    }

    @NotNull
    public final List<CastTrackPoint> h() {
        return this.trackPoints;
    }

    public int hashCode() {
        return (((((((((this.data.hashCode() * 31) + Boolean.hashCode(this.active)) * 31) + this.trackPoints.hashCode()) * 31) + Integer.hashCode(this.startCountdownToken)) * 31) + Integer.hashCode(this.trackCameraFitToken)) * 31) + Boolean.hashCode(this.frozenForEndWaiting);
    }

    @NotNull
    public String toString() {
        return "SportCastRealtimeUiState(data=" + this.data + ", active=" + this.active + ", trackPoints=" + this.trackPoints + ", startCountdownToken=" + this.startCountdownToken + ", trackCameraFitToken=" + this.trackCameraFitToken + ", frozenForEndWaiting=" + this.frozenForEndWaiting + ")";
    }

    public SportCastRealtimeUiState(@NotNull WatchSportDisplayData data, boolean z, @NotNull List<CastTrackPoint> trackPoints, int i, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
        this.data = data;
        this.active = z;
        this.trackPoints = trackPoints;
        this.startCountdownToken = i;
        this.trackCameraFitToken = i2;
        this.frozenForEndWaiting = z2;
    }

    public /* synthetic */ SportCastRealtimeUiState(WatchSportDisplayData watchSportDisplayData, boolean z, List list, int i, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new WatchSportDisplayData(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null) : watchSportDisplayData, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z2);
    }
}
