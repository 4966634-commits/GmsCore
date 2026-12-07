package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.p6t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzyb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyb> CREATOR = new p6t();
    private final int zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final byte[] zzd;

    @Nullable
    private final Point[] zze;
    private final int zzf;

    @Nullable
    private final zzxu zzg;

    @Nullable
    private final zzxx zzh;

    @Nullable
    private final zzxy zzi;

    @Nullable
    private final zzya zzj;

    @Nullable
    private final zzxz zzk;

    @Nullable
    private final zzxv zzl;

    @Nullable
    private final zzxr zzm;

    @Nullable
    private final zzxs zzn;

    @Nullable
    private final zzxt zzo;

    public zzyb(int i, @Nullable String str, @Nullable String str2, @Nullable byte[] bArr, @Nullable Point[] pointArr, int i2, @Nullable zzxu zzxuVar, @Nullable zzxx zzxxVar, @Nullable zzxy zzxyVar, @Nullable zzya zzyaVar, @Nullable zzxz zzxzVar, @Nullable zzxv zzxvVar, @Nullable zzxr zzxrVar, @Nullable zzxs zzxsVar, @Nullable zzxt zzxtVar) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = pointArr;
        this.zzf = i2;
        this.zzg = zzxuVar;
        this.zzh = zzxxVar;
        this.zzi = zzxyVar;
        this.zzj = zzyaVar;
        this.zzk = zzxzVar;
        this.zzl = zzxvVar;
        this.zzm = zzxrVar;
        this.zzn = zzxsVar;
        this.zzo = zzxtVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.l(parcel, 4, this.zzd, false);
        xoh.K(parcel, 5, this.zze, i, false);
        xoh.u(parcel, 6, this.zzf);
        xoh.F(parcel, 7, this.zzg, i, false);
        xoh.F(parcel, 8, this.zzh, i, false);
        xoh.F(parcel, 9, this.zzi, i, false);
        xoh.F(parcel, 10, this.zzj, i, false);
        xoh.F(parcel, 11, this.zzk, i, false);
        xoh.F(parcel, 12, this.zzl, i, false);
        xoh.F(parcel, 13, this.zzm, i, false);
        xoh.F(parcel, 14, this.zzn, i, false);
        xoh.F(parcel, 15, this.zzo, i, false);
        xoh.b(parcel, iA);
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzf;
    }

    @Nullable
    public final zzxr zzc() {
        return this.zzm;
    }

    @Nullable
    public final zzxs zzd() {
        return this.zzn;
    }

    @Nullable
    public final zzxt zze() {
        return this.zzo;
    }

    @Nullable
    public final zzxu zzf() {
        return this.zzg;
    }

    @Nullable
    public final zzxv zzg() {
        return this.zzl;
    }

    @Nullable
    public final zzxx zzh() {
        return this.zzh;
    }

    @Nullable
    public final zzxy zzi() {
        return this.zzi;
    }

    @Nullable
    public final zzxz zzj() {
        return this.zzk;
    }

    @Nullable
    public final zzya zzk() {
        return this.zzj;
    }

    @Nullable
    public final String zzl() {
        return this.zzb;
    }

    @Nullable
    public final String zzm() {
        return this.zzc;
    }

    @Nullable
    public final byte[] zzn() {
        return this.zzd;
    }

    @Nullable
    public final Point[] zzo() {
        return this.zze;
    }
}
