package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.biq;
import com.oplus.aiunit.vision.c6t;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzz> CREATOR = new biq();
    private String zza;
    private int zzb;

    private zzz() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzz) {
            zzz zzzVar = (zzz) obj;
            if (icd.a(this.zza, zzzVar.zza) && icd.a(Integer.valueOf(this.zzb), Integer.valueOf(zzzVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, Integer.valueOf(this.zzb));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, this.zza, false);
        xoh.u(parcel, 3, this.zzb);
        xoh.b(parcel, iA);
    }

    public /* synthetic */ zzz(c6t c6tVar) {
    }

    public zzz(String str, int i) {
        this.zza = str;
        this.zzb = i;
    }
}
