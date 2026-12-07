package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.EndConfirmDecision;
import com.heytap.sports.cast.watch.protocol.WatchCastState;
import com.heytap.sports.cast.watch.protocol.WatchSportLifecycleState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b \u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/r3p;", "", "Lcom/oplus/aiunit/vision/wok;", "session", "Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;", "lifecycleState", "Lcom/heytap/sports/cast/watch/protocol/WatchCastState;", "castState", "Lcom/oplus/aiunit/vision/nx6;", "endRejection", "Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;", "endConfirmDecision", "<init>", "(Lcom/oplus/aiunit/vision/wok;Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;Lcom/heytap/sports/cast/watch/protocol/WatchCastState;Lcom/oplus/aiunit/vision/nx6;Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wok;", "e", "()Lcom/oplus/aiunit/vision/wok;", "b", "Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;", "d", "()Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;", "c", "Lcom/heytap/sports/cast/watch/protocol/WatchCastState;", "()Lcom/heytap/sports/cast/watch/protocol/WatchCastState;", "Lcom/oplus/aiunit/vision/nx6;", "()Lcom/oplus/aiunit/vision/nx6;", "Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;", "()Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.r3p, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class WatchSportStatusNotify {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportSessionStartSnapshot session;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchSportLifecycleState lifecycleState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchCastState castState;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final EndRejection endRejection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final EndConfirmDecision endConfirmDecision;

    public WatchSportStatusNotify(@NotNull SportSessionStartSnapshot session, @NotNull WatchSportLifecycleState lifecycleState, @NotNull WatchCastState castState, @Nullable EndRejection endRejection, @Nullable EndConfirmDecision endConfirmDecision) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        Intrinsics.checkNotNullParameter(castState, "castState");
        this.session = session;
        this.lifecycleState = lifecycleState;
        this.castState = castState;
        this.endRejection = endRejection;
        this.endConfirmDecision = endConfirmDecision;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final WatchCastState getCastState() {
        return this.castState;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final EndConfirmDecision getEndConfirmDecision() {
        return this.endConfirmDecision;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final EndRejection getEndRejection() {
        return this.endRejection;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final WatchSportLifecycleState getLifecycleState() {
        return this.lifecycleState;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SportSessionStartSnapshot getSession() {
        return this.session;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchSportStatusNotify)) {
            return false;
        }
        WatchSportStatusNotify watchSportStatusNotify = (WatchSportStatusNotify) other;
        return Intrinsics.areEqual(this.session, watchSportStatusNotify.session) && this.lifecycleState == watchSportStatusNotify.lifecycleState && this.castState == watchSportStatusNotify.castState && Intrinsics.areEqual(this.endRejection, watchSportStatusNotify.endRejection) && this.endConfirmDecision == watchSportStatusNotify.endConfirmDecision;
    }

    public int hashCode() {
        int iHashCode = ((((this.session.hashCode() * 31) + this.lifecycleState.hashCode()) * 31) + this.castState.hashCode()) * 31;
        EndRejection endRejection = this.endRejection;
        int iHashCode2 = (iHashCode + (endRejection == null ? 0 : endRejection.hashCode())) * 31;
        EndConfirmDecision endConfirmDecision = this.endConfirmDecision;
        return iHashCode2 + (endConfirmDecision != null ? endConfirmDecision.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WatchSportStatusNotify(session=" + this.session + ", lifecycleState=" + this.lifecycleState + ", castState=" + this.castState + ", endRejection=" + this.endRejection + ", endConfirmDecision=" + this.endConfirmDecision + ")";
    }
}
