package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhkz {
    private final Account zza;
    private final Account zzb;
    private final String zzc;
    private final boolean zzd;

    public zzhkz() {
        this(null, null, null, false, 15, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhkz)) {
            return false;
        }
        zzhkz zzhkzVar = (zzhkz) obj;
        return Intrinsics.areEqual(this.zza, zzhkzVar.zza) && Intrinsics.areEqual(this.zzb, zzhkzVar.zzb) && Intrinsics.areEqual(this.zzc, zzhkzVar.zzc);
    }

    public final int hashCode() {
        Account account = this.zza;
        int iHashCode = account == null ? 0 : account.hashCode();
        Account account2 = this.zzb;
        int iHashCode2 = account2 == null ? 0 : account2.hashCode();
        int i = iHashCode * 31;
        String str = this.zzc;
        return ((((i + iHashCode2) * 31) + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(false);
    }

    public final String toString() {
        Account account = this.zza;
        int length = String.valueOf(account).length();
        Account account2 = this.zzb;
        int length2 = String.valueOf(account2).length();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 10 + String.valueOf(str).length() + 44);
        sb.append("AccountTransferParams(account=");
        sb.append(account);
        sb.append(", parent=");
        sb.append(account2);
        sb.append(", childId=");
        sb.append(str);
        sb.append(", skipConfirmationAndUserVerification=false)");
        return sb.toString();
    }

    public final Account zza() {
        return this.zza;
    }

    public final Account zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }

    public /* synthetic */ zzhkz(Account account, Account account2, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = 1 == (i & 1) ? null : account;
        this.zzb = (i & 2) != 0 ? null : account2;
        this.zzc = (i & 4) != 0 ? null : str;
        this.zzd = false;
    }
}
