package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzhx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhx> CREATOR = new zzhy();
    private final byte[] zza;

    public zzhx(byte[] bArr) {
        this.zza = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] bArr = this.zza;
        int iA = xoh.a(parcel);
        xoh.l(parcel, 1, (byte[]) bArr.clone(), false);
        xoh.b(parcel, iA);
    }
}
