package com.heytap.health.device_app_store.impl.connect.core.download;

import com.oplus.aiunit.vision.cro;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppInstallStatusH5Deliverer$init$1", f = "AppInstallStatusH5Deliverer.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AppInstallStatusH5Deliverer$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<AppInfo, b, Unit> $onDeliver;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.AppInstallStatusH5Deliverer$init$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ Function2<AppInfo, b, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super AppInfo, ? super b, Unit> function2) {
            this.i = function2;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
            AppInstallStatusH5Deliverer$init$1$1$emit$1 appInstallStatusH5Deliverer$init$1$1$emit$1;
            if (continuation instanceof AppInstallStatusH5Deliverer$init$1$1$emit$1) {
                appInstallStatusH5Deliverer$init$1$1$emit$1 = (AppInstallStatusH5Deliverer$init$1$1$emit$1) continuation;
                int i = appInstallStatusH5Deliverer$init$1$1$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    appInstallStatusH5Deliverer$init$1$1$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    appInstallStatusH5Deliverer$init$1$1$emit$1 = new AppInstallStatusH5Deliverer$init$1$1$emit$1(this, continuation);
                }
            }
            Object obj = appInstallStatusH5Deliverer$init$1$1$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = appInstallStatusH5Deliverer$init$1$1$emit$1.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AppInstallStatusH5Deliverer appInstallStatusH5Deliverer = AppInstallStatusH5Deliverer.a;
                    Function2<AppInfo, b, Unit> function2 = this.i;
                    appInstallStatusH5Deliverer$init$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(unit);
                    appInstallStatusH5Deliverer$init$1$1$emit$1.label = 1;
                    if (appInstallStatusH5Deliverer.f(function2, appInstallStatusH5Deliverer$init$1$1$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                cro.b("AppInstallStatusH5Deliverer", "processQueue error: " + e2.getMessage());
                a aVar = a.a;
                if (aVar.n()) {
                    aVar.u();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppInstallStatusH5Deliverer$init$1(Function2<? super AppInfo, ? super b, Unit> function2, Continuation<? super AppInstallStatusH5Deliverer$init$1> continuation) {
        super(2, continuation);
        this.$onDeliver = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppInstallStatusH5Deliverer$init$1(this.$onDeliver, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<Unit> mutableSharedFlowL = a.a.l();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onDeliver);
            this.label = 1;
            if (mutableSharedFlowL.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppInstallStatusH5Deliverer$init$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
