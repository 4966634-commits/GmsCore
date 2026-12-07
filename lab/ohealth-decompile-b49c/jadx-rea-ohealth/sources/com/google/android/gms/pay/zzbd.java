package com.google.android.gms.pay;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ltq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbd> CREATOR = new ltq();
    private int zza;
    private String zzb;
    private Bitmap zzc;
    private String zzd;

    @Nullable
    private String zze;

    @Nullable
    private String zzf;

    @Nullable
    private Bitmap zzg;
    private PendingIntent zzh;
    private int zzi;

    private zzbd() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbd) {
            zzbd zzbdVar = (zzbd) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzbdVar.zza)) && icd.a(this.zzb, zzbdVar.zzb) && icd.a(this.zzc, zzbdVar.zzc) && icd.a(this.zzd, zzbdVar.zzd) && icd.a(this.zze, zzbdVar.zze) && icd.a(this.zzf, zzbdVar.zzf) && icd.a(this.zzg, zzbdVar.zzg) && icd.a(this.zzh, zzbdVar.zzh) && icd.a(Integer.valueOf(this.zzi), Integer.valueOf(zzbdVar.zzi))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, Integer.valueOf(this.zzi));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.H(parcel, 5, this.zze, false);
        xoh.F(parcel, 6, this.zzg, i, false);
        xoh.F(parcel, 7, this.zzh, i, false);
        xoh.H(parcel, 8, this.zzf, false);
        xoh.u(parcel, 9, this.zzi);
        xoh.b(parcel, iA);
    }

    public zzbd(int i, String str, Bitmap bitmap, String str2, @Nullable String str3, @Nullable String str4, @Nullable Bitmap bitmap2, PendingIntent pendingIntent, int i2) {
        this.zza = i;
        this.zzb = str;
        this.zzc = bitmap;
        this.zzd = str2;
        this.zze = str3;
        this.zzf = str4;
        this.zzg = bitmap2;
        this.zzh = pendingIntent;
        this.zzi = i2;
    }
}
