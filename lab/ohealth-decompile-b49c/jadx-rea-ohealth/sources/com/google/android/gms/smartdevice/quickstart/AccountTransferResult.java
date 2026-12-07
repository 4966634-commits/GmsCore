package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.smartdevice.d2d.BootstrapAccount;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class AccountTransferResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountTransferResult> CREATOR = new zzb();
    private final ArrayList zza;
    private final int zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final String zzd;

    public AccountTransferResult(@NonNull ArrayList arrayList, int i, @Nullable String str, @Nullable String str2) {
        this.zza = arrayList;
        this.zzb = i;
        this.zzc = str;
        this.zzd = str2;
    }

    @NonNull
    public ArrayList<BootstrapAccount> getAccounts() {
        return this.zza;
    }

    public int getNumberOfAccountsForTransfer() {
        return this.zzb;
    }

    @Nullable
    public String getRestoreToken() {
        return this.zzd;
    }

    @Nullable
    public String getTransferredRestoreAccount() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getAccounts(), false);
        xoh.u(parcel, 2, getNumberOfAccountsForTransfer());
        xoh.H(parcel, 3, getTransferredRestoreAccount(), false);
        xoh.H(parcel, 4, getRestoreToken(), false);
        xoh.b(parcel, iA);
    }
}
