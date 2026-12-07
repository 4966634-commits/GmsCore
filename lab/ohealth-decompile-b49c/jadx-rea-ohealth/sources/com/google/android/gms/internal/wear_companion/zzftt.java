package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
final /* synthetic */ class zzftt extends FunctionReferenceImpl implements Function1 {
    public zzftt(Object obj) {
        super(1, obj, zzftv.class, "onJobComplete", "onJobComplete(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        ((zzftv) this.receiver).zzo((Throwable) obj);
        return Unit.INSTANCE;
    }
}
