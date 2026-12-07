package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.luq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new luq();

    @Nullable
    private final String zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final String zzd;

    @Nullable
    private final String zze;

    @Nullable
    private final String zzf;

    @Nullable
    private final String zzg;

    @Nullable
    private final String zzh;

    @Nullable
    private final String zzi;

    @Nullable
    private final String zzj;

    @Nullable
    private final String zzk;

    @Nullable
    private final String zzl;

    @Nullable
    private final String zzm;

    @Nullable
    private final String zzn;

    public zzaq(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = str6;
        this.zzg = str7;
        this.zzh = str8;
        this.zzi = str9;
        this.zzj = str10;
        this.zzk = str11;
        this.zzl = str12;
        this.zzm = str13;
        this.zzn = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.H(parcel, 5, this.zze, false);
        xoh.H(parcel, 6, this.zzf, false);
        xoh.H(parcel, 7, this.zzg, false);
        xoh.H(parcel, 8, this.zzh, false);
        xoh.H(parcel, 9, this.zzi, false);
        xoh.H(parcel, 10, this.zzj, false);
        xoh.H(parcel, 11, this.zzk, false);
        xoh.H(parcel, 12, this.zzl, false);
        xoh.H(parcel, 13, this.zzm, false);
        xoh.H(parcel, 14, this.zzn, false);
        xoh.b(parcel, iA);
    }
}
