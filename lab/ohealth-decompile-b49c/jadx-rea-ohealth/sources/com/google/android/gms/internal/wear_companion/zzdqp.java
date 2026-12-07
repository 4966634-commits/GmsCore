package com.google.android.gms.internal.wear_companion;

import com.google.common.util.concurrent.h;
import com.oplus.aiunit.vision.axa;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdqp implements zzjsm {
    private final zzdqo zza;

    private zzdqp(zzdqo zzdqoVar) {
        this.zza = zzdqoVar;
    }

    public static zzdqp zza(zzdqo zzdqoVar) {
        return new zzdqp(zzdqoVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        axa axaVarB = h.b(Executors.newSingleThreadExecutor());
        Intrinsics.checkNotNullExpressionValue(axaVarB, "listeningDecorator(...)");
        zzjsr.zzb(axaVarB);
        return axaVarB;
    }
}
