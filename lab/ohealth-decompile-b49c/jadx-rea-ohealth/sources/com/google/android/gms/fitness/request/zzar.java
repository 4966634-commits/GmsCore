package com.google.android.gms.fitness.request;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.zzu;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.cpq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzar extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzar> CREATOR = new cpq();

    @Nullable
    private final zzcn zzql;

    @Nullable
    private final PendingIntent zzrk;

    @Nullable
    private final com.google.android.gms.fitness.data.zzv zzrt;

    public zzar(@Nullable IBinder iBinder, @Nullable PendingIntent pendingIntent, @Nullable IBinder iBinder2) {
        this.zzrt = iBinder == null ? null : zzu.zza(iBinder);
        this.zzrk = pendingIntent;
        this.zzql = iBinder2 != null ? zzcm.zzj(iBinder2) : null;
    }

    public final String toString() {
        return String.format("SensorUnregistrationRequest{%s}", this.zzrt);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        com.google.android.gms.fitness.data.zzv zzvVar = this.zzrt;
        xoh.t(parcel, 1, zzvVar == null ? null : zzvVar.asBinder(), false);
        xoh.F(parcel, 2, this.zzrk, i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 3, zzcnVar != null ? zzcnVar.asBinder() : null, false);
        xoh.b(parcel, iA);
    }

    public zzar(@Nullable com.google.android.gms.fitness.data.zzv zzvVar, @Nullable PendingIntent pendingIntent, @Nullable zzcn zzcnVar) {
        this.zzrt = zzvVar;
        this.zzrk = pendingIntent;
        this.zzql = zzcnVar;
    }
}
