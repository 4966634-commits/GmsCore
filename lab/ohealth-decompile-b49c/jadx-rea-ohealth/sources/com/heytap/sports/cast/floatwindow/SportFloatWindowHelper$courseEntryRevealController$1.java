package com.heytap.sports.cast.floatwindow;

import com.heytap.sports.cast.util.SportCastTimeoutJob;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportFloatWindowHelper$courseEntryRevealController$1 extends FunctionReferenceImpl implements Function2<Long, Function0<? extends Unit>, Unit> {
    public SportFloatWindowHelper$courseEntryRevealController$1(Object obj) {
        super(2, obj, SportCastTimeoutJob.class, "schedule", "schedule(JLkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Function0<? extends Unit> function0) {
        invoke(l.longValue(), (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(long j, Function0<Unit> p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((SportCastTimeoutJob) this.receiver).c(j, p1);
    }
}
