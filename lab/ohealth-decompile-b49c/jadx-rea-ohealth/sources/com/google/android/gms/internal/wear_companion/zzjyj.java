package com.google.android.gms.internal.wear_companion;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzjyj extends RuntimeException {
    private final String zza;
    private final transient zzkac zzb;

    public zzjyj(zzkac zzkacVar) {
        Objects.requireNonNull(zzkacVar, "response == null");
        int iZzd = zzkacVar.zzd();
        String strZze = zzkacVar.zze();
        StringBuilder sb = new StringBuilder(String.valueOf(iZzd).length() + 6 + String.valueOf(strZze).length());
        sb.append("HTTP ");
        sb.append(iZzd);
        sb.append(" ");
        sb.append(strZze);
        super(sb.toString());
        zzkacVar.zzd();
        this.zza = zzkacVar.zze();
        this.zzb = zzkacVar;
    }
}
