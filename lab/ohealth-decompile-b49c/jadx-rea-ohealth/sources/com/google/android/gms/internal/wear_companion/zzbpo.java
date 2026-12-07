package com.google.android.gms.internal.wear_companion;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbpo {
    public static final zzbpo zza;
    public static final zzbpo zzb;
    private static final /* synthetic */ zzbpo[] zze;
    private static final /* synthetic */ EnumEntries zzf;
    private final String zzc;
    private final String zzd;

    static {
        zzbpo zzbpoVar = new zzbpo("START", 0, TtmlNode.START, "started");
        zza = zzbpoVar;
        zzbpo zzbpoVar2 = new zzbpo("FINISH", 1, "finish", "finished");
        zzb = zzbpoVar2;
        zzbpo[] zzbpoVarArr = {zzbpoVar, zzbpoVar2};
        zze = zzbpoVarArr;
        zzf = EnumEntriesKt.enumEntries(zzbpoVarArr);
    }

    private zzbpo(String str, int i, String str2, String str3) {
        this.zzc = str2;
        this.zzd = str3;
    }

    public static zzbpo[] values() {
        return (zzbpo[]) zze.clone();
    }

    public final String zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzd;
    }
}
