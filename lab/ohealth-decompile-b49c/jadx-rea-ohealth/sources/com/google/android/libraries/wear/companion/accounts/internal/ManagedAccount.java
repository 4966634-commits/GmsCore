package com.google.android.libraries.wear.companion.accounts.internal;

import android.accounts.Account;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/internal/ManagedAccount;", "Lcom/google/android/libraries/wear/companion/accounts/TransferredAccount;", Constants.PRODUCT, "Landroid/accounts/Account;", "<init>", "(Landroid/accounts/Account;)V", "getAccount", "()Landroid/accounts/Account;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.accounts.internal_internal"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ManagedAccount extends TransferredAccount {

    /* renamed from: zza, reason: from toString */
    private final Account account;

    public ManagedAccount(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        this.account = account;
    }

    public static /* synthetic */ ManagedAccount copy$default(ManagedAccount managedAccount, Account account, int i, Object obj) {
        if ((i & 1) != 0) {
            account = managedAccount.account;
        }
        return managedAccount.copy(account);
    }

    /* renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    public final ManagedAccount copy(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        return new ManagedAccount(account);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ManagedAccount) && Intrinsics.areEqual(this.account, ((ManagedAccount) other).account);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.TransferredAccount
    public Account getAccount() {
        return this.account;
    }

    public int hashCode() {
        return this.account.hashCode();
    }

    public String toString() {
        Account account = this.account;
        StringBuilder sb = new StringBuilder(String.valueOf(account).length() + 24);
        sb.append("ManagedAccount(account=");
        sb.append(account);
        sb.append(")");
        return sb.toString();
    }
}
