package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/PairAction;", "", "(Ljava/lang/String;I)V", "ACCEPT", "REJECT", "PIN_AUTH", "CUSTOMIZE_AUTH", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class PairAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PairAction[] $VALUES;
    public static final PairAction ACCEPT = new PairAction("ACCEPT", 0);
    public static final PairAction REJECT = new PairAction("REJECT", 1);
    public static final PairAction PIN_AUTH = new PairAction("PIN_AUTH", 2);
    public static final PairAction CUSTOMIZE_AUTH = new PairAction("CUSTOMIZE_AUTH", 3);

    private static final /* synthetic */ PairAction[] $values() {
        return new PairAction[]{ACCEPT, REJECT, PIN_AUTH, CUSTOMIZE_AUTH};
    }

    static {
        PairAction[] pairActionArr$values = $values();
        $VALUES = pairActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pairActionArr$values);
    }

    private PairAction(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PairAction> getEntries() {
        return $ENTRIES;
    }

    public static PairAction valueOf(String str) {
        return (PairAction) Enum.valueOf(PairAction.class, str);
    }

    public static PairAction[] values() {
        return (PairAction[]) $VALUES.clone();
    }
}
