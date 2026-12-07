package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.o3t;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new o3t();
    private zzbd[] zza;
    private int zzb;

    private zzv() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzv) {
            zzv zzvVar = (zzv) obj;
            if (Arrays.equals(this.zza, zzvVar.zza) && icd.a(Integer.valueOf(this.zzb), Integer.valueOf(zzvVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(Arrays.hashCode(this.zza)), Integer.valueOf(this.zzb));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.K(parcel, 1, this.zza, i, false);
        xoh.u(parcel, 2, this.zzb);
        xoh.b(parcel, iA);
    }

    public zzv(zzbd[] zzbdVarArr, int i) {
        this.zza = zzbdVarArr;
        this.zzb = i;
    }
}
