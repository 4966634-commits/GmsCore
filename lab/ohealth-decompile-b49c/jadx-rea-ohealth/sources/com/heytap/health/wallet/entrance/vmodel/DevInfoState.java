package com.heytap.health.wallet.entrance.vmodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/wallet/entrance/vmodel/DevInfoState;", "", "<init>", "(Ljava/lang/String;I)V", "INIT", "NORMAL", "DISABLED", "FAILED", "SUCCESS", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DevInfoState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DevInfoState[] $VALUES;
    public static final DevInfoState INIT = new DevInfoState("INIT", 0);
    public static final DevInfoState NORMAL = new DevInfoState("NORMAL", 1);
    public static final DevInfoState DISABLED = new DevInfoState("DISABLED", 2);
    public static final DevInfoState FAILED = new DevInfoState("FAILED", 3);
    public static final DevInfoState SUCCESS = new DevInfoState("SUCCESS", 4);

    private static final /* synthetic */ DevInfoState[] $values() {
        return new DevInfoState[]{INIT, NORMAL, DISABLED, FAILED, SUCCESS};
    }

    static {
        DevInfoState[] devInfoStateArr$values = $values();
        $VALUES = devInfoStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(devInfoStateArr$values);
    }

    private DevInfoState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DevInfoState> getEntries() {
        return $ENTRIES;
    }

    public static DevInfoState valueOf(String str) {
        return (DevInfoState) Enum.valueOf(DevInfoState.class, str);
    }

    public static DevInfoState[] values() {
        return (DevInfoState[]) $VALUES.clone();
    }
}
