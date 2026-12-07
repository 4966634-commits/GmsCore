package com.heytap.sports.cast.watch.protocol;

import com.oplus.aiunit.vision.RecordingStateSnapshot;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportWatchBridge$queryRecordingStateAwait$2 extends FunctionReferenceImpl implements Function1<Function1<? super RecordingStateSnapshot, ? extends Unit>, Function0<? extends Unit>> {
    public SportWatchBridge$queryRecordingStateAwait$2(Object obj) {
        super(1, obj, SportWatchBridge.class, "queryRecordingState", "queryRecordingState(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Function0<? extends Unit> invoke(Function1<? super RecordingStateSnapshot, ? extends Unit> function1) {
        return invoke2((Function1<? super RecordingStateSnapshot, Unit>) function1);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Function0<Unit> invoke2(Function1<? super RecordingStateSnapshot, Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((SportWatchBridge) this.receiver).K0(p0);
    }
}
