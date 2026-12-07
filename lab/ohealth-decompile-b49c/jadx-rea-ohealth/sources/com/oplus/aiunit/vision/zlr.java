package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zlr implements Parcelable.Creator<GetSignInIntentRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GetSignInIntentRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 2) {
                strR2 = SafeParcelReader.r(parcel, iF);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR3 = SafeParcelReader.r(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GetSignInIntentRequest(strR, strR2, strR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GetSignInIntentRequest[] newArray(int i) {
        return new GetSignInIntentRequest[i];
    }
}
