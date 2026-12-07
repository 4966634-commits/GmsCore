package com.heytap.sports.recommend.service;

import com.alibaba.fastjson.asm.Opcodes;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator", f = "FeatureAvailabilityCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {Opcodes.IF_ICMPEQ, 189}, m = "resolve", n = {"accountCountry", "refreshSession", AcOpenGetTokenExecutor.COUNTRY_KEY, "observedRefresh", "allowNetwork", "forceRefresh", "accountCountry", "refreshSession", AcOpenGetTokenExecutor.COUNTRY_KEY, "observedRefresh", "cached", "completedRefresh", "allowNetwork", "forceRefresh", "shouldForceRefresh"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0"})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityCoordinator$resolve$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureAvailabilityCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAvailabilityCoordinator$resolve$1(FeatureAvailabilityCoordinator featureAvailabilityCoordinator, Continuation<? super FeatureAvailabilityCoordinator$resolve$1> continuation) {
        super(continuation);
        this.this$0 = featureAvailabilityCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(null, false, false, null, this);
    }
}
