package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.request.zzar;

/* loaded from: classes3.dex */
public final class cpq implements Parcelable.Creator<zzar> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzar createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        IBinder iBinderG = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderG2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iBinderG = SafeParcelReader.G(parcel, iF);
            } else if (iX == 2) {
                pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iBinderG2 = SafeParcelReader.G(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzar(iBinderG, pendingIntent, iBinderG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzar[] newArray(int i) {
        return new zzar[i];
    }
}
