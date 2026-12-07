package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.wnq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new wnq();
    public int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    public int zze;

    public zzan() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, this.zza);
        xoh.u(parcel, 3, this.zzb);
        xoh.u(parcel, 4, this.zzc);
        xoh.z(parcel, 5, this.zzd);
        xoh.u(parcel, 6, this.zze);
        xoh.b(parcel, iA);
    }

    public zzan(int i, int i2, int i3, long j, int i4) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = j;
        this.zze = i4;
    }
}
