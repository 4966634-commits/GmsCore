package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.request.GoalsReadRequest;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class kkq implements Parcelable.Creator<GoalsReadRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoalsReadRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        IBinder iBinderG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iBinderG = SafeParcelReader.G(parcel, iF);
            } else if (iX == 2) {
                SafeParcelReader.J(parcel, iF, arrayList, kkq.class.getClassLoader());
            } else if (iX == 3) {
                SafeParcelReader.J(parcel, iF, arrayList2, kkq.class.getClassLoader());
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                SafeParcelReader.J(parcel, iF, arrayList3, kkq.class.getClassLoader());
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GoalsReadRequest(iBinderG, arrayList, arrayList2, arrayList3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoalsReadRequest[] newArray(int i) {
        return new GoalsReadRequest[i];
    }
}
