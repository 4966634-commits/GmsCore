package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.local.SettingsDatabase;
import com.oplus.aiunit.vision.v1s;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzinw implements zzjsm {
    private final zzinu zza;
    private final zzjss zzb;

    private zzinw(zzinu zzinuVar, zzjss zzjssVar) {
        this.zza = zzinuVar;
        this.zzb = zzjssVar;
    }

    public static zzinw zzc(zzinu zzinuVar, zzjss zzjssVar) {
        return new zzinw(zzinuVar, zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final v1s zzb() {
        SettingsDatabase settingsDatabase = (SettingsDatabase) this.zzb.zzb();
        Intrinsics.checkNotNullParameter(settingsDatabase, "settingsDatabase");
        v1s v1sVarF = settingsDatabase.f();
        zzjsr.zzb(v1sVarF);
        return v1sVarF;
    }
}
