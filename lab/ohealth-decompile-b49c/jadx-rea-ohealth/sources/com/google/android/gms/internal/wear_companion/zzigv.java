package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzigv extends FunctionReferenceImpl implements Function1 {
    public zzigv(Object obj) {
        super(1, obj, zziic.class, "onActiveWatchFaceChanged", "onActiveWatchFaceChanged(Lcom/google/android/libraries/wear/companion/watchfaces/communication/ActiveWatchFaceInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzhyj p0 = (zzhyj) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((zziic) this.receiver).zzap(p0);
        return Unit.INSTANCE;
    }
}
