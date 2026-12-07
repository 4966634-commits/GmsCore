package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.Goal;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.rgr;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class GoalsResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<GoalsResult> CREATOR = new rgr();
    private final Status zzsv;
    private final List<Goal> zzsy;

    public GoalsResult(@RecentlyNonNull Status status, @RecentlyNonNull List<Goal> list) {
        this.zzsv = status;
        this.zzsy = list;
    }

    @RecentlyNonNull
    public List<Goal> getGoals() {
        return this.zzsy;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @RecentlyNonNull
    public Status getStatus() {
        return this.zzsv;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getStatus(), i, false);
        xoh.L(parcel, 2, getGoals(), false);
        xoh.b(parcel, iA);
    }
}
