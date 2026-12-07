package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzgov implements zzckc {
    public static final zzgov zza;
    private static final /* synthetic */ zzgov[] zzc;
    private static final /* synthetic */ EnumEntries zzd;
    private final String zzb = "existing-setup-aborted";

    static {
        zzgov zzgovVar = new zzgov("EXISTING_SETUP_ABORTED", 0, "existing-setup-aborted", "Number of times an existing setup engine was aborted because a new setup was started. Not necessarily a failure on its own but indicative of a possible underlying issue.");
        zza = zzgovVar;
        zzgov[] zzgovVarArr = {zzgovVar};
        zzc = zzgovVarArr;
        zzd = EnumEntriesKt.enumEntries(zzgovVarArr);
    }

    private zzgov(String str, int i, String str2, String str3) {
    }

    public static zzgov[] values() {
        return (zzgov[]) zzc.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzb;
    }
}
