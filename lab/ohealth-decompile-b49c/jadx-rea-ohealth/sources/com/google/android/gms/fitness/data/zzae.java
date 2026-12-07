package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.hlq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new hlq();
    private final Session zzky;
    private final DataSet zzls;

    public zzae(Session session, DataSet dataSet) {
        this.zzky = session;
        this.zzls = dataSet;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzae)) {
            return false;
        }
        zzae zzaeVar = (zzae) obj;
        return icd.a(this.zzky, zzaeVar.zzky) && icd.a(this.zzls, zzaeVar.zzls);
    }

    public final DataSet getDataSet() {
        return this.zzls;
    }

    public final Session getSession() {
        return this.zzky;
    }

    public final int hashCode() {
        return icd.b(this.zzky, this.zzls);
    }

    public final String toString() {
        return icd.c(this).a("session", this.zzky).a("dataSet", this.zzls).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzky, i, false);
        xoh.F(parcel, 2, this.zzls, i, false);
        xoh.b(parcel, iA);
    }
}
