package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AdvertiseMode;", "", "(Ljava/lang/String;I)V", "LOW_POWER", "BALANCED", "LOW_LATENCY", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AdvertiseMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdvertiseMode[] $VALUES;
    public static final AdvertiseMode LOW_POWER = new AdvertiseMode("LOW_POWER", 0);
    public static final AdvertiseMode BALANCED = new AdvertiseMode("BALANCED", 1);
    public static final AdvertiseMode LOW_LATENCY = new AdvertiseMode("LOW_LATENCY", 2);

    private static final /* synthetic */ AdvertiseMode[] $values() {
        return new AdvertiseMode[]{LOW_POWER, BALANCED, LOW_LATENCY};
    }

    static {
        AdvertiseMode[] advertiseModeArr$values = $values();
        $VALUES = advertiseModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(advertiseModeArr$values);
    }

    private AdvertiseMode(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AdvertiseMode> getEntries() {
        return $ENTRIES;
    }

    public static AdvertiseMode valueOf(String str) {
        return (AdvertiseMode) Enum.valueOf(AdvertiseMode.class, str);
    }

    public static AdvertiseMode[] values() {
        return (AdvertiseMode[]) $VALUES.clone();
    }
}
