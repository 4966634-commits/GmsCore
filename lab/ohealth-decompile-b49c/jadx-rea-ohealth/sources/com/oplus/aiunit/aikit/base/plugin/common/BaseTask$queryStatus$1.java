package com.oplus.aiunit.aikit.base.plugin.common;

import com.platform.account.webview.constant.Constants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.common.BaseTask", f = "BaseTask.kt", i = {0, 0, 0, 0}, l = {634}, m = "queryStatus-BWLJW6A", n = {"this", Constants.KEY_WEB_URL, "netRequest", "clazz"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes7.dex */
final class BaseTask$queryStatus$1<R, T> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ a<T> this$0;

    public BaseTask$queryStatus$1(a<T> aVar, Continuation<? super BaseTask$queryStatus$1> continuation) {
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
