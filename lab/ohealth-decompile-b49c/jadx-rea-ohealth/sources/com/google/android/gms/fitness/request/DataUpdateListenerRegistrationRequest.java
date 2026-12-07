package com.google.android.gms.fitness.request;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.u3t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class DataUpdateListenerRegistrationRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataUpdateListenerRegistrationRequest> CREATOR = new u3t();

    @Nullable
    private final DataType zzkp;

    @Nullable
    private final DataSource zzkq;

    @Nullable
    private final zzcn zzql;

    @Nullable
    private final PendingIntent zzrk;

    public static class a {
        public static /* synthetic */ DataSource a(a aVar) {
            throw null;
        }

        public static /* synthetic */ DataType b(a aVar) {
            throw null;
        }

        public static /* synthetic */ PendingIntent c(a aVar) {
            throw null;
        }
    }

    public DataUpdateListenerRegistrationRequest(@Nullable DataSource dataSource, @Nullable DataType dataType, @Nullable PendingIntent pendingIntent, @Nullable IBinder iBinder) {
        this.zzkq = dataSource;
        this.zzkp = dataType;
        this.zzrk = pendingIntent;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataUpdateListenerRegistrationRequest)) {
            return false;
        }
        DataUpdateListenerRegistrationRequest dataUpdateListenerRegistrationRequest = (DataUpdateListenerRegistrationRequest) obj;
        return icd.a(this.zzkq, dataUpdateListenerRegistrationRequest.zzkq) && icd.a(this.zzkp, dataUpdateListenerRegistrationRequest.zzkp) && icd.a(this.zzrk, dataUpdateListenerRegistrationRequest.zzrk);
    }

    @RecentlyNullable
    public DataSource getDataSource() {
        return this.zzkq;
    }

    @RecentlyNullable
    public DataType getDataType() {
        return this.zzkp;
    }

    @RecentlyNullable
    public PendingIntent getIntent() {
        return this.zzrk;
    }

    public int hashCode() {
        return icd.b(this.zzkq, this.zzkp, this.zzrk);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("dataSource", this.zzkq).a("dataType", this.zzkp).a(com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, this.zzrk).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getDataSource(), i, false);
        xoh.F(parcel, 2, getDataType(), i, false);
        xoh.F(parcel, 3, getIntent(), i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 4, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public DataUpdateListenerRegistrationRequest(@RecentlyNonNull DataUpdateListenerRegistrationRequest dataUpdateListenerRegistrationRequest, @Nullable IBinder iBinder) {
        this(dataUpdateListenerRegistrationRequest.zzkq, dataUpdateListenerRegistrationRequest.zzkp, dataUpdateListenerRegistrationRequest.zzrk, iBinder);
    }

    private DataUpdateListenerRegistrationRequest(a aVar) {
        this(a.a(aVar), a.b(aVar), a.c(aVar), null);
    }
}
