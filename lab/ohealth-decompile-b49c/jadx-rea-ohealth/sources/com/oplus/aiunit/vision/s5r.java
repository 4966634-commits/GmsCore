package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzdb;

/* loaded from: classes3.dex */
public final class s5r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        IBinder iBinderG = null;
        IBinder iBinderG2 = null;
        PendingIntent pendingIntent = null;
        String strR = null;
        String strR2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 3:
                    iBinderG2 = SafeParcelReader.G(parcel, iF);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
                    break;
                case 5:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzdb(iH, iBinderG, iBinderG2, pendingIntent, strR, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzdb[i];
    }
}
