package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class m6t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        com.google.android.gms.internal.mlkit_vision_barcode.zzp zzpVar = null;
        String strR = null;
        String strR2 = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzq[] zzqVarArr = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzn[] zznVarArr = null;
        String[] strArrS = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzi[] zziVarArr = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    zzpVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzp) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzp.CREATOR);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    zzqVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzq[]) SafeParcelReader.u(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzq.CREATOR);
                    break;
                case 6:
                    zznVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzn[]) SafeParcelReader.u(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzn.CREATOR);
                    break;
                case 7:
                    strArrS = SafeParcelReader.s(parcel, iF);
                    break;
                case 8:
                    zziVarArr = (com.google.android.gms.internal.mlkit_vision_barcode.zzi[]) SafeParcelReader.u(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzi.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzl(zzpVar, strR, strR2, zzqVarArr, zznVarArr, strArrS, zziVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new com.google.android.gms.internal.mlkit_vision_barcode.zzl[i];
    }
}
