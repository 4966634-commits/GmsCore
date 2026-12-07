package com.heytap.sports.cast.phone;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneCastUiState;", "", "<init>", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.RUNNING, "PAUSED", "ENDED", LanConstants.STATE_IDLE, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneCastUiState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhoneCastUiState[] $VALUES;
    public static final PhoneCastUiState RUNNING = new PhoneCastUiState(DebugCoroutineInfoImplKt.RUNNING, 0);
    public static final PhoneCastUiState PAUSED = new PhoneCastUiState("PAUSED", 1);
    public static final PhoneCastUiState ENDED = new PhoneCastUiState("ENDED", 2);
    public static final PhoneCastUiState IDLE = new PhoneCastUiState(LanConstants.STATE_IDLE, 3);

    private static final /* synthetic */ PhoneCastUiState[] $values() {
        return new PhoneCastUiState[]{RUNNING, PAUSED, ENDED, IDLE};
    }

    static {
        PhoneCastUiState[] phoneCastUiStateArr$values = $values();
        $VALUES = phoneCastUiStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(phoneCastUiStateArr$values);
    }

    private PhoneCastUiState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PhoneCastUiState> getEntries() {
        return $ENTRIES;
    }

    public static PhoneCastUiState valueOf(String str) {
        return (PhoneCastUiState) Enum.valueOf(PhoneCastUiState.class, str);
    }

    public static PhoneCastUiState[] values() {
        return (PhoneCastUiState[]) $VALUES.clone();
    }
}
