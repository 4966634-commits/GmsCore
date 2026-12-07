package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzkp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzkp> CREATOR = new zzkq();
    public final byte[] zza;

    public zzkp(byte[] bArr) {
        this.zza = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] bArr = this.zza;
        int iA = xoh.a(parcel);
        xoh.l(parcel, 1, bArr, false);
        xoh.b(parcel, iA);
    }
}
