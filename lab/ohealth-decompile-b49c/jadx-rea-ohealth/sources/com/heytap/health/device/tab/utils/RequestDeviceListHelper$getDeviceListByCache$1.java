package com.heytap.health.device.tab.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper", f = "RequestDeviceListHelper.kt", i = {}, l = {169}, m = "getDeviceListByCache", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RequestDeviceListHelper$getDeviceListByCache$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RequestDeviceListHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestDeviceListHelper$getDeviceListByCache$1(RequestDeviceListHelper requestDeviceListHelper, Continuation<? super RequestDeviceListHelper$getDeviceListByCache$1> continuation) {
        super(continuation);
        this.this$0 = requestDeviceListHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(this);
    }
}
