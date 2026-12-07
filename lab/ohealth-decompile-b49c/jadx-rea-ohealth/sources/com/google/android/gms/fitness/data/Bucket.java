package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.bas;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.qar;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class Bucket extends AbstractSafeParcelable implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<Bucket> CREATOR = new qar();
    public static final int TYPE_ACTIVITY_SEGMENT = 4;
    public static final int TYPE_ACTIVITY_TYPE = 3;
    public static final int TYPE_SESSION = 2;
    public static final int TYPE_TIME = 1;
    private final long zzkr;
    private final long zzks;

    @Nullable
    private final Session zzky;
    private final int zzlg;
    private final List<DataSet> zzlh;
    private final int zzli;

    public Bucket(long j, long j2, @Nullable Session session, int i, List<DataSet> list, int i2) {
        this.zzkr = j;
        this.zzks = j2;
        this.zzky = session;
        this.zzlg = i;
        this.zzlh = list;
        this.zzli = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Bucket)) {
            return false;
        }
        Bucket bucket = (Bucket) obj;
        return this.zzkr == bucket.zzkr && this.zzks == bucket.zzks && this.zzlg == bucket.zzlg && icd.a(this.zzlh, bucket.zzlh) && this.zzli == bucket.zzli;
    }

    @RecentlyNonNull
    public String getActivity() {
        return bas.a(this.zzlg);
    }

    public int getBucketType() {
        return this.zzli;
    }

    @RecentlyNullable
    public DataSet getDataSet(@RecentlyNonNull DataType dataType) {
        for (DataSet dataSet : this.zzlh) {
            if (dataSet.getDataType().equals(dataType)) {
                return dataSet;
            }
        }
        return null;
    }

    @RecentlyNonNull
    public List<DataSet> getDataSets() {
        return this.zzlh;
    }

    public long getEndTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzks, TimeUnit.MILLISECONDS);
    }

    @RecentlyNullable
    public Session getSession() {
        return this.zzky;
    }

    public long getStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzkr, TimeUnit.MILLISECONDS);
    }

    public int hashCode() {
        return icd.b(Long.valueOf(this.zzkr), Long.valueOf(this.zzks), Integer.valueOf(this.zzlg), Integer.valueOf(this.zzli));
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("startTime", Long.valueOf(this.zzkr)).a("endTime", Long.valueOf(this.zzks)).a("activity", Integer.valueOf(this.zzlg)).a("dataSets", this.zzlh).a("bucketType", zza(this.zzli)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zzkr);
        xoh.z(parcel, 2, this.zzks);
        xoh.F(parcel, 3, getSession(), i, false);
        xoh.u(parcel, 4, this.zzlg);
        xoh.L(parcel, 5, getDataSets(), false);
        xoh.u(parcel, 6, getBucketType());
        xoh.b(parcel, iA);
    }

    public final boolean zza(@RecentlyNonNull Bucket bucket) {
        return this.zzkr == bucket.zzkr && this.zzks == bucket.zzks && this.zzlg == bucket.zzlg && this.zzli == bucket.zzli;
    }

    public final int zzd() {
        return this.zzlg;
    }

    @RecentlyNonNull
    public static String zza(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "bug" : "intervals" : "segment" : "type" : "session" : "time" : "none";
    }

    public Bucket(@RecentlyNonNull RawBucket rawBucket, @RecentlyNonNull List<DataSource> list) {
        long j = rawBucket.zzkr;
        long j2 = rawBucket.zzks;
        Session session = rawBucket.zzky;
        int i = rawBucket.zzny;
        List<RawDataSet> list2 = rawBucket.zzlh;
        ArrayList arrayList = new ArrayList(list2.size());
        Iterator<RawDataSet> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new DataSet(it.next(), list));
        }
        this(j, j2, session, i, arrayList, rawBucket.zzli);
    }
}
