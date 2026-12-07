package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new zzi();
    public final zzkg zza;
    public final IntentFilter[] zzb;

    @Nullable
    public final String zzc;

    @Nullable
    public final String zzd;

    public zzh(IBinder iBinder, IntentFilter[] intentFilterArr, @Nullable String str, @Nullable String str2) {
        zzkg zzkeVar;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableListener");
            zzkeVar = iInterfaceQueryLocalInterface instanceof zzkg ? (zzkg) iInterfaceQueryLocalInterface : new zzke(iBinder);
        } else {
            zzkeVar = null;
        }
        this.zza = zzkeVar;
        this.zzb = intentFilterArr;
        this.zzc = str;
        this.zzd = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zzkg zzkgVar = this.zza;
        int iA = xoh.a(parcel);
        xoh.t(parcel, 2, zzkgVar == null ? null : zzkgVar.asBinder(), false);
        xoh.K(parcel, 3, this.zzb, i, false);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.H(parcel, 5, this.zzd, false);
        xoh.b(parcel, iA);
    }

    public zzh(zzqk zzqkVar) {
        this.zza = zzqkVar;
        this.zzb = zzqkVar.zzB();
        this.zzc = zzqkVar.zzC();
        this.zzd = null;
    }
}
