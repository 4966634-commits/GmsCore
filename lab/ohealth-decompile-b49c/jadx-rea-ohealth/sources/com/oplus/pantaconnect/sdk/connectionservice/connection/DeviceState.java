package com.oplus.pantaconnect.sdk.connectionservice.connection;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DeviceState;", "", "(Ljava/lang/String;I)V", "DISCOVERED", "CONNECTED", LanConstants.STATE_DISCONNECTED, "LOST", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DeviceState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceState[] $VALUES;
    public static final DeviceState DISCOVERED = new DeviceState("DISCOVERED", 0);
    public static final DeviceState CONNECTED = new DeviceState("CONNECTED", 1);
    public static final DeviceState DISCONNECTED = new DeviceState(LanConstants.STATE_DISCONNECTED, 2);
    public static final DeviceState LOST = new DeviceState("LOST", 3);

    private static final /* synthetic */ DeviceState[] $values() {
        return new DeviceState[]{DISCOVERED, CONNECTED, DISCONNECTED, LOST};
    }

    static {
        DeviceState[] deviceStateArr$values = $values();
        $VALUES = deviceStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceStateArr$values);
    }

    private DeviceState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DeviceState> getEntries() {
        return $ENTRIES;
    }

    public static DeviceState valueOf(String str) {
        return (DeviceState) Enum.valueOf(DeviceState.class, str);
    }

    public static DeviceState[] values() {
        return (DeviceState[]) $VALUES.clone();
    }
}
