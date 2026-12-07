package com.google.android.libraries.wear.companion.accounts;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/RemoveAccountsError;", "", "status", "Lcom/google/android/libraries/wear/companion/accounts/RemoveAccountsError$Status;", "getStatus", "()Lcom/google/android/libraries/wear/companion/accounts/RemoveAccountsError$Status;", "invalidAccounts", "", "Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;", "getInvalidAccounts", "()Ljava/util/List;", "Status", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface RemoveAccountsError {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/RemoveAccountsError$Status;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "WATCH_NOT_SUPPORTED", "ERROR_INVALID_ARGUMENT", "ERROR_PARSING_DATA", "ERROR_REQUEST_NOT_ALLOWED", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status ERROR_INVALID_ARGUMENT;
        public static final Status ERROR_PARSING_DATA;
        public static final Status ERROR_REQUEST_NOT_ALLOWED;
        public static final Status UNKNOWN;
        public static final Status WATCH_NOT_SUPPORTED;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("UNKNOWN", 0);
            UNKNOWN = status;
            Status status2 = new Status("WATCH_NOT_SUPPORTED", 1);
            WATCH_NOT_SUPPORTED = status2;
            Status status3 = new Status("ERROR_INVALID_ARGUMENT", 2);
            ERROR_INVALID_ARGUMENT = status3;
            Status status4 = new Status("ERROR_PARSING_DATA", 3);
            ERROR_PARSING_DATA = status4;
            Status status5 = new Status("ERROR_REQUEST_NOT_ALLOWED", 4);
            ERROR_REQUEST_NOT_ALLOWED = status5;
            Status[] statusArr = {status, status2, status3, status4, status5};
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

    List<GoogleAccount> getInvalidAccounts();

    Status getStatus();
}
