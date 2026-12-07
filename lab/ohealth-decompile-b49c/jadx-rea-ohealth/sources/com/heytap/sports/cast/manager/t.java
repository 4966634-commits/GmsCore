package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.manager.v;
import com.heytap.sports.cast.watch.routing.CastControlAction;
import com.oplus.aiunit.vision.SportCastControlState;
import com.oplus.aiunit.vision.SportCastSyncResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u001dB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\f*\u00020\b2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a\"\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0017*\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"¨\u0006#"}, d2 = {"Lcom/heytap/sports/cast/manager/t;", "", "Lkotlin/Function0;", "", "clock", "pauseResumeStaleGraceMs", "<init>", "(Lkotlin/jvm/functions/Function0;J)V", "Lcom/oplus/aiunit/vision/f0k;", "current", "", "status", "Lcom/oplus/aiunit/vision/m3k;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/f0k;I)Lcom/oplus/aiunit/vision/m3k;", "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", Constants.EXTRA_INTENT_ACTION, "f", "(Lcom/oplus/aiunit/vision/f0k;Lcom/heytap/sports/cast/watch/routing/CastControlAction;)Lcom/oplus/aiunit/vision/m3k;", "g", "(Lcom/oplus/aiunit/vision/f0k;)Lcom/oplus/aiunit/vision/m3k;", "e", "d", "", "c", "(Lcom/oplus/aiunit/vision/f0k;I)Z", "", "Lcom/heytap/sports/cast/manager/v;", "effects", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/f0k;[Lcom/heytap/sports/cast/manager/v;)Lcom/oplus/aiunit/vision/m3k;", "b", "(I)Z", "Lkotlin/jvm/functions/Function0;", "J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class t {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Long> clock;

    /* renamed from: b, reason: from kotlin metadata */
    public final long pauseResumeStaleGraceMs;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CastControlAction.values().length];
            try {
                iArr[CastControlAction.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CastControlAction.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CastControlAction.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public t(@NotNull Function0<Long> clock, long j) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.pauseResumeStaleGraceMs = j;
    }

    public final SportCastSyncResult a(SportCastControlState sportCastControlState, v... vVarArr) {
        return new SportCastSyncResult(sportCastControlState, ArraysKt.toList(vVarArr));
    }

    public final boolean b(int i) {
        return i == 0 || i == 1;
    }

    public final boolean c(@NotNull SportCastControlState current, int status) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (current.getPhonePauseResumeAppliedAtMs() <= 0) {
            return false;
        }
        long jLongValue = this.clock.invoke().longValue() - current.getPhonePauseResumeAppliedAtMs();
        return 0 <= jLongValue && jLongValue < this.pauseResumeStaleGraceMs && ((current.getIsPaused() && status == 0) || (!current.getIsPaused() && status == 1));
    }

    @NotNull
    public final SportCastSyncResult d(@NotNull SportCastControlState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return a(current.a(false, false, -1, SportCastEndState.NONE, true, true, 0L), v.b.a);
    }

    @NotNull
    public final SportCastSyncResult e(@NotNull SportCastControlState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return a(SportCastControlState.b(current, false, false, 0, SportCastEndState.NONE, true, false, 0L, 103, null), v.e.a);
    }

    @NotNull
    public final SportCastSyncResult f(@NotNull SportCastControlState current, @NotNull CastControlAction action) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(action, "action");
        if (current.getTerminalLatched()) {
            return a(current, new v[0]);
        }
        int i = b.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            return a(SportCastControlState.b(current, false, true, 1, null, false, false, this.clock.invoke().longValue(), 57, null), v.d.a, new v.BroadcastControlStateApplied(true));
        }
        if (i == 2) {
            return a(SportCastControlState.b(current, false, false, 0, null, false, false, this.clock.invoke().longValue(), 57, null), v.d.a, new v.BroadcastControlStateApplied(false));
        }
        if (i == 3) {
            return current.getEndState() != SportCastEndState.NONE ? a(current, new v[0]) : a(SportCastControlState.b(current, false, false, -1, SportCastEndState.WAITING_RECORD, false, true, 0L, 64, null), v.c.a);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final SportCastSyncResult g(@NotNull SportCastControlState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return a(current.a(false, false, -1, SportCastEndState.NONE, false, false, 0L), new v[0]);
    }

    @NotNull
    public final SportCastSyncResult h(@NotNull SportCastControlState current, int status) {
        int i;
        SportCastControlState sportCastControlStateB;
        Intrinsics.checkNotNullParameter(current, "current");
        if (status == -1) {
            return a(current, new v[0]);
        }
        if (current.getTerminalLatched() && (b(status) || status == 2)) {
            return a(current, new v[0]);
        }
        if (c(current, status)) {
            return a(current, new v[0]);
        }
        if (status == current.getLastSportStatus() && (!b(status) || !current.getSuppressEndWaitingAfterInvalid())) {
            return a(current, new v[0]);
        }
        if (status == 2) {
            return a(SportCastControlState.b(current, false, false, status, SportCastEndState.WAITING_RECORD, false, true, 0L, 64, null), v.c.a);
        }
        if (status == 0) {
            i = status;
            sportCastControlStateB = SportCastControlState.b(current, true, false, i, null, false, false, 0L, 104, null);
        } else if (status != 1) {
            sportCastControlStateB = SportCastControlState.b(current, false, false, status, null, false, false, 0L, 123, null);
            i = status;
        } else {
            i = status;
            sportCastControlStateB = SportCastControlState.b(current, true, true, i, null, false, false, 0L, 104, null);
        }
        return (i == 0 || i == 1) ? a(sportCastControlStateB, v.d.a, new v.BroadcastControlStateApplied(sportCastControlStateB.getIsPaused())) : a(sportCastControlStateB, new v[0]);
    }
}
