package com.heytap.device.data.sporthealth.receive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.AGPSRepositoryKt", f = "AGPSRepository.kt", i = {0, 0}, l = {90}, m = "downloadAGPSFromServer", n = {"deviceId", "fileType"}, s = {"L$0", "I$0"})
/* loaded from: classes8.dex */
public final class AGPSRepositoryKt$downloadAGPSFromServer$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public AGPSRepositoryKt$downloadAGPSFromServer$1(Continuation<? super AGPSRepositoryKt$downloadAGPSFromServer$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AGPSRepositoryKt.d(0, null, this);
    }
}
