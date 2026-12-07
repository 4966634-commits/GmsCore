package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.oxr;
import com.oplus.aiunit.vision.rpq;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class SessionInsertRequest extends AbstractSafeParcelable {
    private final Session zzky;
    private final List<DataSet> zzlh;

    @Nullable
    private final zzcn zzql;
    private final List<DataPoint> zzsb;
    private static final TimeUnit zzsa = TimeUnit.MILLISECONDS;

    @RecentlyNonNull
    public static final Parcelable.Creator<SessionInsertRequest> CREATOR = new rpq();

    public static class a {
        public Session a;
        public final List<DataSet> b = new ArrayList();
        public final List<DataPoint> c = new ArrayList();
        public final List<DataSource> d = new ArrayList();

        @RecentlyNonNull
        public a a(@RecentlyNonNull DataSet dataSet) {
            ise.b(dataSet != null, "Must specify a valid data set.");
            DataSource dataSource = dataSet.getDataSource();
            ise.t(!this.d.contains(dataSource), "Data set for this data source %s is already added.", dataSource);
            ise.b(true ^ dataSet.getDataPoints().isEmpty(), "No data points specified in the input data set.");
            this.d.add(dataSource);
            this.b.add(dataSet);
            return this;
        }

        @RecentlyNonNull
        public SessionInsertRequest b() {
            ise.s(this.a != null, "Must specify a valid session.");
            ise.s(this.a.getEndTime(TimeUnit.MILLISECONDS) != 0, "Must specify a valid end time, cannot insert a continuing session.");
            Iterator<DataSet> it = this.b.iterator();
            while (it.hasNext()) {
                Iterator<DataPoint> it2 = it.next().getDataPoints().iterator();
                while (it2.hasNext()) {
                    g(it2.next());
                }
            }
            Iterator<DataPoint> it3 = this.c.iterator();
            while (it3.hasNext()) {
                g(it3.next());
            }
            return new SessionInsertRequest(this);
        }

        @RecentlyNonNull
        public a c(@RecentlyNonNull Session session) {
            this.a = session;
            return this;
        }

        public final void g(DataPoint dataPoint) {
            Session session = this.a;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long startTime = session.getStartTime(timeUnit);
            long endTime = this.a.getEndTime(timeUnit);
            long timestamp = dataPoint.getTimestamp(timeUnit);
            boolean z = false;
            if (timestamp != 0) {
                if (timestamp < startTime || timestamp > endTime) {
                    timestamp = oxr.a(timestamp, timeUnit, SessionInsertRequest.zzsa);
                }
                ise.t(timestamp >= startTime && timestamp <= endTime, "Data point %s has time stamp outside session interval [%d, %d]", dataPoint, Long.valueOf(startTime), Long.valueOf(endTime));
                if (dataPoint.getTimestamp(timeUnit) != timestamp) {
                    Log.w("Fitness", String.format("Data point timestamp [%d] is truncated to [%d] to match the precision [%s] of the session start and end time", Long.valueOf(dataPoint.getTimestamp(timeUnit)), Long.valueOf(timestamp), SessionInsertRequest.zzsa));
                    dataPoint.setTimestamp(timestamp, timeUnit);
                }
            }
            long startTime2 = this.a.getStartTime(timeUnit);
            long endTime2 = this.a.getEndTime(timeUnit);
            long startTime3 = dataPoint.getStartTime(timeUnit);
            long endTime3 = dataPoint.getEndTime(timeUnit);
            if (startTime3 == 0 || endTime3 == 0) {
                return;
            }
            if (endTime3 > endTime2) {
                endTime3 = oxr.a(endTime3, timeUnit, SessionInsertRequest.zzsa);
            }
            if (startTime3 >= startTime2 && endTime3 <= endTime2) {
                z = true;
            }
            ise.t(z, "Data point %s has start and end times outside session interval [%d, %d]", dataPoint, Long.valueOf(startTime2), Long.valueOf(endTime2));
            if (endTime3 != dataPoint.getEndTime(timeUnit)) {
                Log.w("Fitness", String.format("Data point end time [%d] is truncated to [%d] to match the precision [%s] of the session start and end time", Long.valueOf(dataPoint.getEndTime(timeUnit)), Long.valueOf(endTime3), SessionInsertRequest.zzsa));
                dataPoint.setTimeInterval(startTime3, endTime3, timeUnit);
            }
        }
    }

    public SessionInsertRequest(Session session, List<DataSet> list, List<DataPoint> list2, @Nullable IBinder iBinder) {
        this.zzky = session;
        this.zzlh = Collections.unmodifiableList(list);
        this.zzsb = Collections.unmodifiableList(list2);
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SessionInsertRequest)) {
            return false;
        }
        SessionInsertRequest sessionInsertRequest = (SessionInsertRequest) obj;
        return icd.a(this.zzky, sessionInsertRequest.zzky) && icd.a(this.zzlh, sessionInsertRequest.zzlh) && icd.a(this.zzsb, sessionInsertRequest.zzsb);
    }

    @RecentlyNonNull
    public List<DataPoint> getAggregateDataPoints() {
        return this.zzsb;
    }

    @RecentlyNonNull
    public List<DataSet> getDataSets() {
        return this.zzlh;
    }

    @RecentlyNonNull
    public Session getSession() {
        return this.zzky;
    }

    public int hashCode() {
        return icd.b(this.zzky, this.zzlh, this.zzsb);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("session", this.zzky).a("dataSets", this.zzlh).a("aggregateDataPoints", this.zzsb).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getSession(), i, false);
        xoh.L(parcel, 2, getDataSets(), false);
        xoh.L(parcel, 3, getAggregateDataPoints(), false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 4, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    private SessionInsertRequest(a aVar) {
        this(aVar.a, (List<DataSet>) aVar.b, (List<DataPoint>) aVar.c, (zzcn) null);
    }

    public SessionInsertRequest(SessionInsertRequest sessionInsertRequest, zzcn zzcnVar) {
        this(sessionInsertRequest.zzky, sessionInsertRequest.zzlh, sessionInsertRequest.zzsb, zzcnVar);
    }

    private SessionInsertRequest(Session session, List<DataSet> list, List<DataPoint> list2, @Nullable zzcn zzcnVar) {
        this.zzky = session;
        this.zzlh = Collections.unmodifiableList(list);
        this.zzsb = Collections.unmodifiableList(list2);
        this.zzql = zzcnVar;
    }
}
