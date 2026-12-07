package com.google.android.gms.pay;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.znq;

/* loaded from: classes3.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new znq();

    @Nullable
    private Account zza;

    private zzan() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzan) {
            return icd.a(this.zza, ((zzan) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zza, i, false);
        xoh.b(parcel, iA);
    }

    public zzan(@Nullable Account account) {
        this.zza = account;
    }
}
