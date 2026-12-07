package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzar;
import com.google.android.gms.pay.zzat;

/* loaded from: classes3.dex */
public final class bpq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 14343392;
        zzat zzatVar = null;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        Bitmap bitmap = null;
        String strR4 = null;
        PendingIntent pendingIntent = null;
        String strR5 = null;
        Bitmap bitmap2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    zzatVar = (zzat) SafeParcelReader.q(parcel, iF, zzat.CREATOR);
                    break;
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    bitmap = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
                    break;
                case 6:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
                    break;
                case 8:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    bitmap2 = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
                    break;
                case 10:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzar(zzatVar, strR, strR2, strR3, bitmap, strR4, pendingIntent, strR5, bitmap2, iH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzar[i];
    }
}
