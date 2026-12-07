package com.oplus.pantaconnect.sdk.discovery.fusion;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/fusion/DiscoveryFilterType;", "", "(Ljava/lang/String;I)V", "DISCOVERY_FILTER_TYPE_DEFAULT", "DISCOVERY_FILTER_TYPE_LE_SCAN", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DiscoveryFilterType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DiscoveryFilterType[] $VALUES;
    public static final DiscoveryFilterType DISCOVERY_FILTER_TYPE_DEFAULT = new DiscoveryFilterType("DISCOVERY_FILTER_TYPE_DEFAULT", 0);
    public static final DiscoveryFilterType DISCOVERY_FILTER_TYPE_LE_SCAN = new DiscoveryFilterType("DISCOVERY_FILTER_TYPE_LE_SCAN", 1);

    private static final /* synthetic */ DiscoveryFilterType[] $values() {
        return new DiscoveryFilterType[]{DISCOVERY_FILTER_TYPE_DEFAULT, DISCOVERY_FILTER_TYPE_LE_SCAN};
    }

    static {
        DiscoveryFilterType[] discoveryFilterTypeArr$values = $values();
        $VALUES = discoveryFilterTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(discoveryFilterTypeArr$values);
    }

    private DiscoveryFilterType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DiscoveryFilterType> getEntries() {
        return $ENTRIES;
    }

    public static DiscoveryFilterType valueOf(String str) {
        return (DiscoveryFilterType) Enum.valueOf(DiscoveryFilterType.class, str);
    }

    public static DiscoveryFilterType[] values() {
        return (DiscoveryFilterType[]) $VALUES.clone();
    }
}
