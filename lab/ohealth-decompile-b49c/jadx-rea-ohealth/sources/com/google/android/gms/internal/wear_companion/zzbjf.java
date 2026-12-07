package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbjf {
    private String zza;
    private boolean zzb;

    public final void zza(String str) {
        this.zza = str;
    }

    public final void zzb(boolean z) {
        this.zzb = true;
    }

    public final zzbjh zzc(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (StringsKt.endsWith$default(prefix, "/", false, 2, (Object) null) && StringsKt.startsWith$default(prefix, "/", false, 2, (Object) null)) {
            return new zzbjh(this.zzb, this.zza, prefix, zzbjg.zzb, null);
        }
        StringBuilder sb = new StringBuilder(prefix.length() + 39);
        sb.append("Prefix '");
        sb.append(prefix);
        sb.append("' does not begin and end with /");
        throw new IllegalArgumentException(sb.toString());
    }

    public final zzbjh zzd(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (StringsKt.startsWith$default(path, "/", false, 2, (Object) null)) {
            return new zzbjh(this.zzb, this.zza, path, zzbjg.zza, null);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 29);
        sb.append("Path '");
        sb.append(path);
        sb.append("' does not begin with /");
        throw new IllegalArgumentException(sb.toString());
    }
}
