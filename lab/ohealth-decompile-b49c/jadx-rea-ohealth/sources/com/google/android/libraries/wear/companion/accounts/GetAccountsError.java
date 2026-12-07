package com.google.android.libraries.wear.companion.accounts;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/GetAccountsError;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "UNKNOWN", "WATCH_NOT_SUPPORTED", "ERROR_PARSING_DATA", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class GetAccountsError {
    public static final GetAccountsError ERROR_PARSING_DATA;

    @Deprecated(message = "To be removed since it's not useful within GetAccountsError.")
    public static final GetAccountsError SUCCESS;
    public static final GetAccountsError UNKNOWN;
    public static final GetAccountsError WATCH_NOT_SUPPORTED;
    private static final /* synthetic */ GetAccountsError[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        GetAccountsError getAccountsError = new GetAccountsError("SUCCESS", 0);
        SUCCESS = getAccountsError;
        GetAccountsError getAccountsError2 = new GetAccountsError("UNKNOWN", 1);
        UNKNOWN = getAccountsError2;
        GetAccountsError getAccountsError3 = new GetAccountsError("WATCH_NOT_SUPPORTED", 2);
        WATCH_NOT_SUPPORTED = getAccountsError3;
        GetAccountsError getAccountsError4 = new GetAccountsError("ERROR_PARSING_DATA", 3);
        ERROR_PARSING_DATA = getAccountsError4;
        GetAccountsError[] getAccountsErrorArr = {getAccountsError, getAccountsError2, getAccountsError3, getAccountsError4};
        zza = getAccountsErrorArr;
        zzb = EnumEntriesKt.enumEntries(getAccountsErrorArr);
    }

    private GetAccountsError(String str, int i) {
    }

    public static EnumEntries<GetAccountsError> getEntries() {
        return zzb;
    }

    public static GetAccountsError valueOf(String str) {
        return (GetAccountsError) Enum.valueOf(GetAccountsError.class, str);
    }

    public static GetAccountsError[] values() {
        return (GetAccountsError[]) zza.clone();
    }
}
