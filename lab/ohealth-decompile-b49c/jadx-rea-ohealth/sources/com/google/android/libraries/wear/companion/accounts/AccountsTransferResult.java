package com.google.android.libraries.wear.companion.accounts;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0002\u001c\u001dJ\b\u0010\u001a\u001a\u00020\u001bH'R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\t8&X§\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult;", "", "status", "Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Status;", "getStatus$annotations", "()V", "getStatus", "()Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Status;", "code", "", "getCode$annotations", "getCode", "()I", "message", "", "getMessage", "()Ljava/lang/String;", "result", "Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Result;", "getResult", "()Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Result;", "accountsTransferred", "", "Lcom/google/android/libraries/wear/companion/accounts/TransferredAccount;", "getAccountsTransferred", "()Ljava/util/List;", "isSupervisedAccount", "", "Status", "Result", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface AccountsTransferResult {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Result;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "SOURCE_NO_ACCOUNTS_FOUND", "SOURCE_NO_TRANSFERABLE_ACCOUNTS", "BLUETOOTH_DISABLED", "BLUETOOTH_CONNECTION_ERROR", "NETWORK_CONNECTION_ERROR", "NO_NETWORK_CONNECTION", "ACCOUNT_BLOCKED_BY_TARGET", "UNKNOWN_ERROR", "ABORTED_BY_USER", "SKIPPED_BY_USER", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Result {
        public static final Result ABORTED_BY_USER;
        public static final Result ACCOUNT_BLOCKED_BY_TARGET;
        public static final Result BLUETOOTH_CONNECTION_ERROR;
        public static final Result BLUETOOTH_DISABLED;
        public static final Result NETWORK_CONNECTION_ERROR;
        public static final Result NO_NETWORK_CONNECTION;
        public static final Result SKIPPED_BY_USER;
        public static final Result SOURCE_NO_ACCOUNTS_FOUND;
        public static final Result SOURCE_NO_TRANSFERABLE_ACCOUNTS;
        public static final Result SUCCESS;
        public static final Result UNKNOWN_ERROR;
        private static final /* synthetic */ Result[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Result result = new Result("SUCCESS", 0);
            SUCCESS = result;
            Result result2 = new Result("SOURCE_NO_ACCOUNTS_FOUND", 1);
            SOURCE_NO_ACCOUNTS_FOUND = result2;
            Result result3 = new Result("SOURCE_NO_TRANSFERABLE_ACCOUNTS", 2);
            SOURCE_NO_TRANSFERABLE_ACCOUNTS = result3;
            Result result4 = new Result("BLUETOOTH_DISABLED", 3);
            BLUETOOTH_DISABLED = result4;
            Result result5 = new Result("BLUETOOTH_CONNECTION_ERROR", 4);
            BLUETOOTH_CONNECTION_ERROR = result5;
            Result result6 = new Result("NETWORK_CONNECTION_ERROR", 5);
            NETWORK_CONNECTION_ERROR = result6;
            Result result7 = new Result("NO_NETWORK_CONNECTION", 6);
            NO_NETWORK_CONNECTION = result7;
            Result result8 = new Result("ACCOUNT_BLOCKED_BY_TARGET", 7);
            ACCOUNT_BLOCKED_BY_TARGET = result8;
            Result result9 = new Result("UNKNOWN_ERROR", 8);
            UNKNOWN_ERROR = result9;
            Result result10 = new Result("ABORTED_BY_USER", 9);
            ABORTED_BY_USER = result10;
            Result result11 = new Result("SKIPPED_BY_USER", 10);
            SKIPPED_BY_USER = result11;
            Result[] resultArr = {result, result2, result3, result4, result5, result6, result7, result8, result9, result10, result11};
            zza = resultArr;
            zzb = EnumEntriesKt.enumEntries(resultArr);
        }

        private Result(String str, int i) {
        }

        public static EnumEntries<Result> getEntries() {
            return zzb;
        }

        public static Result valueOf(String str) {
            return (Result) Enum.valueOf(Result.class, str);
        }

        public static Result[] values() {
            return (Result[]) zza.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Status;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "ERROR", "ABORTED", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "Use Result instead of Status.")
    @PublicApi
    public static final class Status {
        public static final Status ABORTED;
        public static final Status ERROR;
        public static final Status SUCCESS;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("SUCCESS", 0);
            SUCCESS = status;
            Status status2 = new Status("ERROR", 1);
            ERROR = status2;
            Status status3 = new Status("ABORTED", 2);
            ABORTED = status3;
            Status[] statusArr = {status, status2, status3};
            zza = statusArr;
            zzb = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries<Status> getEntries() {
            return zzb;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) zza.clone();
        }
    }

    @Deprecated(message = "Use result instead of code.")
    static /* synthetic */ void getCode$annotations() {
    }

    @Deprecated(message = "Use result instead of status.")
    static /* synthetic */ void getStatus$annotations() {
    }

    List<TransferredAccount> getAccountsTransferred();

    int getCode();

    String getMessage();

    Result getResult();

    Status getStatus();

    @Deprecated(level = DeprecationLevel.WARNING, message = "This property is deprecated and will be removed in future release.", replaceWith = @ReplaceWith(expression = "accountsTransferred.firstOrNull() is SupervisedAccount", imports = {"com.google.android.libraries.wear.companion.accounts.SupervisedAccount"}))
    boolean isSupervisedAccount();
}
