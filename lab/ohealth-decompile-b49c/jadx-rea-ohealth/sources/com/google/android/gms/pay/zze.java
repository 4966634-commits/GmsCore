package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.cgr;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new cgr();
    private zzg zza;

    @Nullable
    private zzbr zzb;

    @Nullable
    private zzbl zzc;

    private zze() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zze) {
            zze zzeVar = (zze) obj;
            if (icd.a(this.zza, zzeVar.zza) && icd.a(this.zzb, zzeVar.zzb) && icd.a(this.zzc, zzeVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zza, i, false);
        xoh.F(parcel, 2, this.zzb, i, false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.b(parcel, iA);
    }

    public zze(zzg zzgVar, @Nullable zzbr zzbrVar, @Nullable zzbl zzblVar) {
        this.zza = zzgVar;
        this.zzb = zzbrVar;
        this.zzc = zzblVar;
    }
}
