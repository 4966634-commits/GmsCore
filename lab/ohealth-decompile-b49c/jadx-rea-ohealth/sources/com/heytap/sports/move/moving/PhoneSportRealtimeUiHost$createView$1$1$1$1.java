package com.heytap.sports.move.moving;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class PhoneSportRealtimeUiHost$createView$1$1$1$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public PhoneSportRealtimeUiHost$createView$1$1$1$1(Object obj) {
        super(1, obj, PhoneSportRealtimeUiHost.class, "onCountdownConsumed", "onCountdownConsumed(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        ((PhoneSportRealtimeUiHost) this.receiver).t(j);
    }
}
