package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.g7t;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

@KeepName
/* loaded from: classes3.dex */
public final class RawBucket extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<RawBucket> CREATOR = new g7t();
    public final long zzkr;
    public final long zzks;

    @RecentlyNullable
    public final Session zzky;

    @RecentlyNonNull
    public final List<RawDataSet> zzlh;
    public final int zzli;
    public final int zzny;

    public RawBucket(long j, long j2, @Nullable Session session, int i, @RecentlyNonNull List<RawDataSet> list, int i2) {
        this.zzkr = j;
        this.zzks = j2;
        this.zzky = session;
        this.zzny = i;
        this.zzlh = list;
        this.zzli = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawBucket)) {
            return false;
        }
        RawBucket rawBucket = (RawBucket) obj;
        return this.zzkr == rawBucket.zzkr && this.zzks == rawBucket.zzks && this.zzny == rawBucket.zzny && icd.a(this.zzlh, rawBucket.zzlh) && this.zzli == rawBucket.zzli;
    }

    public final int hashCode() {
        return icd.b(Long.valueOf(this.zzkr), Long.valueOf(this.zzks), Integer.valueOf(this.zzli));
    }

    @RecentlyNonNull
    public final String toString() {
        return icd.c(this).a("startTime", Long.valueOf(this.zzkr)).a("endTime", Long.valueOf(this.zzks)).a("activity", Integer.valueOf(this.zzny)).a("dataSets", this.zzlh).a("bucketType", Integer.valueOf(this.zzli)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zzkr);
        xoh.z(parcel, 2, this.zzks);
        xoh.F(parcel, 3, this.zzky, i, false);
        xoh.u(parcel, 4, this.zzny);
        xoh.L(parcel, 5, this.zzlh, false);
        xoh.u(parcel, 6, this.zzli);
        xoh.b(parcel, iA);
    }

    public RawBucket(@RecentlyNonNull Bucket bucket, @RecentlyNonNull List<DataSource> list) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.zzkr = bucket.getStartTime(timeUnit);
        this.zzks = bucket.getEndTime(timeUnit);
        this.zzky = bucket.getSession();
        this.zzny = bucket.zzd();
        this.zzli = bucket.getBucketType();
        List<DataSet> dataSets = bucket.getDataSets();
        this.zzlh = new ArrayList(dataSets.size());
        Iterator<DataSet> it = dataSets.iterator();
        while (it.hasNext()) {
            this.zzlh.add(new RawDataSet(it.next(), list));
        }
    }
}
