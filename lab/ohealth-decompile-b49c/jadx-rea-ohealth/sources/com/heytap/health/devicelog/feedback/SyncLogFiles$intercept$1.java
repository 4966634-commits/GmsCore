package com.heytap.health.devicelog.feedback;

import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.SyncLogFiles", f = "LogGetInterceptors.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3}, l = {UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, 248, 252, 255}, m = "intercept", n = {"chain", "request", "fbOption", "chain", "request", "fbOption", "chain", "request", "fbOption", "e", "chain", "request", "fbOption"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class SyncLogFiles$intercept$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SyncLogFiles this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncLogFiles$intercept$1(SyncLogFiles syncLogFiles, Continuation<? super SyncLogFiles$intercept$1> continuation) {
        super(continuation);
        this.this$0 = syncLogFiles;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
