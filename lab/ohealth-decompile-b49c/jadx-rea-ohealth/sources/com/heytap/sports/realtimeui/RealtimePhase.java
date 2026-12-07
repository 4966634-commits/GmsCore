package com.heytap.sports.realtimeui;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimePhase;", "", "<init>", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.RUNNING, "PAUSED", "END_FLOW", LanConstants.STATE_DISCONNECTED, "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimePhase {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimePhase[] $VALUES;
    public static final RealtimePhase RUNNING = new RealtimePhase(DebugCoroutineInfoImplKt.RUNNING, 0);
    public static final RealtimePhase PAUSED = new RealtimePhase("PAUSED", 1);
    public static final RealtimePhase END_FLOW = new RealtimePhase("END_FLOW", 2);
    public static final RealtimePhase DISCONNECTED = new RealtimePhase(LanConstants.STATE_DISCONNECTED, 3);

    private static final /* synthetic */ RealtimePhase[] $values() {
        return new RealtimePhase[]{RUNNING, PAUSED, END_FLOW, DISCONNECTED};
    }

    static {
        RealtimePhase[] realtimePhaseArr$values = $values();
        $VALUES = realtimePhaseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimePhaseArr$values);
    }

    private RealtimePhase(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimePhase> getEntries() {
        return $ENTRIES;
    }

    public static RealtimePhase valueOf(String str) {
        return (RealtimePhase) Enum.valueOf(RealtimePhase.class, str);
    }

    public static RealtimePhase[] values() {
        return (RealtimePhase[]) $VALUES.clone();
    }
}
