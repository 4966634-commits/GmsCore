package com.heytap.health.wrist_temperature.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wrist_temperature.viewmodel.WristStoreViewMode", f = "WristStoreViewMode.kt", i = {}, l = {71}, m = "fetchLastDataTime", n = {}, s = {})
/* loaded from: classes2.dex */
public final class WristStoreViewMode$fetchLastDataTime$2 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WristStoreViewMode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WristStoreViewMode$fetchLastDataTime$2(WristStoreViewMode wristStoreViewMode, Continuation<? super WristStoreViewMode$fetchLastDataTime$2> continuation) {
        super(continuation);
        this.this$0 = wristStoreViewMode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.w(this);
    }
}
