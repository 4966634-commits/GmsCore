package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class e5r implements Parcelable.Creator<SignInAccount> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInAccount createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strR2 = "";
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 4) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 7) {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.q(parcel, iF, GoogleSignInAccount.CREATOR);
            } else if (iX != 8) {
                SafeParcelReader.O(parcel, iF);
            } else {
                strR2 = SafeParcelReader.r(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SignInAccount(strR, googleSignInAccount, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInAccount[] newArray(int i) {
        return new SignInAccount[i];
    }
}
