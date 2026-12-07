package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.t6t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzxs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxs> CREATOR = new t6t();

    @Nullable
    private final zzxw zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final zzxx[] zzd;

    @Nullable
    private final zzxu[] zze;

    @Nullable
    private final String[] zzf;

    @Nullable
    private final zzxp[] zzg;

    public zzxs(@Nullable zzxw zzxwVar, @Nullable String str, @Nullable String str2, @Nullable zzxx[] zzxxVarArr, @Nullable zzxu[] zzxuVarArr, @Nullable String[] strArr, @Nullable zzxp[] zzxpVarArr) {
        this.zza = zzxwVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzxxVarArr;
        this.zze = zzxuVarArr;
        this.zzf = strArr;
        this.zzg = zzxpVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zza, i, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.K(parcel, 4, this.zzd, i, false);
        xoh.K(parcel, 5, this.zze, i, false);
        xoh.I(parcel, 6, this.zzf, false);
        xoh.K(parcel, 7, this.zzg, i, false);
        xoh.b(parcel, iA);
    }

    @Nullable
    public final zzxw zza() {
        return this.zza;
    }

    @Nullable
    public final String zzb() {
        return this.zzb;
    }

    @Nullable
    public final String zzc() {
        return this.zzc;
    }

    @Nullable
    public final zzxp[] zzd() {
        return this.zzg;
    }

    @Nullable
    public final zzxu[] zze() {
        return this.zze;
    }

    @Nullable
    public final zzxx[] zzf() {
        return this.zzd;
    }

    @Nullable
    public final String[] zzg() {
        return this.zzf;
    }
}
