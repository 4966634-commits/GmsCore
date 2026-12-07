package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.fuq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new fuq();

    @Nullable
    private final zzat zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final zzau[] zzd;

    @Nullable
    private final zzar[] zze;

    @Nullable
    private final String[] zzf;

    @Nullable
    private final zzam[] zzg;

    public zzap(@Nullable zzat zzatVar, @Nullable String str, @Nullable String str2, @Nullable zzau[] zzauVarArr, @Nullable zzar[] zzarVarArr, @Nullable String[] strArr, @Nullable zzam[] zzamVarArr) {
        this.zza = zzatVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzauVarArr;
        this.zze = zzarVarArr;
        this.zzf = strArr;
        this.zzg = zzamVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zzat zzatVar = this.zza;
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, zzatVar, i, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.K(parcel, 4, this.zzd, i, false);
        xoh.K(parcel, 5, this.zze, i, false);
        xoh.I(parcel, 6, this.zzf, false);
        xoh.K(parcel, 7, this.zzg, i, false);
        xoh.b(parcel, iA);
    }
}
