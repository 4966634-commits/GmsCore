package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzdd;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e6r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        LocationRequest locationRequest = null;
        ArrayList arrayListV = null;
        String strR = null;
        String strR2 = null;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
        long jK = Long.MAX_VALUE;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                locationRequest = (LocationRequest) SafeParcelReader.q(parcel, iF, LocationRequest.CREATOR);
            } else if (iX != 5) {
                switch (iX) {
                    case 8:
                        zY = SafeParcelReader.y(parcel, iF);
                        break;
                    case 9:
                        zY2 = SafeParcelReader.y(parcel, iF);
                        break;
                    case 10:
                        strR = SafeParcelReader.r(parcel, iF);
                        break;
                    case 11:
                        zY3 = SafeParcelReader.y(parcel, iF);
                        break;
                    case 12:
                        zY4 = SafeParcelReader.y(parcel, iF);
                        break;
                    case 13:
                        strR2 = SafeParcelReader.r(parcel, iF);
                        break;
                    case 14:
                        jK = SafeParcelReader.K(parcel, iF);
                        break;
                    default:
                        SafeParcelReader.O(parcel, iF);
                        break;
                }
            } else {
                arrayListV = SafeParcelReader.v(parcel, iF, ClientIdentity.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzdd(locationRequest, arrayListV, zY, zY2, strR, zY3, zY4, strR2, jK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzdd[i];
    }
}
