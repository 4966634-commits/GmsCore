package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes3.dex */
final /* synthetic */ class zzimt extends FunctionReferenceImpl implements Function0 {
    public zzimt(Object obj) {
        super(0, obj, zzimv.class, "startScanningNetworks", "startScanningNetworks()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        ((zzimv) this.receiver).zzt();
        return Unit.INSTANCE;
    }
}
