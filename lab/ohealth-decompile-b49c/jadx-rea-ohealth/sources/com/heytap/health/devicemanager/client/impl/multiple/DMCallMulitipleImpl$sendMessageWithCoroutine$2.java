package com.heytap.health.devicemanager.client.impl.multiple;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.client.impl.multiple.DMCallMulitipleImpl", f = "DMCallMulitipleImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {42}, m = "sendMessageWithCoroutine", n = {"role", IDeviceEvent.FLAG_MAC, "request", "rspType", "deviceRoleByMac", "timeOut", "retry", "$i$a$-runCatching-DMCallMulitipleImpl$sendMessageWithCoroutine$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class DMCallMulitipleImpl$sendMessageWithCoroutine$2 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DMCallMulitipleImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DMCallMulitipleImpl$sendMessageWithCoroutine$2(DMCallMulitipleImpl dMCallMulitipleImpl, Continuation<? super DMCallMulitipleImpl$sendMessageWithCoroutine$2> continuation) {
        super(continuation);
        this.this$0 = dMCallMulitipleImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, null, null, 0L, 0, this);
    }
}
