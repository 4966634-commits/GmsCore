package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationSettingsStates;

/* loaded from: classes3.dex */
public final class cjq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
        boolean zY5 = false;
        boolean zY6 = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 2:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 3:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 4:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    break;
                case 5:
                    zY5 = SafeParcelReader.y(parcel, iF);
                    break;
                case 6:
                    zY6 = SafeParcelReader.y(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new LocationSettingsStates(zY, zY2, zY3, zY4, zY5, zY6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new LocationSettingsStates[i];
    }
}
