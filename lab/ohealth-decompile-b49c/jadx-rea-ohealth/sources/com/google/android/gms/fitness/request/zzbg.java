package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzcm;
import com.google.android.gms.internal.fitness.zzcn;
import com.oplus.aiunit.vision.ouq;
import com.oplus.aiunit.vision.xoh;

@Deprecated
/* loaded from: classes3.dex */
public final class zzbg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbg> CREATOR = new ouq();

    @Nullable
    private final zzcn zzql;
    private final zzad zzsn;

    public zzbg(IBinder iBinder, @Nullable IBinder iBinder2) {
        zzad zzafVar;
        if (iBinder == null) {
            zzafVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fitness.request.IBleScanCallback");
            zzafVar = iInterfaceQueryLocalInterface instanceof zzad ? (zzad) iInterfaceQueryLocalInterface : new zzaf(iBinder);
        }
        this.zzsn = zzafVar;
        this.zzql = iBinder2 != null ? zzcm.zzj(iBinder2) : null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.t(parcel, 1, this.zzsn.asBinder(), false);
        zzcn zzcnVar = this.zzql;
        xoh.t(parcel, 2, zzcnVar == null ? null : zzcnVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzbg(zzad zzadVar, @Nullable zzcn zzcnVar) {
        this.zzsn = zzadVar;
        this.zzql = zzcnVar;
    }
}
