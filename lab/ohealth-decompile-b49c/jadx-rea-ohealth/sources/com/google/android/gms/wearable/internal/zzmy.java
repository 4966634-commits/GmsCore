package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzmy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmy> CREATOR = new zzmz();
    final int zza;
    public final zzkg zzb;

    public zzmy(int i, IBinder iBinder) {
        zzkg zzkeVar;
        this.zza = i;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableListener");
            zzkeVar = iInterfaceQueryLocalInterface instanceof zzkg ? (zzkg) iInterfaceQueryLocalInterface : new zzke(iBinder);
        } else {
            zzkeVar = null;
        }
        this.zzb = zzkeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        zzkg zzkgVar = this.zzb;
        xoh.t(parcel, 2, zzkgVar == null ? null : zzkgVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzmy(zzkg zzkgVar) {
        this.zza = 1;
        this.zzb = zzkgVar;
    }
}
