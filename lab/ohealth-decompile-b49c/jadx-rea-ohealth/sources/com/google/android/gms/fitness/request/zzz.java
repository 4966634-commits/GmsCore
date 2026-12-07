package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.viq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzz> CREATOR = new viq();
    private final zzcn zzql;

    public zzz(IBinder iBinder) {
        this.zzql = zzcm.zzj(iBinder);
    }

    public final String toString() {
        return String.format("DisableFitRequest", new Object[0]);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.t(parcel, 1, this.zzql.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzz(zzcn zzcnVar) {
        this.zzql = zzcnVar;
    }
}
