package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzkr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkr> CREATOR = new zzks();
    public final String zza;
    public final long zzb;

    @Nullable
    public final byte[] zzc;

    public zzkr(String str, long j, @Nullable byte[] bArr) {
        this.zza = str;
        this.zzb = j;
        this.zzc = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.z(parcel, 2, this.zzb);
        xoh.l(parcel, 3, this.zzc, false);
        xoh.b(parcel, iA);
    }
}
