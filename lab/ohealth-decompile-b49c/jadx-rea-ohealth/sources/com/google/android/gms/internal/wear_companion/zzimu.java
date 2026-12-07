package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
final /* synthetic */ class zzimu extends FunctionReferenceImpl implements Function0 {
    public zzimu(Object obj) {
        super(0, obj, zzimv.class, "stopScanningNetworks", "stopScanningNetworks()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        ((zzimv) this.receiver).zzu();
        return Unit.INSTANCE;
    }
}
