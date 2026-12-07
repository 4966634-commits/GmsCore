package com.heytap.device.data.sporthealth.receive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.AGPSRepositoryKt", f = "AGPSRepository.kt", i = {0, 0, 0}, l = {42}, m = "queryAGPSFileDownloadURL", n = {"request", "fileType", "$i$a$-runCatching-AGPSRepositoryKt$queryAGPSFileDownloadURL$2"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes8.dex */
public final class AGPSRepositoryKt$queryAGPSFileDownloadURL$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public AGPSRepositoryKt$queryAGPSFileDownloadURL$1(Continuation<? super AGPSRepositoryKt$queryAGPSFileDownloadURL$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AGPSRepositoryKt.f(0, this);
    }
}
