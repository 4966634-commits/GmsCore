package com.heytap.sports.recommend.service;

import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityRuntime", f = "FeatureAvailabilityRuntime.kt", i = {0, 0, 0, 0, 0}, l = {106}, m = "sync", n = {"targetMac", AcOpenGetTokenExecutor.COUNTRY_KEY, "internetAuthorized", "debugDirectRequest", "allowNetwork"}, s = {"L$0", "L$1", "Z$0", "Z$1", "I$0"})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityRuntime$sync$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureAvailabilityRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAvailabilityRuntime$sync$1(FeatureAvailabilityRuntime featureAvailabilityRuntime, Continuation<? super FeatureAvailabilityRuntime$sync$1> continuation) {
        super(continuation);
        this.this$0 = featureAvailabilityRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.w(null, false, false, this);
    }
}
