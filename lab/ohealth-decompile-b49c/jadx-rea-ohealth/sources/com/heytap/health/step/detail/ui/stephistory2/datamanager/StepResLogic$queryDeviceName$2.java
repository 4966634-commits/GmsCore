package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.heytap.health.devicemanager.processor.CloudDeviceProcessor;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepResLogic$queryDeviceName$2", f = "StepResLogic.kt", i = {0}, l = {308}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"})
@SourceDebugExtension({"SMAP\nStepResLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$queryDeviceName$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,307:1\n351#2,11:308\n*S KotlinDebug\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$queryDeviceName$2\n*L\n176#1:308,11\n*E\n"})
/* loaded from: classes11.dex */
public final class StepResLogic$queryDeviceName$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $deviceUniqueId;
    int I$0;
    Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$queryDeviceName$2$a", "Lcom/heytap/health/devicemanager/processor/CloudDeviceProcessor$a;", "", "result", "", "b", "(Ljava/lang/String;)V", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements CloudDeviceProcessor.a<String> {
        public final /* synthetic */ CancellableContinuation<String> a;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.step.detail.ui.stephistory2.datamanager.StepResLogic$queryDeviceName$2$a$a, reason: collision with other inner class name */
        public static final class C0391a implements Function1<Throwable, Unit> {
            public static final C0391a i = new C0391a();

            public final void a(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                f2b.g("StepDetailResLogic", "queryDeviceName has cancelled:" + it.getMessage());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super String> cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // com.heytap.health.devicemanager.processor.CloudDeviceProcessor.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.a.resume((CancellableContinuation<String>) result, (Function1<? super Throwable, Unit>) C0391a.i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepResLogic$queryDeviceName$2(String str, Continuation<? super StepResLogic$queryDeviceName$2> continuation) {
        super(2, continuation);
        this.$deviceUniqueId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepResLogic$queryDeviceName$2(this.$deviceUniqueId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$deviceUniqueId;
        this.L$0 = str;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        CloudDeviceProcessor.c(str, "", new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((StepResLogic$queryDeviceName$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
