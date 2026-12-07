package com.heytap.sports.cast.realtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.a;
import com.oplus.aiunit.vision.SportDistanceCalibrationEndResult;
import com.oplus.aiunit.vision.SportEndCalibrationSelection;
import com.oplus.aiunit.vision.SportEndCalibrationSpec;
import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\fJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\fJ\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\fJ\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\fJ#\u0010\u001c\u001a\u00020\b2\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019\"\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0011\u0010,\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b'\u0010+¨\u0006."}, d2 = {"Lcom/heytap/sports/cast/realtime/SportDistanceCalibrationEndCoordinator;", "", "", "timeoutMs", "<init>", "(J)V", "Lcom/oplus/aiunit/vision/t8k;", "spec", "Lcom/oplus/aiunit/vision/j8k;", "g", "(Lcom/oplus/aiunit/vision/t8k;)Lcom/oplus/aiunit/vision/j8k;", "j", "()Lcom/oplus/aiunit/vision/j8k;", "watchInitiatedSpec", CmcdData.OBJECT_TYPE_MANIFEST, "k", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/s8k;", "selection", "f", "(Lcom/oplus/aiunit/vision/s8k;)Lcom/oplus/aiunit/vision/j8k;", "e", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Lcom/heytap/sports/cast/realtime/a;", "effects", "c", "([Lcom/heytap/sports/cast/realtime/a;)Lcom/oplus/aiunit/vision/j8k;", "", "b", "()V", "J", "Lcom/heytap/sports/cast/realtime/SportDistanceCalibrationEndCoordinator$Phase;", "Lcom/heytap/sports/cast/realtime/SportDistanceCalibrationEndCoordinator$Phase;", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/oplus/aiunit/vision/t8k;", "pendingSpec", "d", "Lcom/oplus/aiunit/vision/s8k;", "pendingSelection", "", "()Z", "waitingForCalibration", "Phase", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportDistanceCalibrationEndCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportDistanceCalibrationEndCoordinator.kt\ncom/heytap/sports/cast/realtime/SportDistanceCalibrationEndCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
/* loaded from: classes7.dex */
public final class SportDistanceCalibrationEndCoordinator {

    /* renamed from: a, reason: from kotlin metadata */
    public final long timeoutMs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Phase phase = Phase.IDLE;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public SportEndCalibrationSpec pendingSpec;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public SportEndCalibrationSelection pendingSelection;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/realtime/SportDistanceCalibrationEndCoordinator$Phase;", "", "<init>", "(Ljava/lang/String;I)V", LanConstants.STATE_IDLE, "PRE_END_IN_FLIGHT", "CALIBRATING", "FINAL_END_IN_FLIGHT", "REJECTED_BY_WATCH", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Phase {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Phase[] $VALUES;
        public static final Phase IDLE = new Phase(LanConstants.STATE_IDLE, 0);
        public static final Phase PRE_END_IN_FLIGHT = new Phase("PRE_END_IN_FLIGHT", 1);
        public static final Phase CALIBRATING = new Phase("CALIBRATING", 2);
        public static final Phase FINAL_END_IN_FLIGHT = new Phase("FINAL_END_IN_FLIGHT", 3);
        public static final Phase REJECTED_BY_WATCH = new Phase("REJECTED_BY_WATCH", 4);

        private static final /* synthetic */ Phase[] $values() {
            return new Phase[]{IDLE, PRE_END_IN_FLIGHT, CALIBRATING, FINAL_END_IN_FLIGHT, REJECTED_BY_WATCH};
        }

        static {
            Phase[] phaseArr$values = $values();
            $VALUES = phaseArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(phaseArr$values);
        }

        private Phase(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.PRE_END_IN_FLIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Phase.CALIBRATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Phase.FINAL_END_IN_FLIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Phase.REJECTED_BY_WATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SportDistanceCalibrationEndCoordinator(long j) {
        this.timeoutMs = j;
    }

    @NotNull
    public final SportDistanceCalibrationEndResult a() {
        if (this.phase == Phase.IDLE) {
            return new SportDistanceCalibrationEndResult(null, 1, null);
        }
        b();
        return c(a.C0482a.a, a.b.a);
    }

    public final void b() {
        this.phase = Phase.IDLE;
        this.pendingSpec = null;
        this.pendingSelection = null;
    }

    public final SportDistanceCalibrationEndResult c(com.heytap.sports.cast.realtime.a... effects) {
        return new SportDistanceCalibrationEndResult(ArraysKt.toList(effects));
    }

    public final boolean d() {
        Phase phase = this.phase;
        return phase == Phase.PRE_END_IN_FLIGHT || phase == Phase.CALIBRATING || phase == Phase.FINAL_END_IN_FLIGHT;
    }

    @NotNull
    public final SportDistanceCalibrationEndResult e() {
        if (this.phase != Phase.CALIBRATING) {
            return new SportDistanceCalibrationEndResult(null, 1, null);
        }
        this.phase = Phase.FINAL_END_IN_FLIGHT;
        this.pendingSelection = null;
        return c(a.b.a, new a.SendEndWithCalibration(null));
    }

    @NotNull
    public final SportDistanceCalibrationEndResult f(@Nullable SportEndCalibrationSelection selection) {
        if (this.phase != Phase.CALIBRATING) {
            return new SportDistanceCalibrationEndResult(null, 1, null);
        }
        this.phase = Phase.FINAL_END_IN_FLIGHT;
        this.pendingSelection = selection;
        return c(a.C0482a.a, a.b.a, new a.SendEndWithCalibration(selection));
    }

    @NotNull
    public final SportDistanceCalibrationEndResult g(@Nullable SportEndCalibrationSpec spec) {
        if (d()) {
            return new SportDistanceCalibrationEndResult(null, 1, null);
        }
        if (spec == null) {
            return c(a.f.a);
        }
        this.phase = Phase.PRE_END_IN_FLIGHT;
        this.pendingSpec = spec;
        this.pendingSelection = null;
        return c(a.C0482a.a, a.e.a);
    }

    @NotNull
    public final SportDistanceCalibrationEndResult h() {
        if (this.phase != Phase.FINAL_END_IN_FLIGHT) {
            return new SportDistanceCalibrationEndResult(null, 1, null);
        }
        b();
        return new SportDistanceCalibrationEndResult(null, 1, null);
    }

    @NotNull
    public final SportDistanceCalibrationEndResult i() {
        SportEndCalibrationSpec sportEndCalibrationSpecB;
        SportEndCalibrationSpec sportEndCalibrationSpec = this.pendingSpec;
        if (sportEndCalibrationSpec != null && this.phase == Phase.FINAL_END_IN_FLIGHT) {
            SportEndCalibrationSelection sportEndCalibrationSelection = this.pendingSelection;
            if (sportEndCalibrationSelection != null) {
                SportEndCalibrationSelection sportEndCalibrationSelection2 = sportEndCalibrationSelection.getType() == sportEndCalibrationSpec.getType() ? sportEndCalibrationSelection : null;
                if (sportEndCalibrationSelection2 != null && (sportEndCalibrationSpecB = SportEndCalibrationSpec.b(sportEndCalibrationSpec, null, sportEndCalibrationSelection2.getValue(), 0, 0, 0, 29, null)) != null) {
                    sportEndCalibrationSpec = sportEndCalibrationSpecB;
                }
            }
            this.phase = Phase.CALIBRATING;
            this.pendingSpec = sportEndCalibrationSpec;
            return c(a.C0482a.a, new a.ShowCalibrationDialog(sportEndCalibrationSpec), new a.ScheduleAutoEnd(this.timeoutMs));
        }
        return new SportDistanceCalibrationEndResult(null, 1, null);
    }

    @NotNull
    public final SportDistanceCalibrationEndResult j() {
        return new SportDistanceCalibrationEndResult(null, 1, null);
    }

    @NotNull
    public final SportDistanceCalibrationEndResult k() {
        if (this.phase != Phase.PRE_END_IN_FLIGHT) {
            return new SportDistanceCalibrationEndResult(null, 1, null);
        }
        b();
        return c(a.C0482a.a, a.b.a);
    }

    @NotNull
    public final SportDistanceCalibrationEndResult l() {
        this.pendingSpec = null;
        this.pendingSelection = null;
        this.phase = Phase.REJECTED_BY_WATCH;
        return c(a.C0482a.a, a.b.a);
    }

    @NotNull
    public final SportDistanceCalibrationEndResult m(@Nullable SportEndCalibrationSpec watchInitiatedSpec) {
        int i = a.$EnumSwitchMapping$0[this.phase.ordinal()];
        if (i == 1) {
            watchInitiatedSpec = this.pendingSpec;
        } else if (i != 2) {
            if (i != 3 && i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            watchInitiatedSpec = null;
        }
        if (watchInitiatedSpec == null) {
            return new SportDistanceCalibrationEndResult(null, 1, null);
        }
        this.pendingSpec = watchInitiatedSpec;
        this.pendingSelection = null;
        this.phase = Phase.CALIBRATING;
        return c(new a.ShowCalibrationDialog(watchInitiatedSpec), new a.ScheduleAutoEnd(this.timeoutMs));
    }
}
