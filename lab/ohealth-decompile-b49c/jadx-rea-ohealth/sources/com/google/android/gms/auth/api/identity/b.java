package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements Parcelable.Creator<BeginSignInRequest.GoogleIdTokenRequestOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BeginSignInRequest.GoogleIdTokenRequestOptions createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        boolean zY = false;
        boolean zY2 = false;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        ArrayList<String> arrayListT = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 5:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    arrayListT = SafeParcelReader.t(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new BeginSignInRequest.GoogleIdTokenRequestOptions(zY, strR, strR2, zY2, strR3, arrayListT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BeginSignInRequest.GoogleIdTokenRequestOptions[] newArray(int i) {
        return new BeginSignInRequest.GoogleIdTokenRequestOptions[i];
    }
}
