package com.heytap.health.insight.singledimen;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.singledimen.SingleDimenDevApi", f = "SingleDimenDevApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {74}, m = "sendNotify", n = {"freqControl", "insightDeviceApi", "canSendNotifyModule", "$this$forEach$iv", "element$iv", "singleDimenType", "$i$f$forEach", "$i$a$-forEach-SingleDimenDevApi$sendNotify$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class SingleDimenDevApi$sendNotify$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SingleDimenDevApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDimenDevApi$sendNotify$1(SingleDimenDevApi singleDimenDevApi, Continuation<? super SingleDimenDevApi$sendNotify$1> continuation) {
        super(continuation);
        this.this$0 = singleDimenDevApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(this);
    }
}
