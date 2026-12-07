package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppInstallStatusH5Deliverer", f = "AppInstallStatusH5Deliverer.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {43, 47, 51}, m = "processQueue", n = {"onDeliver", "$this$forEach$iv", "element$iv", NotificationCompat.CATEGORY_EVENT, "$i$f$forEach", "$i$a$-forEach-AppInstallStatusH5Deliverer$processQueue$2", "onDeliver", NotificationCompat.CATEGORY_EVENT, "$i$a$-let-AppInstallStatusH5Deliverer$processQueue$3", "onDeliver", NotificationCompat.CATEGORY_EVENT, "$i$a$-let-AppInstallStatusH5Deliverer$processQueue$4"}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class AppInstallStatusH5Deliverer$processQueue$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppInstallStatusH5Deliverer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppInstallStatusH5Deliverer$processQueue$1(AppInstallStatusH5Deliverer appInstallStatusH5Deliverer, Continuation<? super AppInstallStatusH5Deliverer$processQueue$1> continuation) {
        super(continuation);
        this.this$0 = appInstallStatusH5Deliverer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, this);
    }
}
