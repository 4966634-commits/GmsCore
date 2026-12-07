package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.xqq;

/* loaded from: classes3.dex */
public final class zzay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzay> CREATOR = new xqq();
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
    private final zzar zzg;

    @Nullable
    private final zzau zzh;

    @Nullable
    private final zzav zzi;

    @Nullable
    private final zzax zzj;

    @Nullable
    private final zzaw zzk;

    @Nullable
    private final zzas zzl;

    @Nullable
    private final zzao zzm;

    @Nullable
    private final zzap zzn;

    @Nullable
    private final zzaq zzo;

    public zzay(int i, @Nullable String str, @Nullable String str2, @Nullable byte[] bArr, @Nullable Point[] pointArr, int i2, @Nullable zzar zzarVar, @Nullable zzau zzauVar, @Nullable zzav zzavVar, @Nullable zzax zzaxVar, @Nullable zzaw zzawVar, @Nullable zzas zzasVar, @Nullable zzao zzaoVar, @Nullable zzap zzapVar, @Nullable zzaq zzaqVar) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = pointArr;
        this.zzf = i2;
        this.zzg = zzarVar;
        this.zzh = zzauVar;
        this.zzi = zzavVar;
        this.zzj = zzaxVar;
        this.zzk = zzawVar;
        this.zzl = zzasVar;
        this.zzm = zzaoVar;
        this.zzn = zzapVar;
        this.zzo = zzaqVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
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
}
