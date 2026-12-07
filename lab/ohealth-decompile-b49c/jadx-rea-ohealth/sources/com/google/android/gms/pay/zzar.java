package com.google.android.gms.pay;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.bpq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzar extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzar> CREATOR = new bpq();
    private zzat zza;
    private String zzb;
    private String zzc;
    private String zzd;

    @Nullable
    private Bitmap zze;

    @Nullable
    private String zzf;
    private PendingIntent zzg;

    @Nullable
    private String zzh;

    @Nullable
    private Bitmap zzi;
    private final int zzj;

    private zzar() {
        this.zzj = 14343392;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzar) {
            zzar zzarVar = (zzar) obj;
            if (icd.a(this.zza, zzarVar.zza) && icd.a(this.zzb, zzarVar.zzb) && icd.a(this.zzc, zzarVar.zzc) && icd.a(this.zzd, zzarVar.zzd) && icd.a(this.zze, zzarVar.zze) && icd.a(this.zzf, zzarVar.zzf) && icd.a(this.zzg, zzarVar.zzg) && icd.a(this.zzh, zzarVar.zzh) && icd.a(this.zzi, zzarVar.zzi) && icd.a(Integer.valueOf(this.zzj), Integer.valueOf(zzarVar.zzj))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, Integer.valueOf(this.zzj));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zza, i, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.F(parcel, 5, this.zze, i, false);
        xoh.H(parcel, 6, this.zzf, false);
        xoh.F(parcel, 7, this.zzg, i, false);
        xoh.H(parcel, 8, this.zzh, false);
        xoh.F(parcel, 9, this.zzi, i, false);
        xoh.u(parcel, 10, this.zzj);
        xoh.b(parcel, iA);
    }

    public zzar(zzat zzatVar, String str, String str2, String str3, @Nullable Bitmap bitmap, @Nullable String str4, PendingIntent pendingIntent, @Nullable String str5, @Nullable Bitmap bitmap2, int i) {
        this.zza = zzatVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = bitmap;
        this.zzf = str4;
        this.zzg = pendingIntent;
        this.zzh = str5;
        this.zzi = bitmap2;
        this.zzj = i;
    }
}
