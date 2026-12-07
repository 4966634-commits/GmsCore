package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzcoq implements Function1 {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzcor zzb;

    public zzcoq(Context context, zzcor zzcorVar) {
        this.zza = context;
        this.zzb = zzcorVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        this.zza.unregisterReceiver(this.zzb);
        return Unit.INSTANCE;
    }
}
