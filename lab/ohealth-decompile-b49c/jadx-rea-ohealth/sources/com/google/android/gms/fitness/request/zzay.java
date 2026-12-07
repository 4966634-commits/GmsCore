package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.wsq;
import com.oplus.aiunit.vision.xoh;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class zzay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzay> CREATOR = new wsq();
    private final Session zzky;

    @Nullable
    private final zzcn zzql;

    public zzay(Session session, @Nullable IBinder iBinder) {
        this.zzky = session;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != this) {
            return (obj instanceof zzay) && icd.a(this.zzky, ((zzay) obj).zzky);
        }
        return true;
    }

    public final int hashCode() {
        return icd.b(this.zzky);
    }

    public final String toString() {
        return icd.c(this).a("session", this.zzky).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzky, i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 2, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzay(Session session, @Nullable zzcn zzcnVar) {
        ise.b(session.getStartTime(TimeUnit.MILLISECONDS) <= System.currentTimeMillis(), "Cannot start a session in the future");
        ise.b(session.isOngoing(), "Cannot start a session which has already ended");
        this.zzky = session;
        this.zzql = zzcnVar;
    }
}
