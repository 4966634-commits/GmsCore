package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class y3t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        int iH5 = 0;
        int iH6 = 0;
        boolean zY = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 4:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    iH5 = SafeParcelReader.H(parcel, iF);
                    break;
                case 7:
                    iH6 = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 9:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzj(iH, iH2, iH3, iH4, iH5, iH6, zY, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzj[i];
    }
}
