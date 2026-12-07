package com.heytap.sports.track.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.data.TraceStyle", f = "StyleConfig.kt", i = {}, l = {200}, m = "startBitmap", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TraceStyle$startBitmap$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TraceStyle this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TraceStyle$startBitmap$1(TraceStyle traceStyle, Continuation<? super TraceStyle$startBitmap$1> continuation) {
        super(continuation);
        this.this$0 = traceStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(this);
    }
}
