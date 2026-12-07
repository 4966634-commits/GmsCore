package com.heytap.sports.cast.floatwindow;

import com.heytap.sports.cast.util.SportCastTimeoutJob;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportFloatWindowHelper$courseEntryRevealController$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public SportFloatWindowHelper$courseEntryRevealController$2(Object obj) {
        super(0, obj, SportCastTimeoutJob.class, "cancel", "cancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((SportCastTimeoutJob) this.receiver).b();
    }
}
