package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.j7s;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new j7s();
    Bundle zza;
    Feature[] zzb;
    int zzc;

    @Nullable
    ConnectionTelemetryConfiguration zzd;

    public zzj() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.j(parcel, 1, this.zza, false);
        xoh.K(parcel, 2, this.zzb, i, false);
        xoh.u(parcel, 3, this.zzc);
        xoh.F(parcel, 4, this.zzd, i, false);
        xoh.b(parcel, iA);
    }

    public zzj(Bundle bundle, Feature[] featureArr, int i, @Nullable ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.zza = bundle;
        this.zzb = featureArr;
        this.zzc = i;
        this.zzd = connectionTelemetryConfiguration;
    }
}
