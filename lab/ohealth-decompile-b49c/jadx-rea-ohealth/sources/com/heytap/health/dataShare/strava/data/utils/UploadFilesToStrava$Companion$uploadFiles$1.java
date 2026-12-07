package com.heytap.health.dataShare.strava.data.utils;

import com.heytap.health.dataShare.strava.data.utils.UploadFilesToStrava;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.dataShare.strava.data.utils.UploadFilesToStrava$Companion", f = "UploadFilesToStrava.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {43, 46}, m = "uploadFiles", n = {"accessToken", "folderPath", "folder", "files", "$this$forEach$iv", "element$iv", "it", "$i$a$-let-UploadFilesToStrava$Companion$uploadFiles$2", "$i$f$forEach", "$i$a$-forEach-UploadFilesToStrava$Companion$uploadFiles$2$1", "accessToken", "folderPath", "folder", "files", "$this$forEach$iv", "element$iv", "it", "$i$a$-let-UploadFilesToStrava$Companion$uploadFiles$2", "$i$f$forEach", "$i$a$-forEach-UploadFilesToStrava$Companion$uploadFiles$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$4"})
/* loaded from: classes10.dex */
public final class UploadFilesToStrava$Companion$uploadFiles$1 extends ContinuationImpl {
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
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UploadFilesToStrava.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadFilesToStrava$Companion$uploadFiles$1(UploadFilesToStrava.Companion companion, Continuation<? super UploadFilesToStrava$Companion$uploadFiles$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uploadFiles(null, this);
    }
}
