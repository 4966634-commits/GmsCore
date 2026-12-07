package com.heytap.sports.cast.manager;

import com.oplus.aiunit.vision.e3k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportNotifyManager$prepareNewSessionGeneration$3 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public SportNotifyManager$prepareNewSessionGeneration$3(Object obj) {
        super(1, obj, e3k.class, "bindSessionId", "bindSessionId(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        ((e3k) this.receiver).c(j);
    }
}
