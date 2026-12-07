package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.pay.PayClient;
import com.oplus.aiunit.vision.zae;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfpj implements zzjsm {
    private final zzjss zza;

    private zzfpj(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfpj zza(zzjss zzjssVar) {
        return new zzfpj(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        PayClient payClientA = zae.a(context);
        Intrinsics.checkNotNullExpressionValue(payClientA, "getClient(...)");
        zzjsr.zzb(payClientA);
        return payClientA;
    }
}
