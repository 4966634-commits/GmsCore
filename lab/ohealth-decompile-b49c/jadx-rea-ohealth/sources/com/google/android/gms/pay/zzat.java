package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.qpq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzat> CREATOR = new qpq();
    private int zza;

    private zzat() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzat) {
            return icd.a(Integer.valueOf(this.zza), Integer.valueOf(((zzat) obj).zza));
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.b(parcel, iA);
    }

    public zzat(int i) {
        this.zza = i;
    }
}
