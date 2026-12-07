package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.jrs;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new jrs();

    @Nullable
    public final String zza;
    public final int zzaa;
    public final long zzab;

    @Nullable
    public final String zzac;
    public final String zzad;

    @Deprecated
    private final long zzae;

    @Nullable
    private final String zzaf;

    @Nullable
    public final String zzb;

    @Nullable
    public final String zzc;

    @Nullable
    public final String zzd;
    public final long zze;
    public final long zzf;

    @Nullable
    public final String zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final long zzj;

    @Nullable
    public final String zzk;
    public final long zzl;
    public final int zzm;
    public final boolean zzn;
    public final boolean zzo;

    @Nullable
    public final String zzp;

    @Nullable
    public final Boolean zzq;
    public final long zzr;

    @Nullable
    public final List<String> zzs;
    public final String zzt;
    public final String zzu;

    @Nullable
    public final String zzv;
    public final boolean zzw;
    public final long zzx;
    public final int zzy;
    public final String zzz;

    public zzn(@Nullable String str, @Nullable String str2, @Nullable String str3, long j, @Nullable String str4, long j2, long j3, @Nullable String str5, boolean z, boolean z2, @Nullable String str6, long j4, long j5, int i, boolean z3, boolean z4, @Nullable String str7, @Nullable Boolean bool, long j6, @Nullable List<String> list, @Nullable String str8, String str9, String str10, @Nullable String str11, boolean z5, long j7, int i2, String str12, int i3, long j8, @Nullable String str13, String str14) {
        ise.f(str);
        this.zza = str;
        this.zzb = TextUtils.isEmpty(str2) ? null : str2;
        this.zzc = str3;
        this.zzj = j;
        this.zzd = str4;
        this.zze = j2;
        this.zzf = j3;
        this.zzg = str5;
        this.zzh = z;
        this.zzi = z2;
        this.zzk = str6;
        this.zzae = j4;
        this.zzl = j5;
        this.zzm = i;
        this.zzn = z3;
        this.zzo = z4;
        this.zzp = str7;
        this.zzq = bool;
        this.zzr = j6;
        this.zzs = list;
        this.zzaf = null;
        this.zzt = str9;
        this.zzu = str10;
        this.zzv = str11;
        this.zzw = z5;
        this.zzx = j7;
        this.zzy = i2;
        this.zzz = str12;
        this.zzaa = i3;
        this.zzab = j8;
        this.zzac = str13;
        this.zzad = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, this.zza, false);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.H(parcel, 5, this.zzd, false);
        xoh.z(parcel, 6, this.zze);
        xoh.z(parcel, 7, this.zzf);
        xoh.H(parcel, 8, this.zzg, false);
        xoh.g(parcel, 9, this.zzh);
        xoh.g(parcel, 10, this.zzi);
        xoh.z(parcel, 11, this.zzj);
        xoh.H(parcel, 12, this.zzk, false);
        xoh.z(parcel, 13, this.zzae);
        xoh.z(parcel, 14, this.zzl);
        xoh.u(parcel, 15, this.zzm);
        xoh.g(parcel, 16, this.zzn);
        xoh.g(parcel, 18, this.zzo);
        xoh.H(parcel, 19, this.zzp, false);
        xoh.i(parcel, 21, this.zzq, false);
        xoh.z(parcel, 22, this.zzr);
        xoh.J(parcel, 23, this.zzs, false);
        xoh.H(parcel, 24, this.zzaf, false);
        xoh.H(parcel, 25, this.zzt, false);
        xoh.H(parcel, 26, this.zzu, false);
        xoh.H(parcel, 27, this.zzv, false);
        xoh.g(parcel, 28, this.zzw);
        xoh.z(parcel, 29, this.zzx);
        xoh.u(parcel, 30, this.zzy);
        xoh.H(parcel, 31, this.zzz, false);
        xoh.u(parcel, 32, this.zzaa);
        xoh.z(parcel, 34, this.zzab);
        xoh.H(parcel, 35, this.zzac, false);
        xoh.H(parcel, 36, this.zzad, false);
        xoh.b(parcel, iA);
    }

    public zzn(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, long j, long j2, @Nullable String str5, boolean z, boolean z2, long j3, @Nullable String str6, long j4, long j5, int i, boolean z3, boolean z4, @Nullable String str7, @Nullable Boolean bool, long j6, @Nullable List<String> list, @Nullable String str8, String str9, String str10, String str11, boolean z5, long j7, int i2, String str12, int i3, long j8, @Nullable String str13, String str14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzj = j3;
        this.zzd = str4;
        this.zze = j;
        this.zzf = j2;
        this.zzg = str5;
        this.zzh = z;
        this.zzi = z2;
        this.zzk = str6;
        this.zzae = j4;
        this.zzl = j5;
        this.zzm = i;
        this.zzn = z3;
        this.zzo = z4;
        this.zzp = str7;
        this.zzq = bool;
        this.zzr = j6;
        this.zzs = list;
        this.zzaf = str8;
        this.zzt = str9;
        this.zzu = str10;
        this.zzv = str11;
        this.zzw = z5;
        this.zzx = j7;
        this.zzy = i2;
        this.zzz = str12;
        this.zzaa = i3;
        this.zzab = j8;
        this.zzac = str13;
        this.zzad = str14;
    }
}
