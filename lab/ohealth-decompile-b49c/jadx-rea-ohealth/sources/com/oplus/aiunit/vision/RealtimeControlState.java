package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.heytap.sports.realtimeui.RealtimePhase;
import com.heytap.sports.realtimeui.RealtimeSurface;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J`\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b)\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/fof;", "", "Lcom/heytap/sports/realtimeui/RealtimePhase;", TypedValues.CycleType.S_WAVE_PHASE, "displayPhase", "Lcom/heytap/sports/realtimeui/RealtimePanelState;", "panelState", "Lcom/heytap/sports/realtimeui/RealtimeSurface;", "surface", "", "Lcom/heytap/sports/realtimeui/RealtimeAction;", "availableActions", "pendingAction", "", "holdProgressOverride", "<init>", "(Lcom/heytap/sports/realtimeui/RealtimePhase;Lcom/heytap/sports/realtimeui/RealtimePhase;Lcom/heytap/sports/realtimeui/RealtimePanelState;Lcom/heytap/sports/realtimeui/RealtimeSurface;Ljava/util/Set;Lcom/heytap/sports/realtimeui/RealtimeAction;Ljava/lang/Float;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/realtimeui/RealtimePhase;Lcom/heytap/sports/realtimeui/RealtimePhase;Lcom/heytap/sports/realtimeui/RealtimePanelState;Lcom/heytap/sports/realtimeui/RealtimeSurface;Ljava/util/Set;Lcom/heytap/sports/realtimeui/RealtimeAction;Ljava/lang/Float;)Lcom/oplus/aiunit/vision/fof;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/sports/realtimeui/RealtimePhase;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/sports/realtimeui/RealtimePhase;", "b", "d", "c", "Lcom/heytap/sports/realtimeui/RealtimePanelState;", "f", "()Lcom/heytap/sports/realtimeui/RealtimePanelState;", "Lcom/heytap/sports/realtimeui/RealtimeSurface;", "getSurface", "()Lcom/heytap/sports/realtimeui/RealtimeSurface;", "e", "Ljava/util/Set;", "()Ljava/util/Set;", "Lcom/heytap/sports/realtimeui/RealtimeAction;", "g", "()Lcom/heytap/sports/realtimeui/RealtimeAction;", "Ljava/lang/Float;", "()Ljava/lang/Float;", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeControlState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimePhase phase;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimePhase displayPhase;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimePanelState panelState;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeSurface surface;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<RealtimeAction> availableActions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final RealtimeAction pendingAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float holdProgressOverride;

    /* JADX WARN: Multi-variable type inference failed */
    public RealtimeControlState(@NotNull RealtimePhase phase, @NotNull RealtimePhase displayPhase, @NotNull RealtimePanelState panelState, @NotNull RealtimeSurface surface, @NotNull Set<? extends RealtimeAction> availableActions, @Nullable RealtimeAction realtimeAction, @Nullable Float f) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(displayPhase, "displayPhase");
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(availableActions, "availableActions");
        this.phase = phase;
        this.displayPhase = displayPhase;
        this.panelState = panelState;
        this.surface = surface;
        this.availableActions = availableActions;
        this.pendingAction = realtimeAction;
        this.holdProgressOverride = f;
        if (f != null && !RangesKt.rangeTo(0.0f, 1.0f).contains(f)) {
            throw new IllegalArgumentException("holdProgressOverride must be between 0 and 1");
        }
    }

    public static /* synthetic */ RealtimeControlState b(RealtimeControlState realtimeControlState, RealtimePhase realtimePhase, RealtimePhase realtimePhase2, RealtimePanelState realtimePanelState, RealtimeSurface realtimeSurface, Set set, RealtimeAction realtimeAction, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            realtimePhase = realtimeControlState.phase;
        }
        if ((i & 2) != 0) {
            realtimePhase2 = realtimeControlState.displayPhase;
        }
        if ((i & 4) != 0) {
            realtimePanelState = realtimeControlState.panelState;
        }
        if ((i & 8) != 0) {
            realtimeSurface = realtimeControlState.surface;
        }
        if ((i & 16) != 0) {
            set = realtimeControlState.availableActions;
        }
        if ((i & 32) != 0) {
            realtimeAction = realtimeControlState.pendingAction;
        }
        if ((i & 64) != 0) {
            f = realtimeControlState.holdProgressOverride;
        }
        RealtimeAction realtimeAction2 = realtimeAction;
        Float f2 = f;
        Set set2 = set;
        RealtimePanelState realtimePanelState2 = realtimePanelState;
        return realtimeControlState.a(realtimePhase, realtimePhase2, realtimePanelState2, realtimeSurface, set2, realtimeAction2, f2);
    }

    @NotNull
    public final RealtimeControlState a(@NotNull RealtimePhase phase, @NotNull RealtimePhase displayPhase, @NotNull RealtimePanelState panelState, @NotNull RealtimeSurface surface, @NotNull Set<? extends RealtimeAction> availableActions, @Nullable RealtimeAction pendingAction, @Nullable Float holdProgressOverride) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(displayPhase, "displayPhase");
        Intrinsics.checkNotNullParameter(panelState, "panelState");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(availableActions, "availableActions");
        return new RealtimeControlState(phase, displayPhase, panelState, surface, availableActions, pendingAction, holdProgressOverride);
    }

    @NotNull
    public final Set<RealtimeAction> c() {
        return this.availableActions;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final RealtimePhase getDisplayPhase() {
        return this.displayPhase;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Float getHoldProgressOverride() {
        return this.holdProgressOverride;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeControlState)) {
            return false;
        }
        RealtimeControlState realtimeControlState = (RealtimeControlState) other;
        return this.phase == realtimeControlState.phase && this.displayPhase == realtimeControlState.displayPhase && this.panelState == realtimeControlState.panelState && this.surface == realtimeControlState.surface && Intrinsics.areEqual(this.availableActions, realtimeControlState.availableActions) && this.pendingAction == realtimeControlState.pendingAction && Intrinsics.areEqual((Object) this.holdProgressOverride, (Object) realtimeControlState.holdProgressOverride);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final RealtimePanelState getPanelState() {
        return this.panelState;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final RealtimeAction getPendingAction() {
        return this.pendingAction;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final RealtimePhase getPhase() {
        return this.phase;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.phase.hashCode() * 31) + this.displayPhase.hashCode()) * 31) + this.panelState.hashCode()) * 31) + this.surface.hashCode()) * 31) + this.availableActions.hashCode()) * 31;
        RealtimeAction realtimeAction = this.pendingAction;
        int iHashCode2 = (iHashCode + (realtimeAction == null ? 0 : realtimeAction.hashCode())) * 31;
        Float f = this.holdProgressOverride;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RealtimeControlState(phase=" + this.phase + ", displayPhase=" + this.displayPhase + ", panelState=" + this.panelState + ", surface=" + this.surface + ", availableActions=" + this.availableActions + ", pendingAction=" + this.pendingAction + ", holdProgressOverride=" + this.holdProgressOverride + ")";
    }

    public /* synthetic */ RealtimeControlState(RealtimePhase realtimePhase, RealtimePhase realtimePhase2, RealtimePanelState realtimePanelState, RealtimeSurface realtimeSurface, Set set, RealtimeAction realtimeAction, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(realtimePhase, (i & 2) != 0 ? realtimePhase : realtimePhase2, realtimePanelState, realtimeSurface, set, (i & 32) != 0 ? null : realtimeAction, (i & 64) != 0 ? null : f);
    }
}
