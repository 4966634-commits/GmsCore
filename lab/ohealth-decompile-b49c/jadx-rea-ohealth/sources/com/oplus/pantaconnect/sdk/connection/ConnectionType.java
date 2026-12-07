package com.oplus.pantaconnect.sdk.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "GATT", "SPP", "SPP_INSECURE", "P2P", "WLAN", "USB", "RTC_CONNECT", "NONE", "NETWORK_SETUP", "TV_WLAN_P2P", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ConnectionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ConnectionType[] $VALUES;
    private final int type;
    public static final ConnectionType GATT = new ConnectionType("GATT", 0, 4);
    public static final ConnectionType SPP = new ConnectionType("SPP", 1, 1);
    public static final ConnectionType SPP_INSECURE = new ConnectionType("SPP_INSECURE", 2, 32);
    public static final ConnectionType P2P = new ConnectionType("P2P", 3, 2);
    public static final ConnectionType WLAN = new ConnectionType("WLAN", 4, 16);
    public static final ConnectionType USB = new ConnectionType("USB", 5, 128);
    public static final ConnectionType RTC_CONNECT = new ConnectionType("RTC_CONNECT", 6, 64);
    public static final ConnectionType NONE = new ConnectionType("NONE", 7, 0);
    public static final ConnectionType NETWORK_SETUP = new ConnectionType("NETWORK_SETUP", 8, 8);
    public static final ConnectionType TV_WLAN_P2P = new ConnectionType("TV_WLAN_P2P", 9, 18);

    private static final /* synthetic */ ConnectionType[] $values() {
        return new ConnectionType[]{GATT, SPP, SPP_INSECURE, P2P, WLAN, USB, RTC_CONNECT, NONE, NETWORK_SETUP, TV_WLAN_P2P};
    }

    static {
        ConnectionType[] connectionTypeArr$values = $values();
        $VALUES = connectionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(connectionTypeArr$values);
    }

    private ConnectionType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<ConnectionType> getEntries() {
        return $ENTRIES;
    }

    public static ConnectionType valueOf(String str) {
        return (ConnectionType) Enum.valueOf(ConnectionType.class, str);
    }

    public static ConnectionType[] values() {
        return (ConnectionType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
