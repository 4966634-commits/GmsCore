package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.accounts.SupervisedAccount;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbqw implements AccountsTransferResult {
    private final AccountsTransferResult.Status zza;
    private final int zzb;
    private final String zzc;
    private final AccountsTransferResult.Result zzd;
    private final List zze;

    public zzbqw(AccountsTransferResult.Status status, int i, String str, AccountsTransferResult.Result result, List accountsTransferred) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(accountsTransferred, "accountsTransferred");
        this.zza = status;
        this.zzb = i;
        this.zzc = str;
        this.zzd = result;
        this.zze = accountsTransferred;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbqw)) {
            return false;
        }
        zzbqw zzbqwVar = (zzbqw) obj;
        return this.zza == zzbqwVar.zza && this.zzb == zzbqwVar.zzb && Intrinsics.areEqual(this.zzc, zzbqwVar.zzc) && this.zzd == zzbqwVar.zzd && Intrinsics.areEqual(this.zze, zzbqwVar.zze);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.AccountsTransferResult
    public final List<TransferredAccount> getAccountsTransferred() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.AccountsTransferResult
    public final int getCode() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.AccountsTransferResult
    public final String getMessage() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.AccountsTransferResult
    public final AccountsTransferResult.Result getResult() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.AccountsTransferResult
    public final AccountsTransferResult.Status getStatus() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + Integer.hashCode(this.zzb);
        String str = this.zzc;
        return (((((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode();
    }

    @Override // com.google.android.libraries.wear.companion.accounts.AccountsTransferResult
    @Deprecated(level = DeprecationLevel.WARNING, message = "This property is deprecated and will be removed in future release.", replaceWith = @ReplaceWith(expression = "accountsTransferred.firstOrNull() is SupervisedAccount", imports = {"com.google.android.libraries.wear.companion.accounts.SupervisedAccount"}))
    public final boolean isSupervisedAccount() {
        List list = this.zze;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((TransferredAccount) it.next()) instanceof SupervisedAccount) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        AccountsTransferResult.Status status = this.zza;
        int length = String.valueOf(status).length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        String str = this.zzc;
        int length3 = String.valueOf(str).length();
        AccountsTransferResult.Result result = this.zzd;
        int length4 = String.valueOf(result).length();
        List list = this.zze;
        StringBuilder sb = new StringBuilder(length + 41 + length2 + 10 + length3 + 9 + length4 + 22 + String.valueOf(list).length() + 1);
        sb.append("AccountsTransferResultImpl(status=");
        sb.append(status);
        sb.append(", code=");
        sb.append(i);
        sb.append(", message=");
        sb.append(str);
        sb.append(", result=");
        sb.append(result);
        sb.append(", accountsTransferred=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ zzbqw(AccountsTransferResult.Status status, int i, String str, AccountsTransferResult.Result result, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(status, i, str, result, CollectionsKt.emptyList());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zzbqw(AccountsTransferResult.Status status, com.google.android.libraries.wear.companion.accounts.zza statusCode, AccountsTransferResult.Result result, List accountsTransferred) {
        this(status, statusCode.zza(), statusCode.zzb(), result, accountsTransferred);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(accountsTransferred, "accountsTransferred");
    }

    public /* synthetic */ zzbqw(AccountsTransferResult.Status status, com.google.android.libraries.wear.companion.accounts.zza zzaVar, AccountsTransferResult.Result result, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(status, zzaVar, result, CollectionsKt.emptyList());
    }
}
