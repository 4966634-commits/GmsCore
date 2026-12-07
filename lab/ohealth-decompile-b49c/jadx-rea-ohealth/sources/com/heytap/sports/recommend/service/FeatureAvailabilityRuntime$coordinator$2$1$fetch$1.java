package com.heytap.sports.recommend.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityRuntime$coordinator$2$1", f = "FeatureAvailabilityRuntime.kt", i = {}, l = {40}, m = "fetch", n = {}, s = {})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityRuntime$coordinator$2$1$fetch$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureAvailabilityRuntime$coordinator$2$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAvailabilityRuntime$coordinator$2$1$fetch$1(FeatureAvailabilityRuntime$coordinator$2$1 featureAvailabilityRuntime$coordinator$2$1, Continuation<? super FeatureAvailabilityRuntime$coordinator$2$1$fetch$1> continuation) {
        super(continuation);
        this.this$0 = featureAvailabilityRuntime$coordinator$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
