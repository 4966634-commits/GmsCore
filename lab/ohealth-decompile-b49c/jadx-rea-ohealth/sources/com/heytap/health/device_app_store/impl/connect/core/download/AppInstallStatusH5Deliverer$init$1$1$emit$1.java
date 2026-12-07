package com.heytap.health.device_app_store.impl.connect.core.download;

import com.heytap.health.device_app_store.impl.connect.core.download.AppInstallStatusH5Deliverer$init$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppInstallStatusH5Deliverer$init$1$1", f = "AppInstallStatusH5Deliverer.kt", i = {0}, l = {24}, m = "emit", n = {"it"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class AppInstallStatusH5Deliverer$init$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppInstallStatusH5Deliverer$init$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppInstallStatusH5Deliverer$init$1$1$emit$1(AppInstallStatusH5Deliverer$init$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super AppInstallStatusH5Deliverer$init$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
