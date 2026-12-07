package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.giq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class DataUpdateRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataUpdateRequest> CREATOR = new giq();
    private final long zzkr;
    private final long zzks;
    private final DataSet zzls;

    @Nullable
    private final zzcn zzql;

    public static class a {
        public long a;
        public long b;
        public DataSet c;

        @RecentlyNonNull
        public DataUpdateRequest a() {
            ise.q(this.a, "Must set a non-zero value for startTimeMillis/startTime");
            ise.q(this.b, "Must set a non-zero value for endTimeMillis/endTime");
            ise.m(this.c, "Must set the data set");
            for (DataPoint dataPoint : this.c.getDataPoints()) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long startTime = dataPoint.getStartTime(timeUnit);
                long endTime = dataPoint.getEndTime(timeUnit);
                ise.t(!(startTime > endTime || (startTime != 0 && startTime < this.a) || ((startTime != 0 && startTime > this.b) || endTime > this.b || endTime < this.a)), "Data Point's startTimeMillis %d, endTimeMillis %d should lie between timeRange provided in the request. StartTimeMillis %d, EndTimeMillis: %d", Long.valueOf(startTime), Long.valueOf(endTime), Long.valueOf(this.a), Long.valueOf(this.b));
            }
            return new DataUpdateRequest(this);
        }

        @RecentlyNonNull
        public a b(@RecentlyNonNull DataSet dataSet) {
            ise.m(dataSet, "Must set the data set");
            this.c = dataSet;
            return this;
        }

        @RecentlyNonNull
        public a c(long j, long j2, @RecentlyNonNull TimeUnit timeUnit) {
            ise.c(j > 0, "Invalid start time :%d", Long.valueOf(j));
            ise.c(j2 >= j, "Invalid end time :%d", Long.valueOf(j2));
            this.a = timeUnit.toMillis(j);
            this.b = timeUnit.toMillis(j2);
            return this;
        }
    }

    public DataUpdateRequest(long j, long j2, @RecentlyNonNull DataSet dataSet, @Nullable IBinder iBinder) {
        this.zzkr = j;
        this.zzks = j2;
        this.zzls = dataSet;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DataUpdateRequest)) {
            return false;
        }
        DataUpdateRequest dataUpdateRequest = (DataUpdateRequest) obj;
        return this.zzkr == dataUpdateRequest.zzkr && this.zzks == dataUpdateRequest.zzks && icd.a(this.zzls, dataUpdateRequest.zzls);
    }

    @RecentlyNonNull
    public DataSet getDataSet() {
        return this.zzls;
    }

    public long getEndTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzks, TimeUnit.MILLISECONDS);
    }

    public long getStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzkr, TimeUnit.MILLISECONDS);
    }

    public int hashCode() {
        return icd.b(Long.valueOf(this.zzkr), Long.valueOf(this.zzks), this.zzls);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("startTimeMillis", Long.valueOf(this.zzkr)).a("endTimeMillis", Long.valueOf(this.zzks)).a("dataSet", this.zzls).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zzkr);
        xoh.z(parcel, 2, this.zzks);
        xoh.F(parcel, 3, getDataSet(), i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 4, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public final long zzv() {
        return this.zzkr;
    }

    public final long zzw() {
        return this.zzks;
    }

    private DataUpdateRequest(a aVar) {
        this(aVar.a, aVar.b, aVar.c, null);
    }

    public DataUpdateRequest(@RecentlyNonNull DataUpdateRequest dataUpdateRequest, @RecentlyNonNull IBinder iBinder) {
        this(dataUpdateRequest.zzkr, dataUpdateRequest.zzks, dataUpdateRequest.getDataSet(), iBinder);
    }
}
