package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.camera.video.AudioStats;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzkn;
import com.oplus.aiunit.vision.gcs;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.ixr;
import com.oplus.aiunit.vision.lmq;
import com.oplus.aiunit.vision.rlq;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class DataSet extends AbstractSafeParcelable implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataSet> CREATOR = new ixr();
    private final int versionCode;
    private final DataSource zzkq;
    private final List<DataPoint> zzlq;
    private final List<DataSource> zzlr;

    public static class a {
        public final DataSet a;
        public boolean b;

        public a(DataSource dataSource) {
            this.b = false;
            this.a = DataSet.create(dataSource);
        }

        @RecentlyNonNull
        public a a(@RecentlyNonNull DataPoint dataPoint) {
            ise.s(!this.b, "Builder should not be mutated after calling #build.");
            this.a.add(dataPoint);
            return this;
        }

        @RecentlyNonNull
        public DataSet b() {
            ise.s(!this.b, "DataSet#build() should only be called once.");
            this.b = true;
            return this.a;
        }
    }

    public DataSet(int i, DataSource dataSource, List<RawDataPoint> list, List<DataSource> list2) {
        this.versionCode = i;
        this.zzkq = dataSource;
        this.zzlq = new ArrayList(list.size());
        this.zzlr = i < 2 ? Collections.singletonList(dataSource) : list2;
        Iterator<RawDataPoint> it = list.iterator();
        while (it.hasNext()) {
            this.zzlq.add(new DataPoint(this.zzlr, it.next()));
        }
    }

    @RecentlyNonNull
    public static a builder(@RecentlyNonNull DataSource dataSource) {
        ise.m(dataSource, "DataSource should be specified");
        return new a(dataSource);
    }

    @RecentlyNonNull
    public static DataSet create(@RecentlyNonNull DataSource dataSource) {
        ise.m(dataSource, "DataSource should be specified");
        return new DataSet(dataSource);
    }

    @Deprecated
    private final void zza(DataPoint dataPoint) {
        this.zzlq.add(dataPoint);
        DataSource originalDataSource = dataPoint.getOriginalDataSource();
        if (originalDataSource == null || this.zzlr.contains(originalDataSource)) {
            return;
        }
        this.zzlr.add(originalDataSource);
    }

    public static void zzb(@RecentlyNonNull DataPoint dataPoint) {
        String strConcat;
        double dAsFloat;
        if (gcs.a(dataPoint.getDataType().getName()) != null) {
            DataType dataType = dataPoint.getDataType();
            int i = 0;
            while (true) {
                if (i < dataType.getFields().size()) {
                    String name = dataType.getFields().get(i).getName();
                    if (!dataPoint.zzb(i).isSet()) {
                        if (!Boolean.TRUE.equals(dataType.getFields().get(i).isOptional()) && !rlq.g.contains(name)) {
                            strConcat = String.valueOf(name).concat(" not set");
                            break;
                        }
                        i++;
                    } else {
                        double format = dataType.getFields().get(i).getFormat();
                        if (format == 1.0d) {
                            dAsFloat = dataPoint.zzb(i).asInt();
                        } else if (format == 2.0d) {
                            dAsFloat = dataPoint.zzb(i).asFloat();
                        } else {
                            continue;
                            i++;
                        }
                        lmq lmqVarC = rlq.d().c(name);
                        if (lmqVarC != null && !lmqVarC.a(dAsFloat)) {
                            strConcat = "Field out of range";
                            break;
                        }
                        lmq lmqVarA = rlq.d().a(dataType.getName(), name);
                        if (lmqVarA != null) {
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            long endTime = dataPoint.getEndTime(timeUnit) - dataPoint.getStartTime(timeUnit);
                            if (endTime == 0) {
                                if (dAsFloat != AudioStats.AUDIO_AMPLITUDE_NONE) {
                                    break;
                                }
                            } else if (!lmqVarA.a(dAsFloat / endTime)) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i++;
                    }
                } else if ("com.google.activity.segment".equals(dataPoint.getDataSource().getDataType().getName())) {
                    Value value = dataPoint.getValue(Field.FIELD_ACTIVITY);
                    if (value == null) {
                        strConcat = "activity is not set";
                    } else if (zzkn.zza(value.asInt(), zzkn.UNKNOWN).zzdz()) {
                        strConcat = "Sleep types are not a valid activity for com.google.activity.segment";
                    }
                }
            }
            strConcat = "DataPoint out of range";
        } else {
            strConcat = null;
        }
        if (strConcat == null) {
            return;
        }
        String strValueOf = String.valueOf(dataPoint);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
        sb.append("Invalid data point: ");
        sb.append(strValueOf);
        Log.w("Fitness", sb.toString());
        throw new IllegalArgumentException(strConcat);
    }

    private final List<RawDataPoint> zzi() {
        return zza(this.zzlr);
    }

    @Deprecated
    public final void add(@RecentlyNonNull DataPoint dataPoint) {
        DataSource dataSource = dataPoint.getDataSource();
        ise.c(dataSource.getStreamIdentifier().equals(this.zzkq.getStreamIdentifier()), "Conflicting data sources found %s vs %s", dataSource, this.zzkq);
        dataPoint.zzh();
        zzb(dataPoint);
        zza(dataPoint);
    }

    @Deprecated
    public final void addAll(@RecentlyNonNull Iterable<DataPoint> iterable) {
        Iterator<DataPoint> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    @RecentlyNonNull
    public final DataPoint createDataPoint() {
        return DataPoint.create(this.zzkq);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DataSet)) {
            return false;
        }
        DataSet dataSet = (DataSet) obj;
        return icd.a(this.zzkq, dataSet.zzkq) && icd.a(this.zzlq, dataSet.zzlq);
    }

    @RecentlyNonNull
    public final List<DataPoint> getDataPoints() {
        return Collections.unmodifiableList(this.zzlq);
    }

    @RecentlyNonNull
    public final DataSource getDataSource() {
        return this.zzkq;
    }

    @RecentlyNonNull
    public final DataType getDataType() {
        return this.zzkq.getDataType();
    }

    public final int hashCode() {
        return icd.b(this.zzkq);
    }

    public final boolean isEmpty() {
        return this.zzlq.isEmpty();
    }

    @RecentlyNonNull
    public final String toString() {
        List<RawDataPoint> listZzi = zzi();
        Locale locale = Locale.US;
        String debugString = this.zzkq.toDebugString();
        Object obj = listZzi;
        if (this.zzlq.size() >= 10) {
            obj = String.format(locale, "%d data points, first 5: %s", Integer.valueOf(this.zzlq.size()), listZzi.subList(0, 5));
        }
        return String.format(locale, "DataSet{%s %s}", debugString, obj);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getDataSource(), i, false);
        xoh.y(parcel, 3, zzi(), false);
        xoh.L(parcel, 4, this.zzlr, false);
        xoh.u(parcel, 1000, this.versionCode);
        xoh.b(parcel, iA);
    }

    @Deprecated
    public final void zza(@RecentlyNonNull Iterable<DataPoint> iterable) {
        Iterator<DataPoint> it = iterable.iterator();
        while (it.hasNext()) {
            zza(it.next());
        }
    }

    public final List<RawDataPoint> zza(List<DataSource> list) {
        ArrayList arrayList = new ArrayList(this.zzlq.size());
        Iterator<DataPoint> it = this.zzlq.iterator();
        while (it.hasNext()) {
            arrayList.add(new RawDataPoint(it.next(), list));
        }
        return arrayList;
    }

    private DataSet(DataSource dataSource) {
        this.versionCode = 3;
        DataSource dataSource2 = (DataSource) ise.l(dataSource);
        this.zzkq = dataSource2;
        this.zzlq = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.zzlr = arrayList;
        arrayList.add(dataSource2);
    }

    public DataSet(@RecentlyNonNull RawDataSet rawDataSet, @RecentlyNonNull List<DataSource> list) {
        this.versionCode = 3;
        this.zzkq = list.get(rawDataSet.zzoa);
        this.zzlr = list;
        List<RawDataPoint> list2 = rawDataSet.zzoc;
        this.zzlq = new ArrayList(list2.size());
        Iterator<RawDataPoint> it = list2.iterator();
        while (it.hasNext()) {
            this.zzlq.add(new DataPoint(this.zzlr, it.next()));
        }
    }
}
