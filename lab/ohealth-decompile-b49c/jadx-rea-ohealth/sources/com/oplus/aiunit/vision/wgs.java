package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class wgs implements Parcelable.Creator<SignInCredential> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInCredential createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        Uri uri = null;
        String strR5 = null;
        String strR6 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 2:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    uri = (Uri) SafeParcelReader.q(parcel, iF, Uri.CREATOR);
                    break;
                case 6:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    strR6 = SafeParcelReader.r(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SignInCredential(strR, strR2, strR3, strR4, uri, strR5, strR6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SignInCredential[] newArray(int i) {
        return new SignInCredential[i];
    }
}
