package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class p5t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzj zzjVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzj zzjVar2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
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
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    zzjVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzj) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzj.CREATOR);
                    break;
                case 8:
                    zzjVar2 = (com.google.android.gms.internal.mlkit_vision_barcode.zzj) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzj.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzk(strR, strR2, strR3, strR4, strR5, zzjVar, zzjVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzk[i];
    }
}
