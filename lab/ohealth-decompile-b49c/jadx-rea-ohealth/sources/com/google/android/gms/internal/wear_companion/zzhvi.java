package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
final /* synthetic */ class zzhvi extends FunctionReferenceImpl implements Function0 {
    public zzhvi(Object obj) {
        super(0, obj, zzhwf.class, "onStreamUnsubscribed", "onStreamUnsubscribed()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        zzhwf.zzo((zzhwf) this.receiver);
        return Unit.INSTANCE;
    }
}
