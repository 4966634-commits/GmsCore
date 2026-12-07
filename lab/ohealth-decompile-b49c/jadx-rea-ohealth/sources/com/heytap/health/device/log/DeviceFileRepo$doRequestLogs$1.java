package com.heytap.health.device.log;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.log.DeviceFileRepo", f = "DeviceFileRepo.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {93, 110, 130}, m = "doRequestLogs", n = {"fileUri", "fileNameList", "listener", "existing", "fileType", "stale", "fileUri", "fileNameList", "listener", "existing", "deferred", "data", "fileType", "fileUri", "fileNameList", "listener", "existing", "deferred", "reqFileNames", "$this$forEachIndexed$iv", "item$iv", "fileName", "fileType", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-DeviceFileRepo$doRequestLogs$3"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4"})
/* loaded from: classes10.dex */
public final class DeviceFileRepo$doRequestLogs$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeviceFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceFileRepo$doRequestLogs$1(DeviceFileRepo deviceFileRepo, Continuation<? super DeviceFileRepo$doRequestLogs$1> continuation) {
        super(continuation);
        this.this$0 = deviceFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.l(0, null, null, null, this);
    }
}
