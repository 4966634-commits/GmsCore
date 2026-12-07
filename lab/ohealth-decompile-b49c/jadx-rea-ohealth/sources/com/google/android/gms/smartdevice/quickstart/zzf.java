package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.smartdevice.d2d.BootstrapAccount;
import com.google.android.gms.smartdevice.d2d.VerificationInfo;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class zzf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        int iH3 = 0;
        boolean zY2 = false;
        String strR = null;
        VerificationInfo verificationInfo = null;
        ArrayList arrayListV = null;
        String strR2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    verificationInfo = (VerificationInfo) SafeParcelReader.q(parcel, iF, VerificationInfo.CREATOR);
                    break;
                case 4:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 6:
                    arrayListV = SafeParcelReader.v(parcel, iF, BootstrapAccount.CREATOR);
                    break;
                case 7:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new QuickStartTargetEventData(iH, strR, verificationInfo, iH2, zY, arrayListV, iH3, strR2, zY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new QuickStartTargetEventData[i];
    }
}
