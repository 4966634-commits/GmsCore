package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.hcs;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new hcs();
    private final DataSet zzls;

    @Nullable
    private final zzcn zzql;
    private final boolean zzqw;

    public zzj(DataSet dataSet, @Nullable IBinder iBinder, boolean z) {
        this.zzls = dataSet;
        this.zzql = iBinder == null ? null : zzcm.zzj(iBinder);
        this.zzqw = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != this) {
            return (obj instanceof zzj) && icd.a(this.zzls, ((zzj) obj).zzls);
        }
        return true;
    }

    public final int hashCode() {
        return icd.b(this.zzls);
    }

    public final String toString() {
        return icd.c(this).a("dataSet", this.zzls).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzls, i, false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 2, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.g(parcel, 4, this.zzqw);
        xoh.b(parcel, iA);
    }

    public zzj(DataSet dataSet, zzcn zzcnVar, boolean z) {
        this.zzls = dataSet;
        this.zzql = zzcnVar;
        this.zzqw = z;
    }
}
