package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class j2s implements Parcelable.Creator<HintRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ HintRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        CredentialPickerConfig credentialPickerConfig = null;
        String[] strArrS = null;
        String strR = null;
        String strR2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX != 1000) {
                switch (iX) {
                    case 1:
                        credentialPickerConfig = (CredentialPickerConfig) SafeParcelReader.q(parcel, iF, CredentialPickerConfig.CREATOR);
                        break;
                    case 2:
                        zY = SafeParcelReader.y(parcel, iF);
                        break;
                    case 3:
                        zY2 = SafeParcelReader.y(parcel, iF);
                        break;
                    case 4:
                        strArrS = SafeParcelReader.s(parcel, iF);
                        break;
                    case 5:
                        zY3 = SafeParcelReader.y(parcel, iF);
                        break;
                    case 6:
                        strR = SafeParcelReader.r(parcel, iF);
                        break;
                    case 7:
                        strR2 = SafeParcelReader.r(parcel, iF);
                        break;
                    default:
                        SafeParcelReader.O(parcel, iF);
                        break;
                }
            } else {
                iH = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new HintRequest(iH, credentialPickerConfig, zY, zY2, strArrS, zY3, strR, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ HintRequest[] newArray(int i) {
        return new HintRequest[i];
    }
}
