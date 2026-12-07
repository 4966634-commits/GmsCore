package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.work.WorkManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzceb implements zzjsm {
    private final zzjss zza;

    private zzceb(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzceb zza(zzjss zzjssVar) {
        return new zzceb(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        WorkManager companion = WorkManager.INSTANCE.getInstance(context);
        zzjsr.zzb(companion);
        return companion;
    }
}
