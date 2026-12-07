package com.heytap.health.devicepair.ui.wearospair;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.ui.wearospair.PairGuideActivity", f = "PairGuideActivity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {247}, m = "checkIsSupport", n = {"deviceMac", "deviceModel", "compatModel", "historyPairList", "transfer", "applicable", "gmsSupportWearable", "support", "$i$a$-runCatching-PairGuideActivity$checkIsSupport$11"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class PairGuideActivity$checkIsSupport$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PairGuideActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairGuideActivity$checkIsSupport$1(PairGuideActivity pairGuideActivity, Continuation<? super PairGuideActivity$checkIsSupport$1> continuation) {
        super(continuation);
        this.this$0 = pairGuideActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Ua(null, null, false, this);
    }
}
