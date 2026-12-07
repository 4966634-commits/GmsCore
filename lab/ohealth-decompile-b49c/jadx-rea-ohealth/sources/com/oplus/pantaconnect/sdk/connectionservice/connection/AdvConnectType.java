package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AdvConnectType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "CONNECT_TYPE_UNKNOWN", "CONNECT_TYPE_BT", "CONNECT_TYPE_P2P", "CONNECT_TYPE_BLE", "CONNECT_TYPE_NETWORK_CONNECT", "CONNECT_TYPE_LAN", "CONNECT_TYPE_BT_INSECURE", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AdvConnectType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdvConnectType[] $VALUES;
    private final int type;
    public static final AdvConnectType CONNECT_TYPE_UNKNOWN = new AdvConnectType("CONNECT_TYPE_UNKNOWN", 0, 0);
    public static final AdvConnectType CONNECT_TYPE_BT = new AdvConnectType("CONNECT_TYPE_BT", 1, 1);
    public static final AdvConnectType CONNECT_TYPE_P2P = new AdvConnectType("CONNECT_TYPE_P2P", 2, 2);
    public static final AdvConnectType CONNECT_TYPE_BLE = new AdvConnectType("CONNECT_TYPE_BLE", 3, 4);
    public static final AdvConnectType CONNECT_TYPE_NETWORK_CONNECT = new AdvConnectType("CONNECT_TYPE_NETWORK_CONNECT", 4, 8);
    public static final AdvConnectType CONNECT_TYPE_LAN = new AdvConnectType("CONNECT_TYPE_LAN", 5, 16);
    public static final AdvConnectType CONNECT_TYPE_BT_INSECURE = new AdvConnectType("CONNECT_TYPE_BT_INSECURE", 6, 32);

    private static final /* synthetic */ AdvConnectType[] $values() {
        return new AdvConnectType[]{CONNECT_TYPE_UNKNOWN, CONNECT_TYPE_BT, CONNECT_TYPE_P2P, CONNECT_TYPE_BLE, CONNECT_TYPE_NETWORK_CONNECT, CONNECT_TYPE_LAN, CONNECT_TYPE_BT_INSECURE};
    }

    static {
        AdvConnectType[] advConnectTypeArr$values = $values();
        $VALUES = advConnectTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(advConnectTypeArr$values);
    }

    private AdvConnectType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<AdvConnectType> getEntries() {
        return $ENTRIES;
    }

    public static AdvConnectType valueOf(String str) {
        return (AdvConnectType) Enum.valueOf(AdvConnectType.class, str);
    }

    public static AdvConnectType[] values() {
        return (AdvConnectType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
