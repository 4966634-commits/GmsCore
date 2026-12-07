package com.heytap.health.devicelog.feedback;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.TellDeviceUploadLog", f = "LogGetInterceptors.kt", i = {0, 0}, l = {415}, m = "intercept", n = {"chain", "request"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
final class TellDeviceUploadLog$intercept$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    public TellDeviceUploadLog$intercept$1(d dVar, Continuation<? super TellDeviceUploadLog$intercept$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
