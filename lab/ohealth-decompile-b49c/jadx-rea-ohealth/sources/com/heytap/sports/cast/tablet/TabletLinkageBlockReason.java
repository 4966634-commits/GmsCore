package com.heytap.sports.cast.tablet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/cast/tablet/TabletLinkageBlockReason;", "", "<init>", "(Ljava/lang/String;I)V", "OVERSEAS_MARKET_UNSUPPORTED", "PHONE_NOT_PAIRED", "ACCOUNT_MISMATCH", "FIRST_PAIR_NETWORK_UNAVAILABLE", "OUT_OF_BLE_SCAN_RANGE", "TABLET_ALREADY_RECORDING", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class TabletLinkageBlockReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabletLinkageBlockReason[] $VALUES;
    public static final TabletLinkageBlockReason OVERSEAS_MARKET_UNSUPPORTED = new TabletLinkageBlockReason("OVERSEAS_MARKET_UNSUPPORTED", 0);
    public static final TabletLinkageBlockReason PHONE_NOT_PAIRED = new TabletLinkageBlockReason("PHONE_NOT_PAIRED", 1);
    public static final TabletLinkageBlockReason ACCOUNT_MISMATCH = new TabletLinkageBlockReason("ACCOUNT_MISMATCH", 2);
    public static final TabletLinkageBlockReason FIRST_PAIR_NETWORK_UNAVAILABLE = new TabletLinkageBlockReason("FIRST_PAIR_NETWORK_UNAVAILABLE", 3);
    public static final TabletLinkageBlockReason OUT_OF_BLE_SCAN_RANGE = new TabletLinkageBlockReason("OUT_OF_BLE_SCAN_RANGE", 4);
    public static final TabletLinkageBlockReason TABLET_ALREADY_RECORDING = new TabletLinkageBlockReason("TABLET_ALREADY_RECORDING", 5);

    private static final /* synthetic */ TabletLinkageBlockReason[] $values() {
        return new TabletLinkageBlockReason[]{OVERSEAS_MARKET_UNSUPPORTED, PHONE_NOT_PAIRED, ACCOUNT_MISMATCH, FIRST_PAIR_NETWORK_UNAVAILABLE, OUT_OF_BLE_SCAN_RANGE, TABLET_ALREADY_RECORDING};
    }

    static {
        TabletLinkageBlockReason[] tabletLinkageBlockReasonArr$values = $values();
        $VALUES = tabletLinkageBlockReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabletLinkageBlockReasonArr$values);
    }

    private TabletLinkageBlockReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<TabletLinkageBlockReason> getEntries() {
        return $ENTRIES;
    }

    public static TabletLinkageBlockReason valueOf(String str) {
        return (TabletLinkageBlockReason) Enum.valueOf(TabletLinkageBlockReason.class, str);
    }

    public static TabletLinkageBlockReason[] values() {
        return (TabletLinkageBlockReason[]) $VALUES.clone();
    }
}
