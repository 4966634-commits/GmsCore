package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzjr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjr> CREATOR = new zzjs();
    public final int zza;
    public final int zzb;
    public final byte[] zzc;

    public zzjr(int i, int i2, byte[] bArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.u(parcel, 2, this.zzb);
        xoh.l(parcel, 3, this.zzc, false);
        xoh.b(parcel, iA);
    }
}
