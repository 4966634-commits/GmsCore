package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcob implements zzckc {
    public static final zzcob zza;
    private static final /* synthetic */ zzcob[] zzc;
    private static final /* synthetic */ EnumEntries zzd;
    private final String zzb = "media-session-throttled";

    static {
        zzcob zzcobVar = new zzcob("COMPANION_MEDIA_SESSION_THROTTLED", 0, "media-session-throttled", "Number of media session updates that get throttled by rate limiting");
        zza = zzcobVar;
        zzcob[] zzcobVarArr = {zzcobVar};
        zzc = zzcobVarArr;
        zzd = EnumEntriesKt.enumEntries(zzcobVarArr);
    }

    private zzcob(String str, int i, String str2, String str3) {
    }

    public static zzcob[] values() {
        return (zzcob[]) zzc.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzb;
    }
}
