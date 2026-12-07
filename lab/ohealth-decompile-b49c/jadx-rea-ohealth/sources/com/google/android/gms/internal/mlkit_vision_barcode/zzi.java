package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.lrr;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new lrr();
    public int zza;
    public String[] zzb;

    public zzi() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, this.zza);
        xoh.I(parcel, 3, this.zzb, false);
        xoh.b(parcel, iA);
    }

    public zzi(int i, String[] strArr) {
        this.zza = i;
        this.zzb = strArr;
    }
}
