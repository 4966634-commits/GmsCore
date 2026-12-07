package com.oplus.pantaconnect.sdk.connectionservice.connection;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/P2pStatus;", "", "(Ljava/lang/String;I)V", LanConstants.STATE_IDLE, "WLAN_UNAVAILABLE", "REMOTE_WLAN_UNAVAILABLE", "WLAN_TETHERING_ON", "REMOTE_WLAN_TETHERING_ON", "EXTERNAL_P2P_USED", "INTERNAL_P2P_USED", "REMOTE_EXTERNAL_P2P_USED", "REMOTE_INTERNAL_P2P_USED", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class P2pStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ P2pStatus[] $VALUES;
    public static final P2pStatus IDLE = new P2pStatus(LanConstants.STATE_IDLE, 0);
    public static final P2pStatus WLAN_UNAVAILABLE = new P2pStatus("WLAN_UNAVAILABLE", 1);
    public static final P2pStatus REMOTE_WLAN_UNAVAILABLE = new P2pStatus("REMOTE_WLAN_UNAVAILABLE", 2);
    public static final P2pStatus WLAN_TETHERING_ON = new P2pStatus("WLAN_TETHERING_ON", 3);
    public static final P2pStatus REMOTE_WLAN_TETHERING_ON = new P2pStatus("REMOTE_WLAN_TETHERING_ON", 4);
    public static final P2pStatus EXTERNAL_P2P_USED = new P2pStatus("EXTERNAL_P2P_USED", 5);
    public static final P2pStatus INTERNAL_P2P_USED = new P2pStatus("INTERNAL_P2P_USED", 6);
    public static final P2pStatus REMOTE_EXTERNAL_P2P_USED = new P2pStatus("REMOTE_EXTERNAL_P2P_USED", 7);
    public static final P2pStatus REMOTE_INTERNAL_P2P_USED = new P2pStatus("REMOTE_INTERNAL_P2P_USED", 8);

    private static final /* synthetic */ P2pStatus[] $values() {
        return new P2pStatus[]{IDLE, WLAN_UNAVAILABLE, REMOTE_WLAN_UNAVAILABLE, WLAN_TETHERING_ON, REMOTE_WLAN_TETHERING_ON, EXTERNAL_P2P_USED, INTERNAL_P2P_USED, REMOTE_EXTERNAL_P2P_USED, REMOTE_INTERNAL_P2P_USED};
    }

    static {
        P2pStatus[] p2pStatusArr$values = $values();
        $VALUES = p2pStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(p2pStatusArr$values);
    }

    private P2pStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<P2pStatus> getEntries() {
        return $ENTRIES;
    }

    public static P2pStatus valueOf(String str) {
        return (P2pStatus) Enum.valueOf(P2pStatus.class, str);
    }

    public static P2pStatus[] values() {
        return (P2pStatus[]) $VALUES.clone();
    }
}
