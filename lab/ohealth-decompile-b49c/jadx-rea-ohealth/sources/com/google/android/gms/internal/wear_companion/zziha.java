package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zziha extends FunctionReferenceImpl implements Function1 {
    public zziha(Object obj) {
        super(1, obj, zziic.class, "onWatchFaceDeleted", "onWatchFaceDeleted(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        String p0 = (String) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((zziic) this.receiver).zzal(p0);
        return Unit.INSTANCE;
    }
}
