package com.heytap.sports.recommend.service;

import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.f2b;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", AcOpenGetTokenExecutor.COUNTRY_KEY, ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.FeatureAvailabilityRuntime$coordinator$2$6", f = "FeatureAvailabilityRuntime.kt", i = {0}, l = {80}, m = "invokeSuspend", n = {AcOpenGetTokenExecutor.COUNTRY_KEY}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class FeatureAvailabilityRuntime$coordinator$2$6 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FeatureAvailabilityRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureAvailabilityRuntime$coordinator$2$6(FeatureAvailabilityRuntime featureAvailabilityRuntime, Continuation<? super FeatureAvailabilityRuntime$coordinator$2$6> continuation) {
        super(2, continuation);
        this.this$0 = featureAvailabilityRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeatureAvailabilityRuntime$coordinator$2$6 featureAvailabilityRuntime$coordinator$2$6 = new FeatureAvailabilityRuntime$coordinator$2$6(this.this$0, continuation);
        featureAvailabilityRuntime$coordinator$2$6.L$0 = obj;
        return featureAvailabilityRuntime$coordinator$2$6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeatureAvailabilityCoordinator featureAvailabilityCoordinatorT = this.this$0.t();
                String strQ = this.this$0.q();
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                if (FeatureAvailabilityCoordinator.l(featureAvailabilityCoordinatorT, strQ, str, false, false, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            f2b.v("FeatureAvailability", "region refreshed but device sync failed: " + e2.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((FeatureAvailabilityRuntime$coordinator$2$6) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
