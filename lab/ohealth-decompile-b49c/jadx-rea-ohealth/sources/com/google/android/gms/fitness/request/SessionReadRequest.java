package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzcg;
import com.google.android.gms.internal.fitness.zzch;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.mqq;
import com.oplus.aiunit.vision.xoh;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class SessionReadRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<SessionReadRequest> CREATOR = new mqq();
    private final long zzkr;
    private final long zzks;
    private final List<DataType> zzlf;
    private final List<DataSource> zzqq;
    private final boolean zzrc;
    private final String zzsd;
    private final String zzse;
    private final boolean zzsf;
    private final List<String> zzsg;

    @Nullable
    private final zzch zzsh;
    private final boolean zzsi;
    private final boolean zzsj;

    public static class a {
        public static /* synthetic */ String a(a aVar) {
            throw null;
        }

        public static /* synthetic */ String b(a aVar) {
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

        public static /* synthetic */ boolean g(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean h(a aVar) {
            throw null;
        }

        public static /* synthetic */ List i(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean j(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean k(a aVar) {
            throw null;
        }
    }

    public SessionReadRequest(String str, String str2, long j, long j2, List<DataType> list, List<DataSource> list2, boolean z, boolean z2, List<String> list3, @Nullable IBinder iBinder, boolean z3, boolean z4) {
        this.zzsd = str;
        this.zzse = str2;
        this.zzkr = j;
        this.zzks = j2;
        this.zzlf = list;
        this.zzqq = list2;
        this.zzsf = z;
        this.zzrc = z2;
        this.zzsg = list3;
        this.zzsh = iBinder == null ? null : zzcg.zzh(iBinder);
        this.zzsi = z3;
        this.zzsj = z4;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionReadRequest)) {
            return false;
        }
        SessionReadRequest sessionReadRequest = (SessionReadRequest) obj;
        return icd.a(this.zzsd, sessionReadRequest.zzsd) && this.zzse.equals(sessionReadRequest.zzse) && this.zzkr == sessionReadRequest.zzkr && this.zzks == sessionReadRequest.zzks && icd.a(this.zzlf, sessionReadRequest.zzlf) && icd.a(this.zzqq, sessionReadRequest.zzqq) && this.zzsf == sessionReadRequest.zzsf && this.zzsg.equals(sessionReadRequest.zzsg) && this.zzrc == sessionReadRequest.zzrc && this.zzsi == sessionReadRequest.zzsi && this.zzsj == sessionReadRequest.zzsj;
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
    public List<String> getExcludedPackages() {
        return this.zzsg;
    }

    @RecentlyNullable
    public String getSessionId() {
        return this.zzse;
    }

    @RecentlyNullable
    public String getSessionName() {
        return this.zzsd;
    }

    public long getStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzkr, TimeUnit.MILLISECONDS);
    }

    public int hashCode() {
        return icd.b(this.zzsd, this.zzse, Long.valueOf(this.zzkr), Long.valueOf(this.zzks));
    }

    public boolean includeSessionsFromAllApps() {
        return this.zzsf;
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("sessionName", this.zzsd).a("sessionId", this.zzse).a("startTimeMillis", Long.valueOf(this.zzkr)).a("endTimeMillis", Long.valueOf(this.zzks)).a("dataTypes", this.zzlf).a("dataSources", this.zzqq).a("sessionsFromAllApps", Boolean.valueOf(this.zzsf)).a("excludedPackages", this.zzsg).a("useServer", Boolean.valueOf(this.zzrc)).a("activitySessionsIncluded", Boolean.valueOf(this.zzsi)).a("sleepSessionsIncluded", Boolean.valueOf(this.zzsj)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getSessionName(), false);
        xoh.H(parcel, 2, getSessionId(), false);
        xoh.z(parcel, 3, this.zzkr);
        xoh.z(parcel, 4, this.zzks);
        xoh.L(parcel, 5, getDataTypes(), false);
        xoh.L(parcel, 6, getDataSources(), false);
        xoh.g(parcel, 7, includeSessionsFromAllApps());
        xoh.g(parcel, 8, this.zzrc);
        xoh.J(parcel, 9, getExcludedPackages(), false);
        zzch zzchVar = this.zzsh;
        xoh.t(parcel, 10, zzchVar == null ? null : zzchVar.asBinder(), false);
        xoh.g(parcel, 12, this.zzsi);
        xoh.g(parcel, 13, this.zzsj);
        xoh.b(parcel, iA);
    }

    private SessionReadRequest(a aVar) {
        this(a.a(aVar), a.b(aVar), a.c(aVar), a.d(aVar), a.e(aVar), a.f(aVar), a.g(aVar), a.h(aVar), a.i(aVar), null, a.j(aVar), a.k(aVar));
    }

    public SessionReadRequest(SessionReadRequest sessionReadRequest, zzch zzchVar) {
        this(sessionReadRequest.zzsd, sessionReadRequest.zzse, sessionReadRequest.zzkr, sessionReadRequest.zzks, sessionReadRequest.zzlf, sessionReadRequest.zzqq, sessionReadRequest.zzsf, sessionReadRequest.zzrc, sessionReadRequest.zzsg, zzchVar.asBinder(), sessionReadRequest.zzsi, sessionReadRequest.zzsj);
    }
}
