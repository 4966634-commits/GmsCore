package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class xts implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
        boolean zY5 = false;
        String strR = null;
        IBinder iBinderG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 2:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 3:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 4:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 5:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 6:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 8:
                    zY5 = SafeParcelReader.y(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.common.zzp(strR, zY, zY2, iBinderG, zY3, zY4, zY5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.common.zzp[i];
    }
}
