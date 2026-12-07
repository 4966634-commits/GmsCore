package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class zzgd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayListV = null;
        String strR = null;
        Long L = null;
        int iH = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 3:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 4:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 5:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    break;
                case 6:
                    arrayListV = SafeParcelReader.v(parcel, iF, zzb.CREATOR);
                    break;
                case 7:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 8:
                    L = SafeParcelReader.L(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzgc(iH, zY, zY2, zY3, zY4, arrayListV, strR, L);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzgc[i];
    }
}
