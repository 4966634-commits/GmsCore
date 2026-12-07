package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.l7s;
import com.oplus.aiunit.vision.xoh;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class DataDeleteRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataDeleteRequest> CREATOR = new l7s();
    private final long zzkr;
    private final long zzks;
    private final List<DataType> zzlf;

    @Nullable
    private final zzcn zzql;
    private final List<DataSource> zzqq;
    private final List<Session> zzqr;
    private final boolean zzqs;
    private final boolean zzqt;
    private final boolean zzqu;
    private final boolean zzqv;

    public static class a {
        public static /* synthetic */ long a(a aVar) {
            throw null;
        }

        public static /* synthetic */ long b(a aVar) {
            throw null;
        }

        public static /* synthetic */ List c(a aVar) {
            throw null;
        }

        public static /* synthetic */ List d(a aVar) {
            throw null;
        }

        public static /* synthetic */ List e(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean f(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean g(a aVar) {
            throw null;
        }
    }

    public DataDeleteRequest(long j, long j2, List<DataSource> list, List<DataType> list2, List<Session> list3, boolean z, boolean z2, boolean z3, boolean z4, @Nullable IBinder iBinder) {
        this.zzkr = j;
        this.zzks = j2;
        this.zzqq = Collections.unmodifiableList(list);
        this.zzlf = Collections.unmodifiableList(list2);
        this.zzqr = list3;
        this.zzqs = z;
        this.zzqt = z2;
        this.zzqu = z3;
        this.zzqv = z4;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public boolean deleteAllData() {
        return this.zzqs;
    }

    public boolean deleteAllSessions() {
        return this.zzqt;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DataDeleteRequest)) {
            return false;
        }
        DataDeleteRequest dataDeleteRequest = (DataDeleteRequest) obj;
        return this.zzkr == dataDeleteRequest.zzkr && this.zzks == dataDeleteRequest.zzks && icd.a(this.zzqq, dataDeleteRequest.zzqq) && icd.a(this.zzlf, dataDeleteRequest.zzlf) && icd.a(this.zzqr, dataDeleteRequest.zzqr) && this.zzqs == dataDeleteRequest.zzqs && this.zzqt == dataDeleteRequest.zzqt && this.zzqu == dataDeleteRequest.zzqu && this.zzqv == dataDeleteRequest.zzqv;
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

    @RecentlyNonNull
    public List<Session> getSessions() {
        return this.zzqr;
    }

    public long getStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzkr, TimeUnit.MILLISECONDS);
    }

    public int hashCode() {
        return icd.b(Long.valueOf(this.zzkr), Long.valueOf(this.zzks));
    }

    @RecentlyNonNull
    public String toString() {
        icd.a aVarA = icd.c(this).a("startTimeMillis", Long.valueOf(this.zzkr)).a("endTimeMillis", Long.valueOf(this.zzks)).a("dataSources", this.zzqq).a("dateTypes", this.zzlf).a("sessions", this.zzqr).a("deleteAllData", Boolean.valueOf(this.zzqs)).a("deleteAllSessions", Boolean.valueOf(this.zzqt));
        boolean z = this.zzqu;
        if (z) {
            aVarA.a("deleteByTimeRange", Boolean.valueOf(z));
        }
        return aVarA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zzkr);
        xoh.z(parcel, 2, this.zzks);
        xoh.L(parcel, 3, getDataSources(), false);
        xoh.L(parcel, 4, getDataTypes(), false);
        xoh.L(parcel, 5, getSessions(), false);
        xoh.g(parcel, 6, deleteAllData());
        xoh.g(parcel, 7, deleteAllSessions());
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 8, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.g(parcel, 10, this.zzqu);
        xoh.g(parcel, 11, this.zzqv);
        xoh.b(parcel, iA);
    }

    private DataDeleteRequest(a aVar) {
        this(a.a(aVar), a.b(aVar), (List<DataSource>) a.c(aVar), (List<DataType>) a.d(aVar), (List<Session>) a.e(aVar), a.f(aVar), a.g(aVar), false, false, (zzcn) null);
    }

    public DataDeleteRequest(DataDeleteRequest dataDeleteRequest, zzcn zzcnVar) {
        this(dataDeleteRequest.zzkr, dataDeleteRequest.zzks, dataDeleteRequest.zzqq, dataDeleteRequest.zzlf, dataDeleteRequest.zzqr, dataDeleteRequest.zzqs, dataDeleteRequest.zzqt, dataDeleteRequest.zzqu, dataDeleteRequest.zzqv, zzcnVar);
    }

    private DataDeleteRequest(long j, long j2, List<DataSource> list, List<DataType> list2, List<Session> list3, boolean z, boolean z2, boolean z3, boolean z4, @Nullable zzcn zzcnVar) {
        this.zzkr = j;
        this.zzks = j2;
        this.zzqq = Collections.unmodifiableList(list);
        this.zzlf = Collections.unmodifiableList(list2);
        this.zzqr = list3;
        this.zzqs = z;
        this.zzqt = z2;
        this.zzqu = z3;
        this.zzqv = z4;
        this.zzql = zzcnVar;
    }
}
