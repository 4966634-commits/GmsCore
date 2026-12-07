package com.oplus.pantaconnect.sdk.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connection/ConnectionArgsType;", "", "(Ljava/lang/String;I)V", "AUTH_MESSAGE", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ConnectionArgsType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ConnectionArgsType[] $VALUES;
    public static final ConnectionArgsType AUTH_MESSAGE = new ConnectionArgsType("AUTH_MESSAGE", 0);

    private static final /* synthetic */ ConnectionArgsType[] $values() {
        return new ConnectionArgsType[]{AUTH_MESSAGE};
    }

    static {
        ConnectionArgsType[] connectionArgsTypeArr$values = $values();
        $VALUES = connectionArgsTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(connectionArgsTypeArr$values);
    }

    private ConnectionArgsType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ConnectionArgsType> getEntries() {
        return $ENTRIES;
    }

    public static ConnectionArgsType valueOf(String str) {
        return (ConnectionArgsType) Enum.valueOf(ConnectionArgsType.class, str);
    }

    public static ConnectionArgsType[] values() {
        return (ConnectionArgsType[]) $VALUES.clone();
    }
}
