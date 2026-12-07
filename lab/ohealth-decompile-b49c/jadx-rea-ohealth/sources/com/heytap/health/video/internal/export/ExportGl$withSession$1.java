package com.heytap.health.video.internal.export;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.ExportGl", f = "ExportGl.kt", i = {0, 0, 0, 1, 2, 2}, l = {78, 80, 87}, m = "withSession", n = {"block", "it", "$i$a$-let-ExportGl$withSession$2", "block", "block", "session"}, s = {"L$0", "L$1", "I$0", "L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class ExportGl$withSession$1<T> extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExportGl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExportGl$withSession$1(ExportGl exportGl, Continuation<? super ExportGl$withSession$1> continuation) {
        super(continuation);
        this.this$0 = exportGl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(null, this);
    }
}
