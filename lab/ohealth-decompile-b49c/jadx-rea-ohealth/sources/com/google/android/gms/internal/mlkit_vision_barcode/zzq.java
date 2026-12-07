package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xjq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new xjq();
    public int zza;
    public String zzb;

    public zzq() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, this.zza);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.b(parcel, iA);
    }

    public zzq(int i, String str) {
        this.zza = i;
        this.zzb = str;
    }
}
