package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.camera.video.AudioStats;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.oplus.aiunit.vision.bas;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class Goal extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<Goal> CREATOR = new d();
    public static final int OBJECTIVE_TYPE_DURATION = 2;
    public static final int OBJECTIVE_TYPE_FREQUENCY = 3;
    public static final int OBJECTIVE_TYPE_METRIC = 1;
    private final long zznm;
    private final long zznn;
    private final List<Integer> zzno;
    private final Recurrence zznp;
    private final int zznq;
    private final MetricObjective zznr;
    private final DurationObjective zzns;
    private final FrequencyObjective zznt;

    public static class FrequencyObjective extends AbstractSafeParcelable {

        @RecentlyNonNull
        public static final Parcelable.Creator<FrequencyObjective> CREATOR = new c();
        private final int frequency;

        public FrequencyObjective(int i) {
            this.frequency = i;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof FrequencyObjective) && this.frequency == ((FrequencyObjective) obj).frequency;
        }

        public int getFrequency() {
            return this.frequency;
        }

        public int hashCode() {
            return this.frequency;
        }

        @RecentlyNonNull
        public String toString() {
            return icd.c(this).a(RecordCombinedLineChart.KEY_STEP_CADENCE, Integer.valueOf(this.frequency)).toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
            int iA = xoh.a(parcel);
            xoh.u(parcel, 1, getFrequency());
            xoh.b(parcel, iA);
        }
    }

    public static class MismatchedGoalException extends IllegalStateException {
        public MismatchedGoalException(@RecentlyNonNull String str) {
            super(str);
        }
    }

    public static class Recurrence extends AbstractSafeParcelable {

        @RecentlyNonNull
        public static final Parcelable.Creator<Recurrence> CREATOR = new a();
        public static final int UNIT_DAY = 1;
        public static final int UNIT_MONTH = 3;
        public static final int UNIT_WEEK = 2;
        private final int count;
        private final int zznx;

        public Recurrence(int i, int i2) {
            this.count = i;
            ise.r(i2 > 0 && i2 <= 3);
            this.zznx = i2;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Recurrence)) {
                return false;
            }
            Recurrence recurrence = (Recurrence) obj;
            return this.count == recurrence.count && this.zznx == recurrence.zznx;
        }

        public int getCount() {
            return this.count;
        }

        public int getUnit() {
            return this.zznx;
        }

        public int hashCode() {
            return this.zznx;
        }

        @RecentlyNonNull
        public String toString() {
            String str;
            icd.a aVarA = icd.c(this).a(DBDataCollection.COUNT, Integer.valueOf(this.count));
            int i = this.zznx;
            if (i == 1) {
                str = "day";
            } else if (i == 2) {
                str = "week";
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException("invalid unit value");
                }
                str = "month";
            }
            return aVarA.a(DBHealthIndicatorDetail.UNIT, str).toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
            int iA = xoh.a(parcel);
            xoh.u(parcel, 1, getCount());
            xoh.u(parcel, 2, getUnit());
            xoh.b(parcel, iA);
        }
    }

    public Goal(long j, long j2, List<Integer> list, Recurrence recurrence, int i, MetricObjective metricObjective, DurationObjective durationObjective, FrequencyObjective frequencyObjective) {
        this.zznm = j;
        this.zznn = j2;
        this.zzno = list;
        this.zznp = recurrence;
        this.zznq = i;
        this.zznr = metricObjective;
        this.zzns = durationObjective;
        this.zznt = frequencyObjective;
    }

    private static String zze(int i) {
        if (i == 0) {
            return "unknown";
        }
        if (i == 1) {
            return "metric";
        }
        if (i == 2) {
            return "duration";
        }
        if (i == 3) {
            return RecordCombinedLineChart.KEY_STEP_CADENCE;
        }
        throw new IllegalArgumentException("invalid objective type value");
    }

    private final void zzf(int i) {
        if (i != this.zznq) {
            throw new MismatchedGoalException(String.format("%s goal does not have %s objective", zze(this.zznq), zze(i)));
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Goal)) {
            return false;
        }
        Goal goal = (Goal) obj;
        return this.zznm == goal.zznm && this.zznn == goal.zznn && icd.a(this.zzno, goal.zzno) && icd.a(this.zznp, goal.zznp) && this.zznq == goal.zznq && icd.a(this.zznr, goal.zznr) && icd.a(this.zzns, goal.zzns) && icd.a(this.zznt, goal.zznt);
    }

    @RecentlyNullable
    public String getActivityName() {
        if (this.zzno.isEmpty() || this.zzno.size() > 1) {
            return null;
        }
        return bas.a(this.zzno.get(0).intValue());
    }

    public long getCreateTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zznm, TimeUnit.NANOSECONDS);
    }

    @RecentlyNonNull
    public DurationObjective getDurationObjective() {
        zzf(2);
        return this.zzns;
    }

    public long getEndTime(@RecentlyNonNull Calendar calendar, @RecentlyNonNull TimeUnit timeUnit) {
        if (this.zznp == null) {
            return timeUnit.convert(this.zznn, TimeUnit.NANOSECONDS);
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(calendar.getTime());
        int i = this.zznp.zznx;
        if (i == 1) {
            calendar2.add(5, 1);
            calendar2.set(11, 0);
            return timeUnit.convert(calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
        }
        if (i == 2) {
            calendar2.add(4, 1);
            calendar2.set(7, 2);
            calendar2.set(11, 0);
            return timeUnit.convert(calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
        }
        if (i == 3) {
            calendar2.add(2, 1);
            calendar2.set(5, 1);
            calendar2.set(11, 0);
            return timeUnit.convert(calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
        }
        int i2 = this.zznp.zznx;
        StringBuilder sb = new StringBuilder(24);
        sb.append("Invalid unit ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    @RecentlyNonNull
    public FrequencyObjective getFrequencyObjective() {
        zzf(3);
        return this.zznt;
    }

    @RecentlyNonNull
    public MetricObjective getMetricObjective() {
        zzf(1);
        return this.zznr;
    }

    public int getObjectiveType() {
        return this.zznq;
    }

    @RecentlyNullable
    public Recurrence getRecurrence() {
        return this.zznp;
    }

    public long getStartTime(@RecentlyNonNull Calendar calendar, @RecentlyNonNull TimeUnit timeUnit) {
        if (this.zznp == null) {
            return timeUnit.convert(this.zznm, TimeUnit.NANOSECONDS);
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(calendar.getTime());
        int i = this.zznp.zznx;
        if (i == 1) {
            calendar2.set(11, 0);
            return timeUnit.convert(calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
        }
        if (i == 2) {
            calendar2.set(7, 2);
            calendar2.set(11, 0);
            return timeUnit.convert(calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
        }
        if (i == 3) {
            calendar2.set(5, 1);
            calendar2.set(11, 0);
            return timeUnit.convert(calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
        }
        int i2 = this.zznp.zznx;
        StringBuilder sb = new StringBuilder(24);
        sb.append("Invalid unit ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public int hashCode() {
        return this.zznq;
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("activity", getActivityName()).a("recurrence", this.zznp).a("metricObjective", this.zznr).a("durationObjective", this.zzns).a("frequencyObjective", this.zznt).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zznm);
        xoh.z(parcel, 2, this.zznn);
        xoh.y(parcel, 3, this.zzno, false);
        xoh.F(parcel, 4, getRecurrence(), i, false);
        xoh.u(parcel, 5, getObjectiveType());
        xoh.F(parcel, 6, this.zznr, i, false);
        xoh.F(parcel, 7, this.zzns, i, false);
        xoh.F(parcel, 8, this.zznt, i, false);
        xoh.b(parcel, iA);
    }

    public static class DurationObjective extends AbstractSafeParcelable {

        @RecentlyNonNull
        public static final Parcelable.Creator<DurationObjective> CREATOR = new b();
        private final long zznu;

        public DurationObjective(long j) {
            this.zznu = j;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof DurationObjective) && this.zznu == ((DurationObjective) obj).zznu;
        }

        public long getDuration(@RecentlyNonNull TimeUnit timeUnit) {
            return timeUnit.convert(this.zznu, TimeUnit.NANOSECONDS);
        }

        public int hashCode() {
            return (int) this.zznu;
        }

        @RecentlyNonNull
        public String toString() {
            return icd.c(this).a("duration", Long.valueOf(this.zznu)).toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
            int iA = xoh.a(parcel);
            xoh.z(parcel, 1, this.zznu);
            xoh.b(parcel, iA);
        }

        public DurationObjective(long j, @RecentlyNonNull TimeUnit timeUnit) {
            this(timeUnit.toNanos(j));
        }
    }

    public static class MetricObjective extends AbstractSafeParcelable {

        @RecentlyNonNull
        public static final Parcelable.Creator<MetricObjective> CREATOR = new e();
        private final double value;
        private final String zznv;
        private final double zznw;

        public MetricObjective(@RecentlyNonNull String str, double d, double d2) {
            this.zznv = str;
            this.value = d;
            this.zznw = d2;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MetricObjective)) {
                return false;
            }
            MetricObjective metricObjective = (MetricObjective) obj;
            return icd.a(this.zznv, metricObjective.zznv) && this.value == metricObjective.value && this.zznw == metricObjective.zznw;
        }

        @RecentlyNonNull
        public String getDataTypeName() {
            return this.zznv;
        }

        public double getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.zznv.hashCode();
        }

        @RecentlyNonNull
        public String toString() {
            return icd.c(this).a("dataTypeName", this.zznv).a("value", Double.valueOf(this.value)).a("initialValue", Double.valueOf(this.zznw)).toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
            int iA = xoh.a(parcel);
            xoh.H(parcel, 1, getDataTypeName(), false);
            xoh.n(parcel, 2, getValue());
            xoh.n(parcel, 3, this.zznw);
            xoh.b(parcel, iA);
        }

        public MetricObjective(@RecentlyNonNull String str, double d) {
            this(str, d, AudioStats.AUDIO_AMPLITUDE_NONE);
        }
    }
}
