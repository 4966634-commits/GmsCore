package com.heytap.health.devicelog.feedback;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$ServiceId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.SyncLogFiles", f = "LogGetInterceptors.kt", i = {0}, l = {WatchAppProto$ServiceId.SID_APP_STORE_VALUE}, m = "doSyncDeviceLog", n = {"request"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class SyncLogFiles$doSyncDeviceLog$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SyncLogFiles this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncLogFiles$doSyncDeviceLog$1(SyncLogFiles syncLogFiles, Continuation<? super SyncLogFiles$doSyncDeviceLog$1> continuation) {
        super(continuation);
        this.this$0 = syncLogFiles;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, this);
    }
}
