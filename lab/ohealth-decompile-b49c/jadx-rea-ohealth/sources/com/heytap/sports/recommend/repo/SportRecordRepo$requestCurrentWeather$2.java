package com.heytap.sports.recommend.repo;

import com.heytap.health.interconnection.weather.HealthWeather;
import com.heytap.health.interconnection.weather.IWeatherRouterService;
import com.heytap.sports.recommend.bean.Environment;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/sports/recommend/bean/Environment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.repo.SportRecordRepo$requestCurrentWeather$2", f = "SportRecordRepo.kt", i = {0, 0}, l = {290}, m = "invokeSuspend", n = {"$this$withContext", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "I$0"})
@SourceDebugExtension({"SMAP\nSportRecordRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordRepo.kt\ncom/heytap/sports/recommend/repo/SportRecordRepo$requestCurrentWeather$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n351#2,9:290\n360#2,2:300\n1#3:299\n*S KotlinDebug\n*F\n+ 1 SportRecordRepo.kt\ncom/heytap/sports/recommend/repo/SportRecordRepo$requestCurrentWeather$2\n*L\n246#1:290,9\n246#1:300,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordRepo$requestCurrentWeather$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Environment>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Throwable, Unit> {
        public static final a i = new a();

        public final void a(Throwable th) {
            f2b.v("SportRecordRepo", "requestCurrentWeather() cancelled: " + th);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<HealthWeather, Unit> {
        public final /* synthetic */ CancellableContinuation<Environment> i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Environment> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(HealthWeather healthWeather) {
            Environment environment;
            Intrinsics.checkNotNullParameter(healthWeather, "healthWeather");
            if (healthWeather.getResultCode() == 0) {
                environment = new Environment(0, null, 0, 0, 15, null);
                environment.setWeatherType(healthWeather.getWeatherCode());
                environment.setTemperature(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((int) healthWeather.getMinTemp()), Integer.valueOf((int) healthWeather.getMaxTemp())}));
                environment.setHumidity((int) healthWeather.getHumidity());
                environment.setUv(healthWeather.getUvIndex());
            } else {
                f2b.g("SportRecordRepo", "Weather request failed, code: " + healthWeather.getResultCode());
                environment = null;
            }
            Object objTryResume = this.i.tryResume(environment, null);
            if (objTryResume == null) {
                return;
            }
            this.i.completeResume(objTryResume);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HealthWeather healthWeather) {
            a(healthWeather);
            return Unit.INSTANCE;
        }
    }

    public SportRecordRepo$requestCurrentWeather$2(Continuation<? super SportRecordRepo$requestCurrentWeather$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportRecordRepo$requestCurrentWeather$2 sportRecordRepo$requestCurrentWeather$2 = new SportRecordRepo$requestCurrentWeather$2(continuation);
        sportRecordRepo$requestCurrentWeather$2.L$0 = obj;
        return sportRecordRepo$requestCurrentWeather$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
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
        this.L$0 = coroutineScope;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        f2b.o("SportRecordRepo", "requestCurrentWeather() start");
        cancellableContinuationImpl.invokeOnCancellation(a.i);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl((IWeatherRouterService) u1.c().g(IWeatherRouterService.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("SportRecordRepo", "Weather provider lookup failed: " + thM4892exceptionOrNullimpl.getClass().getSimpleName());
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        IWeatherRouterService iWeatherRouterService = (IWeatherRouterService) objM4889constructorimpl;
        if (iWeatherRouterService == null) {
            Object objTryResume$default = CancellableContinuation.DefaultImpls.tryResume$default(cancellableContinuationImpl, null, null, 2, null);
            if (objTryResume$default != null) {
                cancellableContinuationImpl.completeResume(objTryResume$default);
            }
        } else {
            try {
                iWeatherRouterService.c0(new b(cancellableContinuationImpl));
                objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
            if (thM4892exceptionOrNullimpl2 != null) {
                f2b.g("SportRecordRepo", "Weather request failed: " + thM4892exceptionOrNullimpl2.getClass().getSimpleName());
                Object objTryResume$default2 = CancellableContinuation.DefaultImpls.tryResume$default(cancellableContinuationImpl, null, null, 2, null);
                if (objTryResume$default2 != null) {
                    cancellableContinuationImpl.completeResume(objTryResume$default2);
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Environment> continuation) {
        return ((SportRecordRepo$requestCurrentWeather$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
