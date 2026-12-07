package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.fitness.data.zzae;
import com.google.android.gms.fitness.result.SessionReadResult;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class csr implements Parcelable.Creator<SessionReadResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SessionReadResult createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayListV = null;
        ArrayList arrayListV2 = null;
        Status status = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                arrayListV = SafeParcelReader.v(parcel, iF, Session.CREATOR);
            } else if (iX == 2) {
                arrayListV2 = SafeParcelReader.v(parcel, iF, zzae.CREATOR);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                status = (Status) SafeParcelReader.q(parcel, iF, Status.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SessionReadResult(arrayListV, arrayListV2, status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SessionReadResult[] newArray(int i) {
        return new SessionReadResult[i];
    }
}
