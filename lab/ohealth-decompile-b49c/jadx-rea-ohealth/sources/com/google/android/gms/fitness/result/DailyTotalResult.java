package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.oplus.aiunit.vision.erq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class DailyTotalResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<DailyTotalResult> CREATOR = new erq();

    @Nullable
    private final DataSet zzls;
    private final Status zzsv;

    public DailyTotalResult(@RecentlyNonNull Status status, @Nullable DataSet dataSet) {
        this.zzsv = status;
        this.zzls = dataSet;
    }

    @RecentlyNonNull
    public static DailyTotalResult zza(@RecentlyNonNull Status status, @RecentlyNonNull DataType dataType) {
        return new DailyTotalResult(status, DataSet.builder(new DataSource.a().d(1).b(dataType).a()).b());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DailyTotalResult)) {
            return false;
        }
        DailyTotalResult dailyTotalResult = (DailyTotalResult) obj;
        return this.zzsv.equals(dailyTotalResult.zzsv) && icd.a(this.zzls, dailyTotalResult.zzls);
    }

    @Override // com.oplus.aiunit.vision.p2h
    @RecentlyNonNull
    public Status getStatus() {
        return this.zzsv;
    }

    @RecentlyNullable
    public DataSet getTotal() {
        return this.zzls;
    }

    public int hashCode() {
        return icd.b(this.zzsv, this.zzls);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("status", this.zzsv).a("dataPoint", this.zzls).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getStatus(), i, false);
        xoh.F(parcel, 2, getTotal(), i, false);
        xoh.b(parcel, iA);
    }
}
