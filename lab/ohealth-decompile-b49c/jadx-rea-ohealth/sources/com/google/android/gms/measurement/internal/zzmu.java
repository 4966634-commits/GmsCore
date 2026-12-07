package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.jks;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzmu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmu> CREATOR = new jks();
    public final String zza;
    public final long zzb;
    public final int zzc;

    public zzmu(String str, long j, int i) {
        this.zza = str;
        this.zzb = j;
        this.zzc = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.zza, false);
        xoh.z(parcel, 2, this.zzb);
        xoh.u(parcel, 3, this.zzc);
        xoh.b(parcel, iA);
    }
}
