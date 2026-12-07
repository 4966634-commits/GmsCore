package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.iyq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new iyq();
    private final long zza;
    private final boolean zzb;

    @Nullable
    private final WorkSource zzc;

    @Nullable
    private final String zzd;

    @Nullable
    private final int[] zze;
    private final boolean zzf;

    @Nullable
    private final String zzg;
    private final long zzh;

    @Nullable
    private String zzi;

    public zzb(long j, boolean z, @Nullable WorkSource workSource, @Nullable String str, @Nullable int[] iArr, boolean z2, @Nullable String str2, long j2, @Nullable String str3) {
        this.zza = j;
        this.zzb = z;
        this.zzc = workSource;
        this.zzd = str;
        this.zze = iArr;
        this.zzf = z2;
        this.zzg = str2;
        this.zzh = j2;
        this.zzi = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ise.l(parcel);
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zza);
        xoh.g(parcel, 2, this.zzb);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.v(parcel, 5, this.zze, false);
        xoh.g(parcel, 6, this.zzf);
        xoh.H(parcel, 7, this.zzg, false);
        xoh.z(parcel, 8, this.zzh);
        xoh.H(parcel, 9, this.zzi, false);
        xoh.b(parcel, iA);
    }

    public final zzb zza(@Nullable String str) {
        this.zzi = str;
        return this;
    }
}
