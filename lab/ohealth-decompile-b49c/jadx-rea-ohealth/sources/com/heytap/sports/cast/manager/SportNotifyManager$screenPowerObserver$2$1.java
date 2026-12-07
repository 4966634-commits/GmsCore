package com.heytap.sports.cast.manager;

import com.oplus.aiunit.vision.t2k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportNotifyManager$screenPowerObserver$2$1 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public SportNotifyManager$screenPowerObserver$2$1(Object obj) {
        super(1, obj, t2k.class, "dispatch", "dispatch(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((t2k) this.receiver).c(p0);
    }
}
