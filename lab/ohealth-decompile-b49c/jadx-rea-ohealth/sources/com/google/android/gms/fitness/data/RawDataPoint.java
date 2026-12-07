package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.fiq;
import com.oplus.aiunit.vision.fsr;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

@KeepName
/* loaded from: classes3.dex */
public final class RawDataPoint extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<RawDataPoint> CREATOR = new fiq();
    private final long zzlk;
    private final Value[] zzll;
    private final long zzln;
    private final long zznz;
    private final int zzoa;
    private final int zzob;

    public RawDataPoint(long j, long j2, @RecentlyNonNull Value[] valueArr, int i, int i2, long j3) {
        this.zznz = j;
        this.zzlk = j2;
        this.zzoa = i;
        this.zzob = i2;
        this.zzln = j3;
        this.zzll = valueArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawDataPoint)) {
            return false;
        }
        RawDataPoint rawDataPoint = (RawDataPoint) obj;
        return this.zznz == rawDataPoint.zznz && this.zzlk == rawDataPoint.zzlk && Arrays.equals(this.zzll, rawDataPoint.zzll) && this.zzoa == rawDataPoint.zzoa && this.zzob == rawDataPoint.zzob && this.zzln == rawDataPoint.zzln;
    }

    public final int hashCode() {
        return icd.b(Long.valueOf(this.zznz), Long.valueOf(this.zzlk));
    }

    @RecentlyNonNull
    public final String toString() {
        return String.format(Locale.US, "RawDataPoint{%s@[%s, %s](%d,%d)}", Arrays.toString(this.zzll), Long.valueOf(this.zzlk), Long.valueOf(this.zznz), Integer.valueOf(this.zzoa), Integer.valueOf(this.zzob));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zznz);
        xoh.z(parcel, 2, this.zzlk);
        xoh.K(parcel, 3, this.zzll, i, false);
        xoh.u(parcel, 4, this.zzoa);
        xoh.u(parcel, 5, this.zzob);
        xoh.z(parcel, 6, this.zzln);
        xoh.b(parcel, iA);
    }

    @RecentlyNonNull
    public final Value[] zze() {
        return this.zzll;
    }

    public final long zzg() {
        return this.zzln;
    }

    public final long zzn() {
        return this.zznz;
    }

    public final long zzo() {
        return this.zzlk;
    }

    public final int zzp() {
        return this.zzoa;
    }

    public final int zzq() {
        return this.zzob;
    }

    public RawDataPoint(DataPoint dataPoint, List<DataSource> list) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.zznz = dataPoint.getTimestamp(timeUnit);
        this.zzlk = dataPoint.getStartTime(timeUnit);
        this.zzll = dataPoint.zze();
        this.zzoa = fsr.a(dataPoint.getDataSource(), list);
        this.zzob = fsr.a(dataPoint.zzf(), list);
        this.zzln = dataPoint.zzg();
    }
}
