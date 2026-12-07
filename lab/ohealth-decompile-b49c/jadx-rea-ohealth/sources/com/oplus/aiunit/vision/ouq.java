package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.request.zzbg;

/* loaded from: classes3.dex */
public final class ouq implements Parcelable.Creator<zzbg> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbg createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        IBinder iBinderG = null;
        IBinder iBinderG2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iBinderG = SafeParcelReader.G(parcel, iF);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iBinderG2 = SafeParcelReader.G(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzbg(iBinderG, iBinderG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbg[] newArray(int i) {
        return new zzbg[i];
    }
}
