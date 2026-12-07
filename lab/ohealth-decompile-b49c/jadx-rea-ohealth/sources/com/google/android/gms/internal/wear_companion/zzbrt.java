package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.google.android.libraries.wear.companion.accounts.RemoveAccountsError;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbrt implements RemoveAccountsError {
    private final RemoveAccountsError.Status zza;
    private final List zzb;

    public zzbrt(RemoveAccountsError.Status status, List invalidAccounts) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(invalidAccounts, "invalidAccounts");
        this.zza = status;
        this.zzb = invalidAccounts;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbrt)) {
            return false;
        }
        zzbrt zzbrtVar = (zzbrt) obj;
        return this.zza == zzbrtVar.zza && Intrinsics.areEqual(this.zzb, zzbrtVar.zzb);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.RemoveAccountsError
    public final List<GoogleAccount> getInvalidAccounts() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.RemoveAccountsError
    public final RemoveAccountsError.Status getStatus() {
        return this.zza;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        RemoveAccountsError.Status status = this.zza;
        int length = String.valueOf(status).length();
        List list = this.zzb;
        StringBuilder sb = new StringBuilder(length + 49 + String.valueOf(list).length() + 1);
        sb.append("RemoveAccountsErrorImpl(status=");
        sb.append(status);
        sb.append(", invalidAccounts=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ zzbrt(RemoveAccountsError.Status status, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(status, CollectionsKt.emptyList());
    }
}
