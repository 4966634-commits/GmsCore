package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.fsr;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.uiq;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

@KeepName
/* loaded from: classes3.dex */
public final class RawDataSet extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<RawDataSet> CREATOR = new uiq();
    public final int zzoa;

    @RecentlyNonNull
    public final List<RawDataPoint> zzoc;

    public RawDataSet(int i, @RecentlyNonNull List<RawDataPoint> list) {
        this.zzoa = i;
        this.zzoc = list;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawDataSet)) {
            return false;
        }
        RawDataSet rawDataSet = (RawDataSet) obj;
        return this.zzoa == rawDataSet.zzoa && icd.a(this.zzoc, rawDataSet.zzoc);
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zzoa));
    }

    @RecentlyNonNull
    public final String toString() {
        return String.format("RawDataSet{%s@[%s]}", Integer.valueOf(this.zzoa), this.zzoc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zzoa);
        xoh.L(parcel, 3, this.zzoc, false);
        xoh.b(parcel, iA);
    }

    public RawDataSet(@RecentlyNonNull DataSet dataSet, @RecentlyNonNull List<DataSource> list) {
        this.zzoc = dataSet.zza(list);
        this.zzoa = fsr.a(dataSet.getDataSource(), list);
    }
}
