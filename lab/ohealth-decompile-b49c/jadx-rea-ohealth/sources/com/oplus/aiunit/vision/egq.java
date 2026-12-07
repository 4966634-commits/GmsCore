package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.response.SafeParcelResponse;

/* loaded from: classes3.dex */
public final class egq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Parcel parcelO = null;
        int iH = 0;
        com.google.android.gms.common.server.response.zan zanVar = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 2) {
                parcelO = SafeParcelReader.o(parcel, iF);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zanVar = (com.google.android.gms.common.server.response.zan) SafeParcelReader.q(parcel, iF, com.google.android.gms.common.server.response.zan.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SafeParcelResponse(iH, parcelO, zanVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SafeParcelResponse[i];
    }
}
