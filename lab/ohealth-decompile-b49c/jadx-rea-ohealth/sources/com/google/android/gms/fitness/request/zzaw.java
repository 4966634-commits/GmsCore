package com.google.android.gms.fitness.request;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.brq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzaw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaw> CREATOR = new brq();

    @Nullable
    private final zzcn zzql;
    private final PendingIntent zzrk;

    public zzaw(PendingIntent pendingIntent, @Nullable IBinder iBinder) {
        this.zzrk = pendingIntent;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof zzaw) && icd.a(this.zzrk, ((zzaw) obj).zzrk);
        }
        return true;
    }

    public final int hashCode() {
        return icd.b(this.zzrk);
    }

    public final String toString() {
        return icd.c(this).a(a.KEY_PENDING_INTENT, this.zzrk).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzrk, i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 2, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzaw(PendingIntent pendingIntent, @Nullable zzcn zzcnVar) {
        this.zzrk = pendingIntent;
        this.zzql = zzcnVar;
    }
}
