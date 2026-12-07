package com.google.android.libraries.wear.companion.accounts;

import android.accounts.Account;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\nB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/SupervisedAccount;", "Lcom/google/android/libraries/wear/companion/accounts/TransferredAccount;", Constants.PRODUCT, "Landroid/accounts/Account;", "parentId", "", "parentAccountName", "accountSelectionToken", "<init>", "(Landroid/accounts/Account;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/accounts/Account;Ljava/lang/String;)V", "(Landroid/accounts/Account;Ljava/lang/String;Ljava/lang/String;)V", "getAccount", "()Landroid/accounts/Account;", "getParentId", "()Ljava/lang/String;", "getParentAccountName", "getAccountSelectionToken", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SupervisedAccount extends TransferredAccount {

    /* renamed from: zza, reason: from toString */
    private final Account account;

    /* renamed from: zzb, reason: from toString */
    private final String parentId;

    /* renamed from: zzc, reason: from toString */
    private final String parentAccountName;

    /* renamed from: zzd, reason: from toString */
    private final String accountSelectionToken;

    private SupervisedAccount(Account account, String str, String str2, String str3) {
        this.account = account;
        this.parentId = str;
        this.parentAccountName = str2;
        this.accountSelectionToken = str3;
    }

    public static /* synthetic */ SupervisedAccount copy$default(SupervisedAccount supervisedAccount, Account account, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            account = supervisedAccount.account;
        }
        if ((i & 2) != 0) {
            str = supervisedAccount.parentId;
        }
        if ((i & 4) != 0) {
            str2 = supervisedAccount.parentAccountName;
        }
        if ((i & 8) != 0) {
            str3 = supervisedAccount.accountSelectionToken;
        }
        return supervisedAccount.copy(account, str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* renamed from: component2, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getParentAccountName() {
        return this.parentAccountName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAccountSelectionToken() {
        return this.accountSelectionToken;
    }

    public final SupervisedAccount copy(Account account, String parentId, String parentAccountName, String accountSelectionToken) {
        Intrinsics.checkNotNullParameter(account, "account");
        return new SupervisedAccount(account, parentId, parentAccountName, accountSelectionToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupervisedAccount)) {
            return false;
        }
        SupervisedAccount supervisedAccount = (SupervisedAccount) other;
        return Intrinsics.areEqual(this.account, supervisedAccount.account) && Intrinsics.areEqual(this.parentId, supervisedAccount.parentId) && Intrinsics.areEqual(this.parentAccountName, supervisedAccount.parentAccountName) && Intrinsics.areEqual(this.accountSelectionToken, supervisedAccount.accountSelectionToken);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.TransferredAccount
    public Account getAccount() {
        return this.account;
    }

    public final String getAccountSelectionToken() {
        return this.accountSelectionToken;
    }

    public final String getParentAccountName() {
        return this.parentAccountName;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public int hashCode() {
        int iHashCode = this.account.hashCode() * 31;
        String str = this.parentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parentAccountName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accountSelectionToken;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        Account account = this.account;
        int length = String.valueOf(account).length();
        String str = this.parentId;
        int length2 = String.valueOf(str).length();
        String str2 = this.parentAccountName;
        int length3 = String.valueOf(str2).length();
        String str3 = this.accountSelectionToken;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 20 + length3 + 24 + String.valueOf(str3).length() + 1);
        sb.append("SupervisedAccount(account=");
        sb.append(account);
        sb.append(", parentId=");
        sb.append(str);
        sb.append(", parentAccountName=");
        sb.append(str2);
        sb.append(", accountSelectionToken=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SupervisedAccount(Account account, String parentId) {
        this(account, parentId, null, null);
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SupervisedAccount(Account account, String parentAccountName, String accountSelectionToken) {
        this(account, null, parentAccountName, accountSelectionToken);
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(parentAccountName, "parentAccountName");
        Intrinsics.checkNotNullParameter(accountSelectionToken, "accountSelectionToken");
    }
}
