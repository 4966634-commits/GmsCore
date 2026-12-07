package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.alq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new alq();

    @Nullable
    public String zza;
    public String zzb;
    public zzno zzc;
    public long zzd;
    public boolean zze;

    @Nullable
    public String zzf;

    @Nullable
    public zzbf zzg;
    public long zzh;

    @Nullable
    public zzbf zzi;
    public long zzj;

    @Nullable
    public zzbf zzk;

    public zzac(zzac zzacVar) {
        ise.l(zzacVar);
        this.zza = zzacVar.zza;
        this.zzb = zzacVar.zzb;
        this.zzc = zzacVar.zzc;
        this.zzd = zzacVar.zzd;
        this.zze = zzacVar.zze;
        this.zzf = zzacVar.zzf;
        this.zzg = zzacVar.zzg;
        this.zzh = zzacVar.zzh;
        this.zzi = zzacVar.zzi;
        this.zzj = zzacVar.zzj;
        this.zzk = zzacVar.zzk;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, this.zza, false);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.F(parcel, 4, this.zzc, i, false);
        xoh.z(parcel, 5, this.zzd);
        xoh.g(parcel, 6, this.zze);
        xoh.H(parcel, 7, this.zzf, false);
        xoh.F(parcel, 8, this.zzg, i, false);
        xoh.z(parcel, 9, this.zzh);
        xoh.F(parcel, 10, this.zzi, i, false);
        xoh.z(parcel, 11, this.zzj);
        xoh.F(parcel, 12, this.zzk, i, false);
        xoh.b(parcel, iA);
    }

    public zzac(@Nullable String str, String str2, zzno zznoVar, long j, boolean z, @Nullable String str3, @Nullable zzbf zzbfVar, long j2, @Nullable zzbf zzbfVar2, long j3, @Nullable zzbf zzbfVar3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zznoVar;
        this.zzd = j;
        this.zze = z;
        this.zzf = str3;
        this.zzg = zzbfVar;
        this.zzh = j2;
        this.zzi = zzbfVar2;
        this.zzj = j3;
        this.zzk = zzbfVar3;
    }
}
