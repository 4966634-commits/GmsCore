package com.heytap.sports.move.moving;

import com.heytap.sports.realtimeui.RealtimeAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class PhoneSportRealtimeUiHost$createView$1$1$2$1 extends FunctionReferenceImpl implements Function1<RealtimeAction, Unit> {
    public PhoneSportRealtimeUiHost$createView$1$1$2$1(Object obj) {
        super(1, obj, PhoneSportRealtimeUiHost.class, "onAction", "onAction(Lcom/heytap/sports/realtimeui/RealtimeAction;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RealtimeAction realtimeAction) {
        invoke2(realtimeAction);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RealtimeAction p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PhoneSportRealtimeUiHost) this.receiver).s(p0);
    }
}
