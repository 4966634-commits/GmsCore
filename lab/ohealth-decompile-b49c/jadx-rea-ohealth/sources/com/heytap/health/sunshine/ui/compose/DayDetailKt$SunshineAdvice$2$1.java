package com.heytap.health.sunshine.ui.compose;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.heytap.health.interconnection.weather.IWeatherRouterService;
import com.heytap.health.interconnection.weather.UltraVioleBean;
import com.oplus.aiunit.vision.SunshineAdviceItem;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.compose.DayDetailKt$SunshineAdvice$2$1", f = "DayDetail.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {438, 439, 440, 440}, m = "invokeSuspend", n = {"weatherService", "weatherService", "cachedData", "weatherService", "cachedData", "weatherService", "cachedData"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nDayDetail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayDetail.kt\ncom/heytap/health/sunshine/ui/compose/DayDetailKt$SunshineAdvice$2$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,991:1\n351#2,11:992\n*S KotlinDebug\n*F\n+ 1 DayDetail.kt\ncom/heytap/health/sunshine/ui/compose/DayDetailKt$SunshineAdvice$2$1\n*L\n416#1:992,11\n*E\n"})
/* loaded from: classes11.dex */
public final class DayDetailKt$SunshineAdvice$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<SunshineAdviceItem>> $adviceItems$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Pair<Long, Long>> $sunTimes$delegate;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<UltraVioleBean, Unit> {
        public final /* synthetic */ CancellableContinuation<UltraVioleBean> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super UltraVioleBean> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(UltraVioleBean data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.i.isActive()) {
                this.i.resumeWith(Result.m4889constructorimpl(data));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UltraVioleBean ultraVioleBean) {
            a(ultraVioleBean);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DayDetailKt$SunshineAdvice$2$1(Context context, MutableState<List<SunshineAdviceItem>> mutableState, MutableState<Pair<Long, Long>> mutableState2, Continuation<? super DayDetailKt$SunshineAdvice$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$adviceItems$delegate = mutableState;
        this.$sunTimes$delegate = mutableState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$applyUvData(MutableState<List<SunshineAdviceItem>> mutableState, MutableState<Pair<Long, Long>> mutableState2, UltraVioleBean ultraVioleBean, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(fw8.a.f(), new DayDetailKt$SunshineAdvice$2$1$applyUvData$2(ultraVioleBean, mutableState, mutableState2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$fetchUvData(IWeatherRouterService iWeatherRouterService, boolean z, Continuation<? super UltraVioleBean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        iWeatherRouterService.p0(z, new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DayDetailKt$SunshineAdvice$2$1(this.$context, this.$adviceItems$delegate, this.$sunTimes$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
    
        if (invokeSuspend$applyUvData(r3, r1, (com.heytap.health.interconnection.weather.UltraVioleBean) r11, r10) != r0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IWeatherRouterService iWeatherRouterService;
        UltraVioleBean ultraVioleBean;
        MutableState<List<SunshineAdviceItem>> mutableState;
        IWeatherRouterService iWeatherRouterService2;
        MutableState<Pair<Long, Long>> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (DayDetailKt.t0(this.$context) && (iWeatherRouterService = (IWeatherRouterService) u1.c().g(IWeatherRouterService.class)) != null) {
                this.L$0 = iWeatherRouterService;
                this.label = 1;
                obj = invokeSuspend$fetchUvData(iWeatherRouterService, false, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            iWeatherRouterService = (IWeatherRouterService) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                UltraVioleBean ultraVioleBean2 = (UltraVioleBean) this.L$1;
                IWeatherRouterService iWeatherRouterService3 = (IWeatherRouterService) this.L$0;
                ResultKt.throwOnFailure(obj);
                ultraVioleBean = ultraVioleBean2;
                iWeatherRouterService = iWeatherRouterService3;
                if (!((Boolean) obj).booleanValue()) {
                    MutableState<List<SunshineAdviceItem>> mutableState3 = this.$adviceItems$delegate;
                    MutableState<Pair<Long, Long>> mutableState4 = this.$sunTimes$delegate;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(iWeatherRouterService);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(ultraVioleBean);
                    this.L$2 = mutableState3;
                    this.L$3 = mutableState4;
                    this.label = 3;
                    Object objInvokeSuspend$fetchUvData = invokeSuspend$fetchUvData(iWeatherRouterService, true, this);
                    if (objInvokeSuspend$fetchUvData != coroutine_suspended) {
                        mutableState = mutableState3;
                        obj = objInvokeSuspend$fetchUvData;
                        iWeatherRouterService2 = iWeatherRouterService;
                        mutableState2 = mutableState4;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(iWeatherRouterService2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(ultraVioleBean);
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            mutableState2 = (MutableState) this.L$3;
            mutableState = (MutableState) this.L$2;
            ultraVioleBean = (UltraVioleBean) this.L$1;
            iWeatherRouterService2 = (IWeatherRouterService) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(iWeatherRouterService2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ultraVioleBean);
            this.L$2 = null;
            this.L$3 = null;
            this.label = 4;
        }
        UltraVioleBean ultraVioleBean3 = (UltraVioleBean) obj;
        MutableState<List<SunshineAdviceItem>> mutableState5 = this.$adviceItems$delegate;
        MutableState<Pair<Long, Long>> mutableState6 = this.$sunTimes$delegate;
        this.L$0 = iWeatherRouterService;
        this.L$1 = SpillingKt.nullOutSpilledVariable(ultraVioleBean3);
        this.label = 2;
        Object objInvokeSuspend$applyUvData = invokeSuspend$applyUvData(mutableState5, mutableState6, ultraVioleBean3, this);
        if (objInvokeSuspend$applyUvData != coroutine_suspended) {
            ultraVioleBean = ultraVioleBean3;
            obj = objInvokeSuspend$applyUvData;
            if (!((Boolean) obj).booleanValue()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DayDetailKt$SunshineAdvice$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
