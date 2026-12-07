package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator<BeginSignInRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BeginSignInRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = null;
        String strR = null;
        boolean zY = false;
        BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                passwordRequestOptions = (BeginSignInRequest.PasswordRequestOptions) SafeParcelReader.q(parcel, iF, BeginSignInRequest.PasswordRequestOptions.CREATOR);
            } else if (iX == 2) {
                googleIdTokenRequestOptions = (BeginSignInRequest.GoogleIdTokenRequestOptions) SafeParcelReader.q(parcel, iF, BeginSignInRequest.GoogleIdTokenRequestOptions.CREATOR);
            } else if (iX == 3) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                zY = SafeParcelReader.y(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new BeginSignInRequest(passwordRequestOptions, googleIdTokenRequestOptions, strR, zY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BeginSignInRequest[] newArray(int i) {
        return new BeginSignInRequest[i];
    }
}
