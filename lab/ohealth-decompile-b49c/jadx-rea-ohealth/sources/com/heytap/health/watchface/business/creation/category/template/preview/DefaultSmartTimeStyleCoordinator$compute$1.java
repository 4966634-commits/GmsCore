package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.DefaultSmartTimeStyleCoordinator", f = "TemplateSmartTimeStyleCoordinator.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {336, 344}, m = "compute", n = {"template", "matchRequest", "baseTimeState", "template", "matchRequest", "baseTimeState", "matchResult", "resolveRequests"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes2.dex */
public final class DefaultSmartTimeStyleCoordinator$compute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultSmartTimeStyleCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSmartTimeStyleCoordinator$compute$1(DefaultSmartTimeStyleCoordinator defaultSmartTimeStyleCoordinator, Continuation<? super DefaultSmartTimeStyleCoordinator$compute$1> continuation) {
        super(continuation);
        this.this$0 = defaultSmartTimeStyleCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, null, this);
    }
}
