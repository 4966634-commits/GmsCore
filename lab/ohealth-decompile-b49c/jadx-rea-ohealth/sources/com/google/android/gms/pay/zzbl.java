package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.dvq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbl> CREATOR = new dvq();
    private int zza;

    @Nullable
    private zzal zzb;

    @Nullable
    private zzbn zzc;

    private zzbl() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbl) {
            zzbl zzblVar = (zzbl) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzblVar.zza)) && icd.a(this.zzb, zzblVar.zzb) && icd.a(this.zzc, zzblVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), this.zzb, this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.F(parcel, 2, this.zzb, i, false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.b(parcel, iA);
    }

    public zzbl(int i, @Nullable zzal zzalVar, @Nullable zzbn zzbnVar) {
        this.zza = i;
        this.zzb = zzalVar;
        this.zzc = zzbnVar;
    }
}
