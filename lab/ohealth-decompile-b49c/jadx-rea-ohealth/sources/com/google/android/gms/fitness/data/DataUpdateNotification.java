package com.google.android.gms.fitness.data;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.bls;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.yoh;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class DataUpdateNotification extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final String ACTION = "com.google.android.gms.fitness.DATA_UPDATE_NOTIFICATION";

    @RecentlyNonNull
    public static final Parcelable.Creator<DataUpdateNotification> CREATOR = new bls();

    @RecentlyNonNull
    public static final String EXTRA_DATA_UPDATE_NOTIFICATION = "vnd.google.fitness.data_udpate_notification";
    public static final int OPERATION_DELETE = 2;
    public static final int OPERATION_INSERT = 1;
    public static final int OPERATION_UPDATE = 3;
    private final DataType zzkp;
    private final DataSource zzkq;
    private final long zzmp;
    private final long zzmq;
    private final int zzmr;

    public DataUpdateNotification(long j, long j2, int i, @RecentlyNonNull DataSource dataSource, @RecentlyNonNull DataType dataType) {
        this.zzmp = j;
        this.zzmq = j2;
        this.zzmr = i;
        this.zzkq = dataSource;
        this.zzkp = dataType;
    }

    @RecentlyNullable
    public static DataUpdateNotification getDataUpdateNotification(@RecentlyNonNull Intent intent) {
        return (DataUpdateNotification) yoh.b(intent, EXTRA_DATA_UPDATE_NOTIFICATION, CREATOR);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DataUpdateNotification)) {
            return false;
        }
        DataUpdateNotification dataUpdateNotification = (DataUpdateNotification) obj;
        return this.zzmp == dataUpdateNotification.zzmp && this.zzmq == dataUpdateNotification.zzmq && this.zzmr == dataUpdateNotification.zzmr && icd.a(this.zzkq, dataUpdateNotification.zzkq) && icd.a(this.zzkp, dataUpdateNotification.zzkp);
    }

    @RecentlyNonNull
    public DataSource getDataSource() {
        return this.zzkq;
    }

    @RecentlyNonNull
    public DataType getDataType() {
        return this.zzkp;
    }

    public int getOperationType() {
        return this.zzmr;
    }

    public long getUpdateEndTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzmq, TimeUnit.NANOSECONDS);
    }

    public long getUpdateStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzmp, TimeUnit.NANOSECONDS);
    }

    public int hashCode() {
        return icd.b(Long.valueOf(this.zzmp), Long.valueOf(this.zzmq), Integer.valueOf(this.zzmr), this.zzkq, this.zzkp);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("updateStartTimeNanos", Long.valueOf(this.zzmp)).a("updateEndTimeNanos", Long.valueOf(this.zzmq)).a("operationType", Integer.valueOf(this.zzmr)).a("dataSource", this.zzkq).a("dataType", this.zzkp).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zzmp);
        xoh.z(parcel, 2, this.zzmq);
        xoh.u(parcel, 3, getOperationType());
        xoh.F(parcel, 4, getDataSource(), i, false);
        xoh.F(parcel, 5, getDataType(), i, false);
        xoh.b(parcel, iA);
    }
}
