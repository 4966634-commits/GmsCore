package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtj implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzhtj(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzhtj zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzhtj(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        PackageManager packageManager = ((com.google.android.libraries.wear.companion.init.internal.zzc) this.zzb).zza();
        zzhtg zzhtgVar = zzhtg.zza;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        return new zzbpr(context, packageManager);
    }
}
