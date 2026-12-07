package com.oplus.pantaconnect.sdk.discovery;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/DiscoveryStrategy;", "", "(Ljava/lang/String;I)V", XmlReader.TRANSPORT_BLE, "NSD", "BASED_CONNECT", "RTC", "AUTO", "LAN", "NFC", "USB", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DiscoveryStrategy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DiscoveryStrategy[] $VALUES;
    public static final DiscoveryStrategy BLE = new DiscoveryStrategy(XmlReader.TRANSPORT_BLE, 0);
    public static final DiscoveryStrategy NSD = new DiscoveryStrategy("NSD", 1);
    public static final DiscoveryStrategy BASED_CONNECT = new DiscoveryStrategy("BASED_CONNECT", 2);
    public static final DiscoveryStrategy RTC = new DiscoveryStrategy("RTC", 3);
    public static final DiscoveryStrategy AUTO = new DiscoveryStrategy("AUTO", 4);
    public static final DiscoveryStrategy LAN = new DiscoveryStrategy("LAN", 5);
    public static final DiscoveryStrategy NFC = new DiscoveryStrategy("NFC", 6);
    public static final DiscoveryStrategy USB = new DiscoveryStrategy("USB", 7);

    private static final /* synthetic */ DiscoveryStrategy[] $values() {
        return new DiscoveryStrategy[]{BLE, NSD, BASED_CONNECT, RTC, AUTO, LAN, NFC, USB};
    }

    static {
        DiscoveryStrategy[] discoveryStrategyArr$values = $values();
        $VALUES = discoveryStrategyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(discoveryStrategyArr$values);
    }

    private DiscoveryStrategy(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DiscoveryStrategy> getEntries() {
        return $ENTRIES;
    }

    public static DiscoveryStrategy valueOf(String str) {
        return (DiscoveryStrategy) Enum.valueOf(DiscoveryStrategy.class, str);
    }

    public static DiscoveryStrategy[] values() {
        return (DiscoveryStrategy[]) $VALUES.clone();
    }
}
