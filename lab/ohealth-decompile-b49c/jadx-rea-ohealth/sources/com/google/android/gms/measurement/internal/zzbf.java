package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.ktq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbf> CREATOR = new ktq();
    public final String zza;
    public final zzba zzb;
    public final String zzc;
    public final long zzd;

    public zzbf(zzbf zzbfVar, long j) {
        ise.l(zzbfVar);
        this.zza = zzbfVar.zza;
        this.zzb = zzbfVar.zzb;
        this.zzc = zzbfVar.zzc;
        this.zzd = j;
    }

    public final String toString() {
        return "origin=" + this.zzc + ",name=" + this.zza + ",params=" + String.valueOf(this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, this.zza, false);
        xoh.F(parcel, 3, this.zzb, i, false);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.z(parcel, 5, this.zzd);
        xoh.b(parcel, iA);
    }

    public zzbf(String str, zzba zzbaVar, String str2, long j) {
        this.zza = str;
        this.zzb = zzbaVar;
        this.zzc = str2;
        this.zzd = j;
    }
}
