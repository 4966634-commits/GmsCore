package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzms extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzms> CREATOR = new zzmt();
    public final String zza;
    public final int zzb;
    public final boolean zzc;

    @Nullable
    public final String zzd;

    public zzms(String str, int i, boolean z, @Nullable String str2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = z;
        this.zzd = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.u(parcel, 2, this.zzb);
        xoh.g(parcel, 3, this.zzc);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.b(parcel, iA);
    }
}
