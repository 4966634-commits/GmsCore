package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzigz extends FunctionReferenceImpl implements Function2 {
    public zzigz(Object obj) {
        super(2, obj, zziic.class, "onWatchFaceAddedOrUpdated", "onWatchFaceAddedOrUpdated(Ljava/lang/String;Lcom/google/android/clockwork/api/common/watchfaces/UpdatedWatchFaceDataItemPayload;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        String p0 = (String) obj;
        zzaqh p1 = (zzaqh) obj2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((zziic) this.receiver).zzak(p0, p1);
        return Unit.INSTANCE;
    }
}
