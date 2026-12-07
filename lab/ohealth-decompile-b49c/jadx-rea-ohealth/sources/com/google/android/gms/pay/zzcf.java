package com.google.android.gms.pay;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.k0r;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzcf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcf> CREATOR = new k0r();
    private String zza;
    private String zzb;
    private String zzc;
    private PendingIntent zzd;

    @Nullable
    private String zze;

    @Nullable
    private PendingIntent zzf;
    private Bitmap zzg;
    private Bitmap[] zzh;

    @Nullable
    private zzc zzi;

    private zzcf() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzcf) {
            zzcf zzcfVar = (zzcf) obj;
            if (icd.a(this.zza, zzcfVar.zza) && icd.a(this.zzb, zzcfVar.zzb) && icd.a(this.zzc, zzcfVar.zzc) && icd.a(this.zzd, zzcfVar.zzd) && icd.a(this.zze, zzcfVar.zze) && icd.a(this.zzf, zzcfVar.zzf) && icd.a(this.zzg, zzcfVar.zzg) && Arrays.equals(this.zzh, zzcfVar.zzh) && icd.a(this.zzi, zzcfVar.zzi)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, Integer.valueOf(Arrays.hashCode(this.zzh)), this.zzi);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.zza, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.F(parcel, 4, this.zzd, i, false);
        xoh.H(parcel, 5, this.zze, false);
        xoh.F(parcel, 6, this.zzf, i, false);
        xoh.F(parcel, 7, this.zzg, i, false);
        xoh.K(parcel, 8, this.zzh, i, false);
        xoh.F(parcel, 9, this.zzi, i, false);
        xoh.b(parcel, iA);
    }

    public zzcf(String str, String str2, String str3, PendingIntent pendingIntent, @Nullable String str4, @Nullable PendingIntent pendingIntent2, Bitmap bitmap, Bitmap[] bitmapArr, @Nullable zzc zzcVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = pendingIntent;
        this.zze = str4;
        this.zzf = pendingIntent2;
        this.zzg = bitmap;
        this.zzh = bitmapArr;
        this.zzi = zzcVar;
    }
}
