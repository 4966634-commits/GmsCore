package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ttq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new ttq();
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;
    private final int zzf;
    private final boolean zzg;

    @Nullable
    private final String zzh;

    public zzan(int i, int i2, int i3, int i4, int i5, int i6, boolean z, @Nullable String str) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = i6;
        this.zzg = z;
        this.zzh = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.u(parcel, 2, this.zzb);
        xoh.u(parcel, 3, this.zzc);
        xoh.u(parcel, 4, this.zzd);
        xoh.u(parcel, 5, this.zze);
        xoh.u(parcel, 6, this.zzf);
        xoh.g(parcel, 7, this.zzg);
        xoh.H(parcel, 8, this.zzh, false);
        xoh.b(parcel, iA);
    }
}
