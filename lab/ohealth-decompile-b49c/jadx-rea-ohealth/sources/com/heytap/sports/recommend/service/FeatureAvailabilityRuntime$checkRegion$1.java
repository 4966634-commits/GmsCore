package com.heytap.sports.recommend.service;

import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityRuntime", f = "FeatureAvailabilityRuntime.kt", i = {0, 0, 0}, l = {DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE}, m = "checkRegion", n = {AcOpenGetTokenExecutor.COUNTRY_KEY, "refreshSession", "expectedCountry"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityRuntime$checkRegion$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureAvailabilityRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAvailabilityRuntime$checkRegion$1(FeatureAvailabilityRuntime featureAvailabilityRuntime, Continuation<? super FeatureAvailabilityRuntime$checkRegion$1> continuation) {
        super(continuation);
        this.this$0 = featureAvailabilityRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m(null, null, this);
    }
}
