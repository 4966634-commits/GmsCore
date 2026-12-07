package com.oplus.pantaconnect.sdk.discovery.fusion;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/pantaconnect/sdk/discovery/fusion/ScanCallbackType;", "", "(Ljava/lang/String;I)V", "ALL_MATCHES", "FIRST_MATCH", "MATCH_LOST", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ScanCallbackType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScanCallbackType[] $VALUES;
    public static final ScanCallbackType ALL_MATCHES = new ScanCallbackType("ALL_MATCHES", 0);
    public static final ScanCallbackType FIRST_MATCH = new ScanCallbackType("FIRST_MATCH", 1);
    public static final ScanCallbackType MATCH_LOST = new ScanCallbackType("MATCH_LOST", 2);

    private static final /* synthetic */ ScanCallbackType[] $values() {
        return new ScanCallbackType[]{ALL_MATCHES, FIRST_MATCH, MATCH_LOST};
    }

    static {
        ScanCallbackType[] scanCallbackTypeArr$values = $values();
        $VALUES = scanCallbackTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scanCallbackTypeArr$values);
    }

    private ScanCallbackType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ScanCallbackType> getEntries() {
        return $ENTRIES;
    }

    public static ScanCallbackType valueOf(String str) {
        return (ScanCallbackType) Enum.valueOf(ScanCallbackType.class, str);
    }

    public static ScanCallbackType[] values() {
        return (ScanCallbackType[]) $VALUES.clone();
    }
}
