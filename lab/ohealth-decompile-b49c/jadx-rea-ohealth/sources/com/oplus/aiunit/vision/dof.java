package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.heytap.sports.realtimeui.RealtimePhase;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0015J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/dof;", "", "<init>", "()V", "Lcom/heytap/sports/realtimeui/RealtimePhase;", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/heytap/sports/realtimeui/RealtimeAction;", "e", "(Lcom/heytap/sports/realtimeui/RealtimePhase;)Lcom/heytap/sports/realtimeui/RealtimeAction;", "Lcom/oplus/aiunit/vision/fof;", "state", Constants.EXTRA_INTENT_ACTION, "", "d", "(Lcom/oplus/aiunit/vision/fof;Lcom/heytap/sports/realtimeui/RealtimeAction;)Z", "", "availableActions", "f", "(Ljava/util/Set;)Lcom/heytap/sports/realtimeui/RealtimeAction;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/fof;)Ljava/util/List;", "c", "rows", "b", "(Lcom/oplus/aiunit/vision/fof;Ljava/util/List;)Ljava/util/List;", "Ljava/util/Set;", "contextActions", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeControlPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeControlPolicy.kt\ncom/heytap/sports/realtimeui/RealtimeControlPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n865#2,2:108\n*S KotlinDebug\n*F\n+ 1 RealtimeControlPolicy.kt\ncom/heytap/sports/realtimeui/RealtimeControlPolicy\n*L\n44#1:108,2\n*E\n"})
/* loaded from: classes7.dex */
public final class dof {

    @NotNull
    public static final dof a = new dof();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<RealtimeAction> contextActions = SetsKt.setOf((Object[]) new RealtimeAction[]{RealtimeAction.OPEN_SETTINGS, RealtimeAction.STOP_LOCAL_DISPLAY});
    public static final int c = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[RealtimePhase.values().length];
            try {
                iArr[RealtimePhase.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RealtimePhase.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RealtimePhase.END_FLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RealtimePhase.DISCONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RealtimeAction.values().length];
            try {
                iArr2[RealtimeAction.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RealtimeAction.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RealtimeAction.REQUEST_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public final List<RealtimeAction> a(@NotNull RealtimeControlState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getPanelState() == RealtimePanelState.LOCKED) {
            return b(state, CollectionsKt.listOf(RealtimeAction.UNLOCK_INTERACTION));
        }
        RealtimeAction realtimeActionE = e(state.getDisplayPhase());
        return realtimeActionE == null ? CollectionsKt.emptyList() : b(state, CollectionsKt.listOf((Object[]) new RealtimeAction[]{RealtimeAction.LOCK_INTERACTION, realtimeActionE, RealtimeAction.SWITCH_TO_FLOAT}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<RealtimeAction> b(RealtimeControlState state, List<? extends RealtimeAction> rows) {
        return state.c().containsAll(rows) ? rows : CollectionsKt.emptyList();
    }

    @NotNull
    public final List<RealtimeAction> c(@NotNull RealtimeControlState state) {
        RealtimeAction realtimeActionF;
        Intrinsics.checkNotNullParameter(state, "state");
        RealtimeAction realtimeActionE = e(state.getDisplayPhase());
        if (realtimeActionE != null && (realtimeActionF = f(state.c())) != null) {
            return b(state, CollectionsKt.listOf((Object[]) new RealtimeAction[]{realtimeActionE, state.getPanelState() == RealtimePanelState.LOCKED ? RealtimeAction.UNLOCK_INTERACTION : RealtimeAction.LOCK_INTERACTION, RealtimeAction.SWITCH_TO_FLOAT, realtimeActionF, RealtimeAction.REQUEST_END}));
        }
        return CollectionsKt.emptyList();
    }

    public final boolean d(@NotNull RealtimeControlState state, @NotNull RealtimeAction action) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (state.getPhase() == RealtimePhase.END_FLOW || !state.c().contains(action)) {
            return false;
        }
        if (state.getPhase() == RealtimePhase.DISCONNECTED) {
            RealtimeAction realtimeAction = RealtimeAction.STOP_LOCAL_DISPLAY;
            return action == realtimeAction && state.getPendingAction() != realtimeAction;
        }
        if (state.getPendingAction() != null) {
            return false;
        }
        int i = a.$EnumSwitchMapping$1[action.ordinal()];
        return i != 1 ? i != 2 ? i != 3 || state.getPhase() == RealtimePhase.RUNNING || state.getPhase() == RealtimePhase.PAUSED : state.getPhase() == RealtimePhase.PAUSED : state.getPhase() == RealtimePhase.RUNNING;
    }

    @Nullable
    public final RealtimeAction e(@NotNull RealtimePhase phase) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        int i = a.$EnumSwitchMapping$0[phase.ordinal()];
        if (i == 1) {
            return RealtimeAction.PAUSE;
        }
        if (i == 2) {
            return RealtimeAction.RESUME;
        }
        if (i == 3 || i == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final RealtimeAction f(@NotNull Set<? extends RealtimeAction> availableActions) {
        Intrinsics.checkNotNullParameter(availableActions, "availableActions");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : availableActions) {
            if (contextActions.contains((RealtimeAction) obj)) {
                linkedHashSet.add(obj);
            }
        }
        return (RealtimeAction) CollectionsKt.singleOrNull(linkedHashSet);
    }
}
