package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppInstallStatusH5Deliverer", f = "AppInstallStatusH5Deliverer.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {70, 79}, m = "deliver", n = {"onDeliver", NotificationCompat.CATEGORY_EVENT, "ackDeferred", "waitJsAck", "$i$a$-runCatching-AppInstallStatusH5Deliverer$deliver$2", "onDeliver", NotificationCompat.CATEGORY_EVENT, "ackDeferred", "waitJsAck"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes10.dex */
public final class AppInstallStatusH5Deliverer$deliver$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppInstallStatusH5Deliverer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppInstallStatusH5Deliverer$deliver$1(AppInstallStatusH5Deliverer appInstallStatusH5Deliverer, Continuation<? super AppInstallStatusH5Deliverer$deliver$1> continuation) {
        super(continuation);
        this.this$0 = appInstallStatusH5Deliverer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, false, this);
    }
}
