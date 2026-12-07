package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.IdToken;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class xyq implements Parcelable.Creator<Credential> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Credential createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        Uri uri = null;
        ArrayList arrayListV = null;
        String strR3 = null;
        String strR4 = null;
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
                    uri = (Uri) SafeParcelReader.q(parcel, iF, Uri.CREATOR);
                    break;
                case 4:
                    arrayListV = SafeParcelReader.v(parcel, iF, IdToken.CREATOR);
                    break;
                case 5:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                case 8:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 9:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 10:
                    strR6 = SafeParcelReader.r(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Credential(strR, strR2, uri, arrayListV, strR3, strR4, strR5, strR6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Credential[] newArray(int i) {
        return new Credential[i];
    }
}
