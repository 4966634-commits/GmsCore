package com.heytap.sports.cast.watch.reverse;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
final /* synthetic */ class SportCastReverseStartOrchestrator$coordinator$1 extends FunctionReferenceImpl implements Function1<a, Unit> {
    public SportCastReverseStartOrchestrator$coordinator$1(Object obj) {
        super(1, obj, b.class, "handleEvent", "handleEvent(Lcom/heytap/sports/cast/watch/reverse/ReverseStartEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke2(aVar);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(a p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((b) this.receiver).b(p0);
    }
}
