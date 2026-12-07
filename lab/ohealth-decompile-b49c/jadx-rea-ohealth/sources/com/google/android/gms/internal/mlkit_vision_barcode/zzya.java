package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.b7t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzya extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzya> CREATOR = new b7t();

    @Nullable
    private final String zza;

    @Nullable
    private final String zzb;
    private final int zzc;

    public zzya(@Nullable String str, @Nullable String str2, int i) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.u(parcel, 3, this.zzc);
        xoh.b(parcel, iA);
    }

    public final int zza() {
        return this.zzc;
    }

    @Nullable
    public final String zzb() {
        return this.zzb;
    }

    @Nullable
    public final String zzc() {
        return this.zza;
    }
}
