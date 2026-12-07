package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.Subscription;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.zuq;

/* loaded from: classes3.dex */
public final class zzbi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbi> CREATOR = new zuq();

    @Nullable
    private final zzcn zzql;

    @Nullable
    private Subscription zzss;
    private final boolean zzst;

    public zzbi(@Nullable Subscription subscription, boolean z, @Nullable IBinder iBinder) {
        this.zzss = subscription;
        this.zzst = z;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
    }

    public final String toString() {
        return icd.c(this).a("subscription", this.zzss).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzss, i, false);
        xoh.g(parcel, 2, this.zzst);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 3, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzbi(@Nullable Subscription subscription, boolean z, @Nullable zzcn zzcnVar) {
        this.zzss = subscription;
        this.zzst = false;
        this.zzql = zzcnVar;
    }
}
