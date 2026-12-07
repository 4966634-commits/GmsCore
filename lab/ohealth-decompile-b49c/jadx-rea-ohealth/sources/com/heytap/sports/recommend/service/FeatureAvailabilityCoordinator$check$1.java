package com.heytap.sports.recommend.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator", f = "FeatureAvailabilityCoordinator.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {104, 108}, m = "check", n = {"accountCountry", "refreshSession", "allowNetwork", "accountCountry", "refreshSession", "decision", "allowNetwork"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityCoordinator$check$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureAvailabilityCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAvailabilityCoordinator$check$1(FeatureAvailabilityCoordinator featureAvailabilityCoordinator, Continuation<? super FeatureAvailabilityCoordinator$check$1> continuation) {
        super(continuation);
        this.this$0 = featureAvailabilityCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, false, null, this);
    }
}
