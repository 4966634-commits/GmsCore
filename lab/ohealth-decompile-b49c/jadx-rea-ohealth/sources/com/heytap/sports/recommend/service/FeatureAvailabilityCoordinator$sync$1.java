package com.heytap.sports.recommend.service;

import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityCoordinator", f = "FeatureAvailabilityCoordinator.kt", i = {0, 0, 0, 0, 0}, l = {121}, m = "sync", n = {"targetMac", "accountCountry", AcOpenGetTokenExecutor.COUNTRY_KEY, "allowNetwork", "forceRefresh"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1"})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityCoordinator$sync$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureAvailabilityCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAvailabilityCoordinator$sync$1(FeatureAvailabilityCoordinator featureAvailabilityCoordinator, Continuation<? super FeatureAvailabilityCoordinator$sync$1> continuation) {
        super(continuation);
        this.this$0 = featureAvailabilityCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k(null, null, false, false, this);
    }
}
