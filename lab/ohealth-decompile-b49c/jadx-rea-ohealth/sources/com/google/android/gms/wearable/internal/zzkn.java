package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzkn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkn> CREATOR = new zzko();
    public final String zza;
    public final long zzb;

    @Nullable
    public final byte[] zzc;
    public final long zzd;
    public final boolean zze;

    public zzkn(String str, long j, @Nullable byte[] bArr, long j2, boolean z) {
        this.zza = str;
        this.zzb = j;
        this.zzc = bArr;
        this.zzd = j2;
        this.zze = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.z(parcel, 2, this.zzb);
        xoh.l(parcel, 3, this.zzc, false);
        xoh.z(parcel, 4, this.zzd);
        xoh.g(parcel, 5, this.zze);
        xoh.b(parcel, iA);
    }
}
