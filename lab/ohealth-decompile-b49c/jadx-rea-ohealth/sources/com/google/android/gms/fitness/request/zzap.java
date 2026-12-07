package com.google.android.gms.fitness.request;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.zzu;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.boq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.v1i;
import com.oplus.aiunit.vision.xoh;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new boq();

    @Nullable
    private DataType zzkp;

    @Nullable
    private DataSource zzkq;
    private final long zzof;
    private final int zzog;

    @Nullable
    private final zzcn zzql;

    @Nullable
    private final PendingIntent zzrk;

    @Nullable
    private final com.google.android.gms.fitness.data.zzv zzrt;
    private final long zzru;
    private final long zzrv;
    private final long zzrw;
    private final List<ClientIdentity> zzrx;

    public zzap(@Nullable DataSource dataSource, @Nullable DataType dataType, @Nullable IBinder iBinder, long j, long j2, @Nullable PendingIntent pendingIntent, long j3, int i, long j4, @Nullable IBinder iBinder2) {
        this.zzkq = dataSource;
        this.zzkp = dataType;
        this.zzrt = iBinder == null ? null : zzu.zza(iBinder);
        this.zzof = j;
        this.zzrv = j3;
        this.zzru = j2;
        this.zzrk = pendingIntent;
        this.zzog = i;
        this.zzrx = Collections.EMPTY_LIST;
        this.zzrw = j4;
        this.zzql = iBinder2 != null ? zzcm.zzj(iBinder2) : null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzap)) {
            return false;
        }
        zzap zzapVar = (zzap) obj;
        return icd.a(this.zzkq, zzapVar.zzkq) && icd.a(this.zzkp, zzapVar.zzkp) && icd.a(this.zzrt, zzapVar.zzrt) && this.zzof == zzapVar.zzof && this.zzrv == zzapVar.zzrv && this.zzru == zzapVar.zzru && this.zzog == zzapVar.zzog;
    }

    public final int hashCode() {
        return icd.b(this.zzkq, this.zzkp, this.zzrt, Long.valueOf(this.zzof), Long.valueOf(this.zzrv), Long.valueOf(this.zzru), Integer.valueOf(this.zzog));
    }

    public final String toString() {
        return String.format("SensorRegistrationRequest{type %s source %s interval %s fastest %s latency %s}", this.zzkp, this.zzkq, Long.valueOf(this.zzof), Long.valueOf(this.zzrv), Long.valueOf(this.zzru));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzkq, i, false);
        xoh.F(parcel, 2, this.zzkp, i, false);
        com.google.android.gms.fitness.data.zzv zzvVar = this.zzrt;
        xoh.t(parcel, 3, zzvVar == null ? null : zzvVar.asBinder(), false);
        xoh.z(parcel, 6, this.zzof);
        xoh.z(parcel, 7, this.zzru);
        xoh.F(parcel, 8, this.zzrk, i, false);
        xoh.z(parcel, 9, this.zzrv);
        xoh.u(parcel, 10, this.zzog);
        xoh.z(parcel, 12, this.zzrw);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 13, zzcnVar != null ? zzcnVar.asBinder() : null, false);
        xoh.b(parcel, iA);
    }

    public zzap(v1i v1iVar, @Nullable com.google.android.gms.fitness.data.zzv zzvVar, @Nullable PendingIntent pendingIntent, zzcn zzcnVar) {
        throw null;
    }

    private zzap(@Nullable DataSource dataSource, @Nullable DataType dataType, @Nullable com.google.android.gms.fitness.data.zzv zzvVar, @Nullable PendingIntent pendingIntent, long j, long j2, long j3, int i, List<ClientIdentity> list, long j4, @Nullable zzcn zzcnVar) {
        this.zzkq = dataSource;
        this.zzkp = dataType;
        this.zzrt = zzvVar;
        this.zzrk = pendingIntent;
        this.zzof = j;
        this.zzrv = j2;
        this.zzru = j3;
        this.zzog = i;
        this.zzrx = list;
        this.zzrw = j4;
        this.zzql = zzcnVar;
    }
}
