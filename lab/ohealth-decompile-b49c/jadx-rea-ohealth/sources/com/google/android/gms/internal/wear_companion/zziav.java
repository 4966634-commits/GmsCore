package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.database.StyleSchemaDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziav implements zzjsm {
    private final zziat zza;
    private final zzjss zzb;

    private zziav(zziat zziatVar, zzjss zzjssVar) {
        this.zza = zziatVar;
        this.zzb = zzjssVar;
    }

    public static zziav zzc(zziat zziatVar, zzjss zzjssVar) {
        return new zziav(zziatVar, zzjssVar);
    }

    public static com.google.android.libraries.wear.companion.watchfaces.database.zza zzd(zziat zziatVar, StyleSchemaDatabase styleSchemaDatabase) {
        Intrinsics.checkNotNullParameter(styleSchemaDatabase, "styleSchemaDatabase");
        com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVarZza = styleSchemaDatabase.zza();
        zzjsr.zzb(zzaVarZza);
        return zzaVarZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.wear.companion.watchfaces.database.zza zzb() {
        return zzd(this.zza, (StyleSchemaDatabase) this.zzb.zzb());
    }
}
