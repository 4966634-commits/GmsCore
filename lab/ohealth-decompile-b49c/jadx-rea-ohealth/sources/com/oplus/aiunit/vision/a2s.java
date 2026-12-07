package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SignInPassword;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class a2s implements Parcelable.Creator<SavePasswordRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SavePasswordRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        SignInPassword signInPassword = null;
        String strR = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                signInPassword = (SignInPassword) SafeParcelReader.q(parcel, iF, SignInPassword.CREATOR);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR = SafeParcelReader.r(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SavePasswordRequest(signInPassword, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SavePasswordRequest[] newArray(int i) {
        return new SavePasswordRequest[i];
    }
}
