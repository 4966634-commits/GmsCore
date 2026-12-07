package com.heytap.health.device.log;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.log.DeviceFileRepo", f = "DeviceFileRepo.kt", i = {0, 0}, l = {201}, m = "requestFileWithProgress", n = {"fileName", "index"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class DeviceFileRepo$requestFileWithProgress$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeviceFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceFileRepo$requestFileWithProgress$1(DeviceFileRepo deviceFileRepo, Continuation<? super DeviceFileRepo$requestFileWithProgress$1> continuation) {
        super(continuation);
        this.this$0 = deviceFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.o(null, 0, this);
    }
}
