package com.heytap.sports.cast.manager;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportNotifyManager$prepareNewSessionGeneration$2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public SportNotifyManager$prepareNewSessionGeneration$2(Object obj) {
        super(1, obj, r.class, "persistActive", "persistActive(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        ((r) this.receiver).h(j);
    }
}
