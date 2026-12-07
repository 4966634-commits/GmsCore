package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class zze implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        int iH2 = 0;
        int iH3 = 0;
        D2DDevice d2DDevice = null;
        String strR = null;
        String strR2 = null;
        byte[] bArrG = null;
        String strR3 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    d2DDevice = (D2DDevice) SafeParcelReader.q(parcel, iF, D2DDevice.CREATOR);
                    break;
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    bArrG = SafeParcelReader.g(parcel, iF);
                    break;
                case 5:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 7:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 8:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 9:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 10:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 11:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new ConnectionRequest(d2DDevice, strR, strR2, bArrG, strR3, iH, zY, zY2, zY3, iH2, iH3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionRequest[i];
    }
}
