package com.google.android.gms.internal.fitness;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.oplus.aiunit.vision.ber;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzet extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzet> CREATOR = new ber();
    private final DataSource zzkq;

    public zzet(DataSource dataSource) {
        this.zzkq = dataSource;
    }

    public final DataSource getDataSource() {
        return this.zzkq;
    }

    public final String toString() {
        return String.format("ApplicationUnregistrationRequest{%s}", this.zzkq);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzkq, i, false);
        xoh.b(parcel, iA);
    }
}
