package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.VpLiveRecomposeTracker", f = "VpLiveRecomposeTracker.kt", i = {0, 0}, l = {113}, m = "awaitLiveRenderComplete", n = {"deferred", "session"}, s = {"L$0", "J$0"})
/* loaded from: classes2.dex */
public final class VpLiveRecomposeTracker$awaitLiveRenderComplete$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VpLiveRecomposeTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VpLiveRecomposeTracker$awaitLiveRenderComplete$1(VpLiveRecomposeTracker vpLiveRecomposeTracker, Continuation<? super VpLiveRecomposeTracker$awaitLiveRenderComplete$1> continuation) {
        super(continuation);
        this.this$0 = vpLiveRecomposeTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(0L, this);
    }
}
