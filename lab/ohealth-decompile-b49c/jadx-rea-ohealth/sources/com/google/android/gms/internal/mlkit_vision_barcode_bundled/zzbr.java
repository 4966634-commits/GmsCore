package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.dwq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbr> CREATOR = new dwq();
    private final boolean zza;
    private final byte[] zzb;
    private final boolean zzc;
    private final float zzd;
    private final boolean zze;

    public zzbr(boolean z, byte[] bArr, boolean z2, float f, boolean z3) {
        this.zza = z;
        this.zzb = bArr;
        this.zzc = z2;
        this.zzd = f;
        this.zze = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.zza;
        int iA = xoh.a(parcel);
        xoh.g(parcel, 1, z);
        xoh.l(parcel, 2, this.zzb, false);
        xoh.g(parcel, 3, this.zzc);
        xoh.q(parcel, 4, this.zzd);
        xoh.g(parcel, 5, this.zze);
        xoh.b(parcel, iA);
    }
}
