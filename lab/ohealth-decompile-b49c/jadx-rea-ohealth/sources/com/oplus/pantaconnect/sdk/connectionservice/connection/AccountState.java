package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AccountState;", "", "(Ljava/lang/String;I)V", "NO_ACCOUNT", "DIFFERENT_ACCOUNT", "SAME_ACCOUNT", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AccountState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AccountState[] $VALUES;
    public static final AccountState NO_ACCOUNT = new AccountState("NO_ACCOUNT", 0);
    public static final AccountState DIFFERENT_ACCOUNT = new AccountState("DIFFERENT_ACCOUNT", 1);
    public static final AccountState SAME_ACCOUNT = new AccountState("SAME_ACCOUNT", 2);

    private static final /* synthetic */ AccountState[] $values() {
        return new AccountState[]{NO_ACCOUNT, DIFFERENT_ACCOUNT, SAME_ACCOUNT};
    }

    static {
        AccountState[] accountStateArr$values = $values();
        $VALUES = accountStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(accountStateArr$values);
    }

    private AccountState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AccountState> getEntries() {
        return $ENTRIES;
    }

    public static AccountState valueOf(String str) {
        return (AccountState) Enum.valueOf(AccountState.class, str);
    }

    public static AccountState[] values() {
        return (AccountState[]) $VALUES.clone();
    }
}
