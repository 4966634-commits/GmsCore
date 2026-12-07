package com.heytap.health.hrv.model;

import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.model.StressDetailRepository", f = "StressDetailRepository.kt", i = {0}, l = {Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER}, m = "fetchUserInfo", n = {"userInfo"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class StressDetailRepository$fetchUserInfo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StressDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDetailRepository$fetchUserInfo$1(StressDetailRepository stressDetailRepository, Continuation<? super StressDetailRepository$fetchUserInfo$1> continuation) {
        super(continuation);
        this.this$0 = stressDetailRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(this);
    }
}
