package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.j7t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new j7t();
    public String zza;
    public String zzb;
    public String zzc;
    public String zzd;
    public String zze;
    public String zzf;
    public String zzg;
    public String zzh;
    public String zzi;
    public String zzj;
    public String zzk;
    public String zzl;
    public String zzm;
    public String zzn;

    public zzm() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, this.zza, false);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.H(parcel, 5, this.zzd, false);
        xoh.H(parcel, 6, this.zze, false);
        xoh.H(parcel, 7, this.zzf, false);
        xoh.H(parcel, 8, this.zzg, false);
        xoh.H(parcel, 9, this.zzh, false);
        xoh.H(parcel, 10, this.zzi, false);
        xoh.H(parcel, 11, this.zzj, false);
        xoh.H(parcel, 12, this.zzk, false);
        xoh.H(parcel, 13, this.zzl, false);
        xoh.H(parcel, 14, this.zzm, false);
        xoh.H(parcel, 15, this.zzn, false);
        xoh.b(parcel, iA);
    }

    public zzm(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = str6;
        this.zzg = str7;
        this.zzh = str8;
        this.zzi = str9;
        this.zzj = str10;
        this.zzk = str11;
        this.zzl = str12;
        this.zzm = str13;
        this.zzn = str14;
    }
}
