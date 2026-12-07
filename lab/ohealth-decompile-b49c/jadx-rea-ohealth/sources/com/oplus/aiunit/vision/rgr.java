package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.Goal;
import com.google.android.gms.fitness.result.GoalsResult;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class rgr implements Parcelable.Creator<GoalsResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoalsResult createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Status status = null;
        ArrayList arrayListV = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                status = (Status) SafeParcelReader.q(parcel, iF, Status.CREATOR);
            } else if (iX != 2) {
                SafeParcelReader.O(parcel, iF);
            } else {
                arrayListV = SafeParcelReader.v(parcel, iF, Goal.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GoalsResult(status, arrayListV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoalsResult[] newArray(int i) {
        return new GoalsResult[i];
    }
}
