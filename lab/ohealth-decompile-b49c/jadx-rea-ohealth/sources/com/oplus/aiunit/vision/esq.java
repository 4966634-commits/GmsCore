package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class esq implements Parcelable.Creator<ProxyResponse> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ProxyResponse createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        PendingIntent pendingIntent = null;
        Bundle bundleF = null;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH2 = SafeParcelReader.H(parcel, iF);
            } else if (iX == 2) {
                pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
            } else if (iX == 3) {
                iH3 = SafeParcelReader.H(parcel, iF);
            } else if (iX == 4) {
                bundleF = SafeParcelReader.f(parcel, iF);
            } else if (iX == 5) {
                bArrG = SafeParcelReader.g(parcel, iF);
            } else if (iX != 1000) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new ProxyResponse(iH, iH2, pendingIntent, iH3, bundleF, bArrG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ProxyResponse[] newArray(int i) {
        return new ProxyResponse[i];
    }
}
