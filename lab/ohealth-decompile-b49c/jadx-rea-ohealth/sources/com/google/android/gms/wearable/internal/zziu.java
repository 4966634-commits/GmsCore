package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zziu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zziu> CREATOR = new zzit();
    public final int zza;
    public final boolean zzb;

    public zziu(int i, boolean z) {
        this.zza = i;
        this.zzb = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        xoh.g(parcel, 3, this.zzb);
        xoh.b(parcel, iA);
    }
}
