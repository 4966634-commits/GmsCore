package com.heytap.device.data.sporthealth.receive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.AGPSRepositoryKt", f = "AGPSRepository.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {214}, m = "sendAGPSFileToDevice", n = {"files", "uri", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-AGPSRepositoryKt$sendAGPSFileToDevice$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$3"})
/* loaded from: classes8.dex */
public final class AGPSRepositoryKt$sendAGPSFileToDevice$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    public AGPSRepositoryKt$sendAGPSFileToDevice$1(Continuation<? super AGPSRepositoryKt$sendAGPSFileToDevice$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AGPSRepositoryKt.i(null, null, this);
    }
}
