package com.google.android.gms.pay;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.gzq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbz> CREATOR = new gzq();

    @Nullable
    private zza zza;

    @Nullable
    private String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private zza zzd;

    @Nullable
    private PendingIntent zze;

    private zzbz() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbz) {
            zzbz zzbzVar = (zzbz) obj;
            if (icd.a(this.zza, zzbzVar.zza) && icd.a(this.zzb, zzbzVar.zzb) && icd.a(this.zzc, zzbzVar.zzc) && icd.a(this.zzd, zzbzVar.zzd) && icd.a(this.zze, zzbzVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zza, i, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.F(parcel, 4, this.zzd, i, false);
        xoh.F(parcel, 5, this.zze, i, false);
        xoh.b(parcel, iA);
    }

    public zzbz(@Nullable zza zzaVar, @Nullable String str, @Nullable String str2, @Nullable zza zzaVar2, @Nullable PendingIntent pendingIntent) {
        this.zza = zzaVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzaVar2;
        this.zze = pendingIntent;
    }
}
