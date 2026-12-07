package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.Goal;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator<Goal.Recurrence> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Goal.Recurrence createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        int iH2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH2 = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Goal.Recurrence(iH, iH2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Goal.Recurrence[] newArray(int i) {
        return new Goal.Recurrence[i];
    }
}
