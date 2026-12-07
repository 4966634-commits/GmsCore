package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.CredentialRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class ylr implements Parcelable.Creator<CredentialRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CredentialRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        String[] strArrS = null;
        CredentialPickerConfig credentialPickerConfig = null;
        CredentialPickerConfig credentialPickerConfig2 = null;
        String strR = null;
        String strR2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX != 1000) {
                switch (iX) {
                    case 1:
                        zY = SafeParcelReader.y(parcel, iF);
                        break;
                    case 2:
                        strArrS = SafeParcelReader.s(parcel, iF);
                        break;
                    case 3:
                        credentialPickerConfig = (CredentialPickerConfig) SafeParcelReader.q(parcel, iF, CredentialPickerConfig.CREATOR);
                        break;
                    case 4:
                        credentialPickerConfig2 = (CredentialPickerConfig) SafeParcelReader.q(parcel, iF, CredentialPickerConfig.CREATOR);
                        break;
                    case 5:
                        zY2 = SafeParcelReader.y(parcel, iF);
                        break;
                    case 6:
                        strR = SafeParcelReader.r(parcel, iF);
                        break;
                    case 7:
                        strR2 = SafeParcelReader.r(parcel, iF);
                        break;
                    case 8:
                        zY3 = SafeParcelReader.y(parcel, iF);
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
        return new CredentialRequest(iH, zY, strArrS, credentialPickerConfig, credentialPickerConfig2, zY2, strR, strR2, zY3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CredentialRequest[] newArray(int i) {
        return new CredentialRequest[i];
    }
}
