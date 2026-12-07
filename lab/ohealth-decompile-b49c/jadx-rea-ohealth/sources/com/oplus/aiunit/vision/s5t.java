package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class s5t implements Parcelable.Creator<SignInConfiguration> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInConfiguration createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        GoogleSignInOptions googleSignInOptions = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 2) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                googleSignInOptions = (GoogleSignInOptions) SafeParcelReader.q(parcel, iF, GoogleSignInOptions.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SignInConfiguration(strR, googleSignInOptions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInConfiguration[] newArray(int i) {
        return new SignInConfiguration[i];
    }
}
