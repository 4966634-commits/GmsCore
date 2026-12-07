package com.heytap.health.connect.rawapi;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.connect.rawapi.ConnectManager", f = "ConnectManager.kt", i = {0, 0, 0, 0}, l = {184}, m = "handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected", n = {"$node", "nodeId", "nodeWrapper", "connectDeviceInfo"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes8.dex */
public final class ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1(Continuation<? super ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ConnectManager.t(null, null, null, null, this);
    }
}
