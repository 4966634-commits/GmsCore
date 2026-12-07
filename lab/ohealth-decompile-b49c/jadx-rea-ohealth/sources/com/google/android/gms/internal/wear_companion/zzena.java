package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.rbr;
import com.oplus.aiunit.vision.uf5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzena implements Function1 {
    final /* synthetic */ zzenb zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ Ref.ObjectRef zzc;

    public zzena(zzenb zzenbVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        this.zza = zzenbVar;
        this.zzb = objectRef;
        this.zzc = objectRef2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzenb.zzq(this.zza, rbr.a(this.zzb.element), uf5.a(this.zzc.element));
        return Unit.INSTANCE;
    }
}
