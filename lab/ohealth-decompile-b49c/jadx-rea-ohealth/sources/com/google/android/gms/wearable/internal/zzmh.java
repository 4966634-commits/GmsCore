package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzmh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmh> CREATOR = new zzmg();
    public final String zza;
    public final DataHolder zzb;

    public zzmh(String str, DataHolder dataHolder) {
        this.zza = str;
        this.zzb = dataHolder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.F(parcel, 2, this.zzb, i, false);
        xoh.b(parcel, iA);
    }
}
