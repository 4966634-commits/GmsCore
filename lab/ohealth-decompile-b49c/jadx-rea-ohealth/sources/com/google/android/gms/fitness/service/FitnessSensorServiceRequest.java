package com.google.android.gms.fitness.service;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.zzu;
import com.google.android.gms.fitness.data.zzv;
import com.oplus.aiunit.vision.frq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.txq;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.z0i;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class FitnessSensorServiceRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<FitnessSensorServiceRequest> CREATOR = new frq();
    public static final int UNSPECIFIED = -1;
    private final DataSource zzkq;
    private final zzv zzrt;
    private final long zztd;
    private final long zzte;

    public FitnessSensorServiceRequest(DataSource dataSource, IBinder iBinder, long j, long j2) {
        this.zzkq = dataSource;
        this.zzrt = zzu.zza(iBinder);
        this.zztd = j;
        this.zzte = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FitnessSensorServiceRequest)) {
            return false;
        }
        FitnessSensorServiceRequest fitnessSensorServiceRequest = (FitnessSensorServiceRequest) obj;
        return icd.a(this.zzkq, fitnessSensorServiceRequest.zzkq) && this.zztd == fitnessSensorServiceRequest.zztd && this.zzte == fitnessSensorServiceRequest.zzte;
    }

    public long getBatchInterval(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzte, TimeUnit.MICROSECONDS);
    }

    @RecentlyNonNull
    public DataSource getDataSource() {
        return this.zzkq;
    }

    @RecentlyNonNull
    public z0i getDispatcher() {
        return new txq(this.zzrt);
    }

    public long getSamplingRate(@RecentlyNonNull TimeUnit timeUnit) {
        long j = this.zztd;
        if (j == -1) {
            return -1L;
        }
        return timeUnit.convert(j, TimeUnit.MICROSECONDS);
    }

    public int hashCode() {
        return icd.b(this.zzkq, Long.valueOf(this.zztd), Long.valueOf(this.zzte));
    }

    @RecentlyNonNull
    public String toString() {
        return String.format("FitnessSensorServiceRequest{%s}", this.zzkq);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getDataSource(), i, false);
        xoh.t(parcel, 2, this.zzrt.asBinder(), false);
        xoh.z(parcel, 3, this.zztd);
        xoh.z(parcel, 4, this.zzte);
        xoh.b(parcel, iA);
    }
}
