package com.google.android.gms.fitness.data;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.cmr;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.yoh;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class DataPoint extends AbstractSafeParcelable implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataPoint> CREATOR = new cmr();
    private final DataSource zzkq;
    private long zzlj;
    private long zzlk;
    private final Value[] zzll;

    @Nullable
    private DataSource zzlm;
    private final long zzln;

    public static class a {
        public final DataPoint a;
        public boolean b;

        public a(DataSource dataSource) {
            this.b = false;
            this.a = DataPoint.create(dataSource);
        }

        @RecentlyNonNull
        public DataPoint a() {
            ise.s(!this.b, "DataPoint#build should not be called multiple times.");
            this.b = true;
            return this.a;
        }

        @RecentlyNonNull
        public a b(@RecentlyNonNull Field field, float f) {
            ise.s(!this.b, "Builder should not be mutated after calling #build.");
            this.a.getValue(field).setFloat(f);
            return this;
        }

        @RecentlyNonNull
        public a c(@RecentlyNonNull Field field, int i) {
            ise.s(!this.b, "Builder should not be mutated after calling #build.");
            this.a.getValue(field).setInt(i);
            return this;
        }

        @RecentlyNonNull
        public a d(long j, long j2, @RecentlyNonNull TimeUnit timeUnit) {
            ise.s(!this.b, "Builder should not be mutated after calling #build.");
            this.a.setTimeInterval(j, j2, timeUnit);
            return this;
        }
    }

    public DataPoint(@RecentlyNonNull DataSource dataSource, long j, long j2, @RecentlyNonNull Value[] valueArr, @Nullable DataSource dataSource2, long j3) {
        this.zzkq = dataSource;
        this.zzlm = dataSource2;
        this.zzlj = j;
        this.zzlk = j2;
        this.zzll = valueArr;
        this.zzln = j3;
    }

    @RecentlyNonNull
    public static a builder(@RecentlyNonNull DataSource dataSource) {
        ise.m(dataSource, "DataSource should be specified");
        return new a(dataSource);
    }

    @RecentlyNonNull
    @Deprecated
    public static DataPoint create(@RecentlyNonNull DataSource dataSource) {
        return new DataPoint(dataSource);
    }

    @RecentlyNullable
    public static DataPoint extract(@RecentlyNonNull Intent intent) {
        if (intent == null) {
            return null;
        }
        return (DataPoint) yoh.b(intent, "com.google.android.gms.fitness.EXTRA_DATA_POINT", CREATOR);
    }

    @Nullable
    private static DataSource zza(List<DataSource> list, int i) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    private final void zzc(int i) {
        List<Field> fields = getDataType().getFields();
        int size = fields.size();
        ise.c(i == size, "Attempting to insert %s values, but needed %s: %s", Integer.valueOf(i), Integer.valueOf(size), fields);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataPoint)) {
            return false;
        }
        DataPoint dataPoint = (DataPoint) obj;
        return icd.a(this.zzkq, dataPoint.zzkq) && this.zzlj == dataPoint.zzlj && this.zzlk == dataPoint.zzlk && Arrays.equals(this.zzll, dataPoint.zzll) && icd.a(getOriginalDataSource(), dataPoint.getOriginalDataSource());
    }

    @RecentlyNonNull
    public final DataSource getDataSource() {
        return this.zzkq;
    }

    @RecentlyNonNull
    public final DataType getDataType() {
        return this.zzkq.getDataType();
    }

    public final long getEndTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzlj, TimeUnit.NANOSECONDS);
    }

    @RecentlyNonNull
    public final DataSource getOriginalDataSource() {
        DataSource dataSource = this.zzlm;
        return dataSource != null ? dataSource : this.zzkq;
    }

    public final long getStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzlk, TimeUnit.NANOSECONDS);
    }

    public final long getTimestamp(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzlj, TimeUnit.NANOSECONDS);
    }

    @RecentlyNonNull
    public final Value getValue(@RecentlyNonNull Field field) {
        return this.zzll[getDataType().indexOf(field)];
    }

    public final int hashCode() {
        return icd.b(this.zzkq, Long.valueOf(this.zzlj), Long.valueOf(this.zzlk));
    }

    @RecentlyNonNull
    @Deprecated
    public final DataPoint setFloatValues(@RecentlyNonNull float... fArr) {
        zzc(fArr.length);
        for (int i = 0; i < fArr.length; i++) {
            this.zzll[i].setFloat(fArr[i]);
        }
        return this;
    }

    @RecentlyNonNull
    @Deprecated
    public final DataPoint setIntValues(@RecentlyNonNull int... iArr) {
        zzc(iArr.length);
        for (int i = 0; i < iArr.length; i++) {
            this.zzll[i].setInt(iArr[i]);
        }
        return this;
    }

    @RecentlyNonNull
    @Deprecated
    public final DataPoint setTimeInterval(long j, long j2, @RecentlyNonNull TimeUnit timeUnit) {
        this.zzlk = timeUnit.toNanos(j);
        this.zzlj = timeUnit.toNanos(j2);
        return this;
    }

    @RecentlyNonNull
    @Deprecated
    public final DataPoint setTimestamp(long j, @RecentlyNonNull TimeUnit timeUnit) {
        this.zzlj = timeUnit.toNanos(j);
        return this;
    }

    @RecentlyNonNull
    public final String toString() {
        String string = Arrays.toString(this.zzll);
        Long lValueOf = Long.valueOf(this.zzlk);
        Long lValueOf2 = Long.valueOf(this.zzlj);
        Long lValueOf3 = Long.valueOf(this.zzln);
        String debugString = this.zzkq.toDebugString();
        DataSource dataSource = this.zzlm;
        return String.format("DataPoint{%s@[%s, %s,raw=%s](%s %s)}", string, lValueOf, lValueOf2, lValueOf3, debugString, dataSource != null ? dataSource.toDebugString() : "N/A");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getDataSource(), i, false);
        xoh.z(parcel, 3, this.zzlj);
        xoh.z(parcel, 4, this.zzlk);
        xoh.K(parcel, 5, this.zzll, i, false);
        xoh.F(parcel, 6, this.zzlm, i, false);
        xoh.z(parcel, 7, this.zzln);
        xoh.b(parcel, iA);
    }

    @RecentlyNonNull
    public final Value zzb(int i) {
        DataType dataType = getDataType();
        ise.c(i >= 0 && i < dataType.getFields().size(), "fieldIndex %s is out of range for %s", Integer.valueOf(i), dataType);
        return this.zzll[i];
    }

    @RecentlyNonNull
    public final Value[] zze() {
        return this.zzll;
    }

    @RecentlyNullable
    public final DataSource zzf() {
        return this.zzlm;
    }

    public final long zzg() {
        return this.zzln;
    }

    public final void zzh() {
        ise.c(getDataType().getName().equals(getDataSource().getDataType().getName()), "Conflicting data types found %s vs %s", getDataType(), getDataType());
        ise.c(this.zzlj > 0, "Data point does not have the timestamp set: %s", this);
        ise.c(this.zzlk <= this.zzlj, "Data point with start time greater than end time found: %s", this);
    }

    public DataPoint(List<DataSource> list, RawDataPoint rawDataPoint) {
        this((DataSource) ise.l(zza(list, rawDataPoint.zzp())), zza(list, rawDataPoint.zzq()), rawDataPoint);
    }

    private DataPoint(DataSource dataSource, @Nullable DataSource dataSource2, RawDataPoint rawDataPoint) {
        this(dataSource, rawDataPoint.zzn(), rawDataPoint.zzo(), rawDataPoint.zze(), dataSource2, rawDataPoint.zzg());
    }

    private DataPoint(DataSource dataSource) {
        this.zzkq = (DataSource) ise.m(dataSource, "Data source cannot be null");
        List<Field> fields = dataSource.getDataType().getFields();
        this.zzll = new Value[fields.size()];
        Iterator<Field> it = fields.iterator();
        int i = 0;
        while (it.hasNext()) {
            this.zzll[i] = new Value(it.next().getFormat());
            i++;
        }
        this.zzln = 0L;
    }
}
