package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ReconnectType;", "", "(Ljava/lang/String;I)V", "DIALOG_ALL", "DIALOG_RECENT", "SILENT_ALL", "SILENT_RECENT", "DIALOG_CUSTOM", "SILENT_CUSTOM", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ReconnectType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReconnectType[] $VALUES;
    public static final ReconnectType DIALOG_ALL = new ReconnectType("DIALOG_ALL", 0);
    public static final ReconnectType DIALOG_RECENT = new ReconnectType("DIALOG_RECENT", 1);
    public static final ReconnectType SILENT_ALL = new ReconnectType("SILENT_ALL", 2);
    public static final ReconnectType SILENT_RECENT = new ReconnectType("SILENT_RECENT", 3);
    public static final ReconnectType DIALOG_CUSTOM = new ReconnectType("DIALOG_CUSTOM", 4);
    public static final ReconnectType SILENT_CUSTOM = new ReconnectType("SILENT_CUSTOM", 5);

    private static final /* synthetic */ ReconnectType[] $values() {
        return new ReconnectType[]{DIALOG_ALL, DIALOG_RECENT, SILENT_ALL, SILENT_RECENT, DIALOG_CUSTOM, SILENT_CUSTOM};
    }

    static {
        ReconnectType[] reconnectTypeArr$values = $values();
        $VALUES = reconnectTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(reconnectTypeArr$values);
    }

    private ReconnectType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ReconnectType> getEntries() {
        return $ENTRIES;
    }

    public static ReconnectType valueOf(String str) {
        return (ReconnectType) Enum.valueOf(ReconnectType.class, str);
    }

    public static ReconnectType[] values() {
        return (ReconnectType[]) $VALUES.clone();
    }
}
