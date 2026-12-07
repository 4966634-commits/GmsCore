package com.oplus.pantaconnect.sdk.discovery;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/DiscoverableDeviceLevel;", "", "(Ljava/lang/String;I)V", "SAME_ACCOUNT", "ALL", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DiscoverableDeviceLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DiscoverableDeviceLevel[] $VALUES;
    public static final DiscoverableDeviceLevel SAME_ACCOUNT = new DiscoverableDeviceLevel("SAME_ACCOUNT", 0);
    public static final DiscoverableDeviceLevel ALL = new DiscoverableDeviceLevel("ALL", 1);

    private static final /* synthetic */ DiscoverableDeviceLevel[] $values() {
        return new DiscoverableDeviceLevel[]{SAME_ACCOUNT, ALL};
    }

    static {
        DiscoverableDeviceLevel[] discoverableDeviceLevelArr$values = $values();
        $VALUES = discoverableDeviceLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(discoverableDeviceLevelArr$values);
    }

    private DiscoverableDeviceLevel(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DiscoverableDeviceLevel> getEntries() {
        return $ENTRIES;
    }

    public static DiscoverableDeviceLevel valueOf(String str) {
        return (DiscoverableDeviceLevel) Enum.valueOf(DiscoverableDeviceLevel.class, str);
    }

    public static DiscoverableDeviceLevel[] values() {
        return (DiscoverableDeviceLevel[]) $VALUES.clone();
    }
}
