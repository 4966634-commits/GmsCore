package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzcjj extends FunctionReferenceImpl implements Function1 {
    public zzcjj(Object obj) {
        super(1, obj, zzdbp.class, "w", "w(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        Function0 p0 = (Function0) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((zzdbp) this.receiver).zze(p0);
        return Unit.INSTANCE;
    }
}
