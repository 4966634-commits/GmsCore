package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
public final class zzead {
    private final String zza;
    private final String zzb;
    private final List zzc;
    private final boolean zzd;
    private final zzdyh zze;
    private final Deferred zzf;
    private final Deferred zzg;

    public zzead(String packageName, String str, List certificateHistoryHashBytes, boolean z, zzdyh mediaTheme, Deferred lazyIconAsset, Deferred lazyMonochromeIconAsset) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(certificateHistoryHashBytes, "certificateHistoryHashBytes");
        Intrinsics.checkNotNullParameter(mediaTheme, "mediaTheme");
        Intrinsics.checkNotNullParameter(lazyIconAsset, "lazyIconAsset");
        Intrinsics.checkNotNullParameter(lazyMonochromeIconAsset, "lazyMonochromeIconAsset");
        this.zza = packageName;
        this.zzb = str;
        this.zzc = certificateHistoryHashBytes;
        this.zzd = z;
        this.zze = mediaTheme;
        this.zzf = lazyIconAsset;
        this.zzg = lazyMonochromeIconAsset;
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        List list = this.zzc;
        int length2 = String.valueOf(list).length();
        zzdyh zzdyhVar = this.zze;
        int length3 = String.valueOf(zzdyhVar).length();
        String str2 = this.zza;
        StringBuilder sb = new StringBuilder(str2.length() + 37 + length + 30 + length2 + 13 + length3 + 1);
        sb.append("PackageInfo(packageName='");
        sb.append(str2);
        sb.append("', appLabel=");
        sb.append(str);
        sb.append(", certificateHistoryHashBytes=");
        sb.append(list);
        sb.append(", mediaTheme=");
        sb.append(zzdyhVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final List zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final zzdyh zze() {
        return this.zze;
    }

    public final Deferred zzf() {
        return this.zzf;
    }

    public final Deferred zzg() {
        return this.zzg;
    }
}
