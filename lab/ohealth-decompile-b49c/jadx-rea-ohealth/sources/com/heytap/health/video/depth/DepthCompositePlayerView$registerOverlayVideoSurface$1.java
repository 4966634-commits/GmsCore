package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class DepthCompositePlayerView$registerOverlayVideoSurface$1 extends AdaptedFunctionReference implements Function1<Runnable, Unit> {
    public DepthCompositePlayerView$registerOverlayVideoSurface$1(Object obj) {
        super(1, obj, DepthCompositePlayerView.class, "post", "post(Ljava/lang/Runnable;)Z", 8);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Runnable runnable) {
        invoke2(runnable);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Runnable runnable) {
        ((DepthCompositePlayerView) this.receiver).post(runnable);
    }
}
