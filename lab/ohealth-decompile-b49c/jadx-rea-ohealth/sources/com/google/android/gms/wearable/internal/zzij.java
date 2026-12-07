package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzij extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzij> CREATOR = new zzik();
    public final int zza;
    public final zzbb zzb;

    public zzij(int i, zzbb zzbbVar) {
        this.zza = i;
        this.zzb = zzbbVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        xoh.F(parcel, 3, this.zzb, i, false);
        xoh.b(parcel, iA);
    }
}
