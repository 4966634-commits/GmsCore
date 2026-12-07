package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView", f = "DepthCompositePlayerView.kt", i = {}, l = {910, 917}, m = "commitPresentationMutation-IoAF18A", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$commitPresentationMutation$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$commitPresentationMutation$1(DepthCompositePlayerView depthCompositePlayerView, Continuation<? super DepthCompositePlayerView$commitPresentationMutation$1> continuation) {
        super(continuation);
        this.this$0 = depthCompositePlayerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objW1 = this.this$0.W1(this);
        return objW1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objW1 : Result.m4888boximpl(objW1);
    }
}
