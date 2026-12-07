package com.heytap.health.dataShare.strava.data.utils;

import com.heytap.health.dataShare.strava.data.utils.UploadFilesToStrava;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.dataShare.strava.data.utils.UploadFilesToStrava$Companion", f = "UploadFilesToStrava.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {58, 77, 78}, m = "uploadData", n = {"file", "accessToken", "file", "accessToken", "uploadRsp", "file", "accessToken", "uploadRsp"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class UploadFilesToStrava$Companion$uploadData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UploadFilesToStrava.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadFilesToStrava$Companion$uploadData$1(UploadFilesToStrava.Companion companion, Continuation<? super UploadFilesToStrava$Companion$uploadData$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uploadData(null, null, this);
    }
}
