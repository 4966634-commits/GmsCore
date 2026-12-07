package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.zzt;
import com.google.android.gms.location.zzu;
import com.oplus.aiunit.vision.m6r;
import com.oplus.aiunit.vision.xoh;

@Deprecated
/* loaded from: classes3.dex */
public final class zzdf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdf> CREATOR = new m6r();
    private final int zza;

    @Nullable
    private final zzdd zzb;

    @Nullable
    private final zzu zzc;

    @Nullable
    private final com.google.android.gms.location.zzr zzd;

    @Nullable
    private final PendingIntent zze;

    @Nullable
    private final zzk zzf;

    @Nullable
    private final String zzg;

    public zzdf(int i, @Nullable zzdd zzddVar, @Nullable IBinder iBinder, @Nullable IBinder iBinder2, @Nullable PendingIntent pendingIntent, @Nullable IBinder iBinder3, @Nullable String str) {
        this.zza = i;
        this.zzb = zzddVar;
        zzk zziVar = null;
        this.zzc = iBinder != null ? zzt.zzb(iBinder) : null;
        this.zze = pendingIntent;
        this.zzd = iBinder2 != null ? com.google.android.gms.location.zzq.zzb(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            zziVar = iInterfaceQueryLocalInterface instanceof zzk ? (zzk) iInterfaceQueryLocalInterface : new zzi(iBinder3);
        }
        this.zzf = zziVar;
        this.zzg = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.F(parcel, 2, this.zzb, i, false);
        zzu zzuVar = this.zzc;
        xoh.t(parcel, 3, zzuVar == null ? null : zzuVar.asBinder(), false);
        xoh.F(parcel, 4, this.zze, i, false);
        com.google.android.gms.location.zzr zzrVar = this.zzd;
        xoh.t(parcel, 5, zzrVar == null ? null : zzrVar.asBinder(), false);
        zzk zzkVar = this.zzf;
        xoh.t(parcel, 6, zzkVar != null ? zzkVar.asBinder() : null, false);
        xoh.H(parcel, 8, this.zzg, false);
        xoh.b(parcel, iA);
    }
}
