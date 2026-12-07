package com.oplus.pantaconnect.sdk.connectionservice.account;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/account/AccountLoginState;", "", "(Ljava/lang/String;I)V", "LOGIN", "LOGOUT", "ERROR", "KICKOFF", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AccountLoginState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AccountLoginState[] $VALUES;
    public static final AccountLoginState LOGIN = new AccountLoginState("LOGIN", 0);
    public static final AccountLoginState LOGOUT = new AccountLoginState("LOGOUT", 1);
    public static final AccountLoginState ERROR = new AccountLoginState("ERROR", 2);
    public static final AccountLoginState KICKOFF = new AccountLoginState("KICKOFF", 3);

    private static final /* synthetic */ AccountLoginState[] $values() {
        return new AccountLoginState[]{LOGIN, LOGOUT, ERROR, KICKOFF};
    }

    static {
        AccountLoginState[] accountLoginStateArr$values = $values();
        $VALUES = accountLoginStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(accountLoginStateArr$values);
    }

    private AccountLoginState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AccountLoginState> getEntries() {
        return $ENTRIES;
    }

    public static AccountLoginState valueOf(String str) {
        return (AccountLoginState) Enum.valueOf(AccountLoginState.class, str);
    }

    public static AccountLoginState[] values() {
        return (AccountLoginState[]) $VALUES.clone();
    }
}
