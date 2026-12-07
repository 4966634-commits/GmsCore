package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.Bucket;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzbf;
import com.oplus.aiunit.vision.cls;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class DataReadRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataReadRequest> CREATOR = new cls();
    public static final int NO_LIMIT = 0;
    private final int limit;
    private final long zzkr;
    private final long zzks;
    private final List<DataType> zzlf;
    private final int zzli;
    private final List<DataSource> zzqq;
    private final List<DataType> zzqx;
    private final List<DataSource> zzqy;
    private final long zzqz;
    private final DataSource zzra;
    private final boolean zzrb;
    private final boolean zzrc;

    @Nullable
    private final com.google.android.gms.internal.fitness.zzbc zzrd;
    private final List<Long> zzre;
    private final List<Long> zzrf;

    public static class a {
        public static /* synthetic */ List a(a aVar) {
            throw null;
        }

        public static /* synthetic */ List b(a aVar) {
            throw null;
        }

        public static /* synthetic */ long c(a aVar) {
            throw null;
        }

        public static /* synthetic */ long d(a aVar) {
            throw null;
        }

        public static /* synthetic */ List e(a aVar) {
            throw null;
        }

        public static /* synthetic */ List f(a aVar) {
            throw null;
        }

        public static /* synthetic */ int g(a aVar) {
            throw null;
        }

        public static /* synthetic */ long h(a aVar) {
            throw null;
        }

        public static /* synthetic */ DataSource i(a aVar) {
            throw null;
        }

        public static /* synthetic */ int j(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean k(a aVar) {
            throw null;
        }

        public static /* synthetic */ List l(a aVar) {
            throw null;
        }

        public static /* synthetic */ List m(a aVar) {
            throw null;
        }
    }

    public DataReadRequest(List<DataType> list, List<DataSource> list2, long j, long j2, List<DataType> list3, List<DataSource> list4, int i, long j3, DataSource dataSource, int i2, boolean z, boolean z2, @Nullable IBinder iBinder, List<Long> list5, List<Long> list6) {
        this.zzlf = list;
        this.zzqq = list2;
        this.zzkr = j;
        this.zzks = j2;
        this.zzqx = list3;
        this.zzqy = list4;
        this.zzli = i;
        this.zzqz = j3;
        this.zzra = dataSource;
        this.limit = i2;
        this.zzrb = z;
        this.zzrc = z2;
        this.zzrd = iBinder == null ? null : zzbf.zzc(iBinder);
        List<Long> list7 = list5 == null ? Collections.EMPTY_LIST : list5;
        this.zzre = list7;
        List<Long> list8 = list6 == null ? Collections.EMPTY_LIST : list6;
        this.zzrf = list8;
        ise.b(list7.size() == list8.size(), "Unequal number of interval start and end times.");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataReadRequest)) {
            return false;
        }
        DataReadRequest dataReadRequest = (DataReadRequest) obj;
        return this.zzlf.equals(dataReadRequest.zzlf) && this.zzqq.equals(dataReadRequest.zzqq) && this.zzkr == dataReadRequest.zzkr && this.zzks == dataReadRequest.zzks && this.zzli == dataReadRequest.zzli && this.zzqy.equals(dataReadRequest.zzqy) && this.zzqx.equals(dataReadRequest.zzqx) && icd.a(this.zzra, dataReadRequest.zzra) && this.zzqz == dataReadRequest.zzqz && this.zzrc == dataReadRequest.zzrc && this.limit == dataReadRequest.limit && this.zzrb == dataReadRequest.zzrb && icd.a(this.zzrd, dataReadRequest.zzrd);
    }

    @RecentlyNullable
    public DataSource getActivityDataSource() {
        return this.zzra;
    }

    @RecentlyNonNull
    public List<DataSource> getAggregatedDataSources() {
        return this.zzqy;
    }

    @RecentlyNonNull
    public List<DataType> getAggregatedDataTypes() {
        return this.zzqx;
    }

    public long getBucketDuration(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzqz, TimeUnit.MILLISECONDS);
    }

    public int getBucketType() {
        return this.zzli;
    }

    @RecentlyNonNull
    public List<DataSource> getDataSources() {
        return this.zzqq;
    }

    @RecentlyNonNull
    public List<DataType> getDataTypes() {
        return this.zzlf;
    }

    public long getEndTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzks, TimeUnit.MILLISECONDS);
    }

    public int getLimit() {
        return this.limit;
    }

    public long getStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzkr, TimeUnit.MILLISECONDS);
    }

    public int hashCode() {
        return icd.b(Integer.valueOf(this.zzli), Long.valueOf(this.zzkr), Long.valueOf(this.zzks));
    }

    @RecentlyNonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DataReadRequest{");
        if (!this.zzlf.isEmpty()) {
            Iterator<DataType> it = this.zzlf.iterator();
            while (it.hasNext()) {
                sb.append(it.next().zzm());
                sb.append(" ");
            }
        }
        if (!this.zzqq.isEmpty()) {
            Iterator<DataSource> it2 = this.zzqq.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next().toDebugString());
                sb.append(" ");
            }
        }
        if (this.zzli != 0) {
            sb.append("bucket by ");
            sb.append(Bucket.zza(this.zzli));
            if (this.zzqz > 0) {
                sb.append(" >");
                sb.append(this.zzqz);
                sb.append("ms");
            }
            sb.append(": ");
        }
        if (!this.zzqx.isEmpty()) {
            Iterator<DataType> it3 = this.zzqx.iterator();
            while (it3.hasNext()) {
                sb.append(it3.next().zzm());
                sb.append(" ");
            }
        }
        if (!this.zzqy.isEmpty()) {
            Iterator<DataSource> it4 = this.zzqy.iterator();
            while (it4.hasNext()) {
                sb.append(it4.next().toDebugString());
                sb.append(" ");
            }
        }
        sb.append(String.format(Locale.US, "(%tF %tT - %tF %tT)", Long.valueOf(this.zzkr), Long.valueOf(this.zzkr), Long.valueOf(this.zzks), Long.valueOf(this.zzks)));
        if (this.zzra != null) {
            sb.append("activities: ");
            sb.append(this.zzra.toDebugString());
        }
        if (this.zzrc) {
            sb.append(" +server");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getDataTypes(), false);
        xoh.L(parcel, 2, getDataSources(), false);
        xoh.z(parcel, 3, this.zzkr);
        xoh.z(parcel, 4, this.zzks);
        xoh.L(parcel, 5, getAggregatedDataTypes(), false);
        xoh.L(parcel, 6, getAggregatedDataSources(), false);
        xoh.u(parcel, 7, getBucketType());
        xoh.z(parcel, 8, this.zzqz);
        xoh.F(parcel, 9, getActivityDataSource(), i, false);
        xoh.u(parcel, 10, getLimit());
        xoh.g(parcel, 12, this.zzrb);
        xoh.g(parcel, 13, this.zzrc);
        com.google.android.gms.internal.fitness.zzbc zzbcVar = this.zzrd;
        xoh.t(parcel, 14, zzbcVar == null ? null : zzbcVar.asBinder(), false);
        xoh.B(parcel, 18, this.zzre, false);
        xoh.B(parcel, 19, this.zzrf, false);
        xoh.b(parcel, iA);
    }

    private DataReadRequest(a aVar) {
        this((List<DataType>) a.a(aVar), (List<DataSource>) a.b(aVar), a.c(aVar), a.d(aVar), (List<DataType>) a.e(aVar), (List<DataSource>) a.f(aVar), a.g(aVar), a.h(aVar), a.i(aVar), a.j(aVar), false, a.k(aVar), (com.google.android.gms.internal.fitness.zzbc) null, (List<Long>) a.l(aVar), (List<Long>) a.m(aVar));
    }

    public DataReadRequest(DataReadRequest dataReadRequest, com.google.android.gms.internal.fitness.zzbc zzbcVar) {
        this(dataReadRequest.zzlf, dataReadRequest.zzqq, dataReadRequest.zzkr, dataReadRequest.zzks, dataReadRequest.zzqx, dataReadRequest.zzqy, dataReadRequest.zzli, dataReadRequest.zzqz, dataReadRequest.zzra, dataReadRequest.limit, dataReadRequest.zzrb, dataReadRequest.zzrc, zzbcVar, dataReadRequest.zzre, dataReadRequest.zzrf);
    }

    private DataReadRequest(List<DataType> list, List<DataSource> list2, long j, long j2, List<DataType> list3, List<DataSource> list4, int i, long j3, DataSource dataSource, int i2, boolean z, boolean z2, @Nullable com.google.android.gms.internal.fitness.zzbc zzbcVar, List<Long> list5, List<Long> list6) {
        this(list, list2, j, j2, list3, list4, i, j3, dataSource, i2, z, z2, zzbcVar == null ? null : zzbcVar.asBinder(), list5, list6);
    }
}
