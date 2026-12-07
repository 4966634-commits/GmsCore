package com.heytap.sports.cast.manager;

import com.heytap.sports.cast.watch.protocol.SportWatchBridge;
import com.heytap.sports.cast.watch.protocol.V1CommandResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportNotifyManager$doSendCancelEndConfirmation$1 extends FunctionReferenceImpl implements Function1<Continuation<? super V1CommandResult>, Object>, SuspendFunction {
    public SportNotifyManager$doSendCancelEndConfirmation$1(Object obj) {
        super(1, obj, SportWatchBridge.class, "sendCancelEndAwait", "sendCancelEndAwait(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super V1CommandResult> continuation) {
        return ((SportWatchBridge) this.receiver).T0(continuation);
    }
}
