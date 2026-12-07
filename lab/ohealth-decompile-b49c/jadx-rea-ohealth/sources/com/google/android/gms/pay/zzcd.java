package com.google.android.gms.pay;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.b0r;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzcd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcd> CREATOR = new b0r();
    private int zza;
    private String zzb;
    private Bitmap zzc;

    @Nullable
    private Bitmap zzd;
    private String zze;
    private String zzf;
    private PendingIntent zzg;

    @Nullable
    private zzcf zzh;

    private zzcd() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzcd) {
            zzcd zzcdVar = (zzcd) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzcdVar.zza)) && icd.a(this.zzb, zzcdVar.zzb) && icd.a(this.zzc, zzcdVar.zzc) && icd.a(this.zzd, zzcdVar.zzd) && icd.a(this.zze, zzcdVar.zze) && icd.a(this.zzf, zzcdVar.zzf) && icd.a(this.zzg, zzcdVar.zzg) && icd.a(this.zzh, zzcdVar.zzh)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.F(parcel, 4, this.zzd, i, false);
        xoh.H(parcel, 5, this.zze, false);
        xoh.H(parcel, 6, this.zzf, false);
        xoh.F(parcel, 7, this.zzg, i, false);
        xoh.F(parcel, 8, this.zzh, i, false);
        xoh.b(parcel, iA);
    }

    public zzcd(int i, String str, Bitmap bitmap, @Nullable Bitmap bitmap2, String str2, String str3, PendingIntent pendingIntent, @Nullable zzcf zzcfVar) {
        this.zza = i;
        this.zzb = str;
        this.zzc = bitmap;
        this.zzd = bitmap2;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = pendingIntent;
        this.zzh = zzcfVar;
    }
}
