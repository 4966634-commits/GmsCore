package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.j2t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new j2t();
    public int zza;
    public String zzb;
    public String zzc;
    public int zzd;
    public Point[] zze;
    public zzn zzf;
    public zzq zzg;
    public zzr zzh;
    public zzt zzi;
    public zzs zzj;
    public zzo zzk;
    public zzk zzl;
    public zzl zzm;
    public zzm zzn;
    public byte[] zzo;
    public boolean zzp;
    public double zzq;

    public zzu() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, this.zza);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.u(parcel, 5, this.zzd);
        xoh.K(parcel, 6, this.zze, i, false);
        xoh.F(parcel, 7, this.zzf, i, false);
        xoh.F(parcel, 8, this.zzg, i, false);
        xoh.F(parcel, 9, this.zzh, i, false);
        xoh.F(parcel, 10, this.zzi, i, false);
        xoh.F(parcel, 11, this.zzj, i, false);
        xoh.F(parcel, 12, this.zzk, i, false);
        xoh.F(parcel, 13, this.zzl, i, false);
        xoh.F(parcel, 14, this.zzm, i, false);
        xoh.F(parcel, 15, this.zzn, i, false);
        xoh.l(parcel, 16, this.zzo, false);
        xoh.g(parcel, 17, this.zzp);
        xoh.n(parcel, 18, this.zzq);
        xoh.b(parcel, iA);
    }

    public zzu(int i, String str, String str2, int i2, Point[] pointArr, zzn zznVar, zzq zzqVar, zzr zzrVar, zzt zztVar, zzs zzsVar, zzo zzoVar, zzk zzkVar, zzl zzlVar, zzm zzmVar, byte[] bArr, boolean z, double d) {
        this.zza = i;
        this.zzb = str;
        this.zzo = bArr;
        this.zzc = str2;
        this.zzd = i2;
        this.zze = pointArr;
        this.zzp = z;
        this.zzq = d;
        this.zzf = zznVar;
        this.zzg = zzqVar;
        this.zzh = zzrVar;
        this.zzi = zztVar;
        this.zzj = zzsVar;
        this.zzk = zzoVar;
        this.zzl = zzkVar;
        this.zzm = zzlVar;
        this.zzn = zzmVar;
    }
}
