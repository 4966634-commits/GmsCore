package com.heytap.sports.recommend.impl;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.IRecommendAidl;
import com.heytap.sports.recommend.IRecommendCB;
import com.heytap.sports.recommend.IRecommendRegionCB;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.impl.HRecommendImpl;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import com.heytap.sports.recommend.service.FeatureAvailabilityRuntime;
import com.heytap.sports.recommend.service.RecommendService;
import com.heytap.sports.recommend.util.FeatureAvailabilityPolicy;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.din;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.xye;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002'(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u0003R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/heytap/sports/recommend/impl/HRecommendImpl;", "Lcom/heytap/sports/recommend/IRecommendAidl$Stub;", "<init>", "()V", "", "updateTimestamp", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "analyzeResult", "errorCode", "", "sourceScope", "", "notifyCallbacksForTimestamp", "(ILcom/heytap/sports/recommend/bean/AnalyzeResult;ILjava/lang/String;)V", "Landroid/os/IBinder;", "binder", "removeDeadCallback", "(ILandroid/os/IBinder;)V", "accountCountry", "requestScope", "Lcom/heytap/sports/recommend/IRecommendRegionCB;", "callback", "checkRegion", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/sports/recommend/IRecommendRegionCB;)V", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthStatus", "Lcom/heytap/sports/recommend/IRecommendCB;", "callBack", "analyze", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Lcom/heytap/sports/recommend/IRecommendCB;)V", "close", "Lcom/oplus/aiunit/vision/din;", "Lcom/heytap/sports/recommend/impl/HRecommendImpl$a;", "requestRegistry", "Lcom/oplus/aiunit/vision/din;", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHRecommendImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HRecommendImpl.kt\ncom/heytap/sports/recommend/impl/HRecommendImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1#2:194\n1869#3,2:195\n1869#3,2:197\n*S KotlinDebug\n*F\n+ 1 HRecommendImpl.kt\ncom/heytap/sports/recommend/impl/HRecommendImpl\n*L\n163#1:195,2\n186#1:197,2\n*E\n"})
/* loaded from: classes7.dex */
public final class HRecommendImpl extends IRecommendAidl.Stub {

    @NotNull
    private static final String TAG = "HRecommendImpl";
    public static final int $stable = 8;

    @NotNull
    private final din<CallbackRegistration> requestRegistry = new din<>();

    @NotNull
    private final CoroutineScope mCoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/recommend/impl/HRecommendImpl$a;", "", "Lcom/heytap/sports/recommend/IRecommendCB;", "callback", "Landroid/os/IBinder$DeathRecipient;", "deathRecipient", "", "requestScope", "<init>", "(Lcom/heytap/sports/recommend/IRecommendCB;Landroid/os/IBinder$DeathRecipient;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/recommend/IRecommendCB;", "()Lcom/heytap/sports/recommend/IRecommendCB;", "b", "Landroid/os/IBinder$DeathRecipient;", "()Landroid/os/IBinder$DeathRecipient;", "c", "Ljava/lang/String;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.recommend.impl.HRecommendImpl$a, reason: from toString */
    public static final /* data */ class CallbackRegistration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final IRecommendCB callback;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IBinder.DeathRecipient deathRecipient;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String requestScope;

        public CallbackRegistration(@NotNull IRecommendCB callback, @NotNull IBinder.DeathRecipient deathRecipient, @NotNull String requestScope) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(deathRecipient, "deathRecipient");
            Intrinsics.checkNotNullParameter(requestScope, "requestScope");
            this.callback = callback;
            this.deathRecipient = deathRecipient;
            this.requestScope = requestScope;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IRecommendCB getCallback() {
            return this.callback;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final IBinder.DeathRecipient getDeathRecipient() {
            return this.deathRecipient;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getRequestScope() {
            return this.requestScope;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallbackRegistration)) {
                return false;
            }
            CallbackRegistration callbackRegistration = (CallbackRegistration) other;
            return Intrinsics.areEqual(this.callback, callbackRegistration.callback) && Intrinsics.areEqual(this.deathRecipient, callbackRegistration.deathRecipient) && Intrinsics.areEqual(this.requestScope, callbackRegistration.requestScope);
        }

        public int hashCode() {
            return (((this.callback.hashCode() * 31) + this.deathRecipient.hashCode()) * 31) + this.requestScope.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallbackRegistration(callback=" + this.callback + ", deathRecipient=" + this.deathRecipient + ", requestScope=" + this.requestScope + ")";
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.recommend.impl.HRecommendImpl$analyze$4", f = "HRecommendImpl.kt", i = {0}, l = {121}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nHRecommendImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HRecommendImpl.kt\ncom/heytap/sports/recommend/impl/HRecommendImpl$analyze$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1869#2,2:194\n*S KotlinDebug\n*F\n+ 1 HRecommendImpl.kt\ncom/heytap/sports/recommend/impl/HRecommendImpl$analyze$4\n*L\n129#1:194,2\n*E\n"})
    /* renamed from: com.heytap.sports.recommend.impl.HRecommendImpl$analyze$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HealthStatus $healthStatus;
        final /* synthetic */ String $requestScope;
        final /* synthetic */ int $updateTimestamp;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HRecommendImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(HealthStatus healthStatus, String str, HRecommendImpl hRecommendImpl, int i, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$healthStatus = healthStatus;
            this.$requestScope = str;
            this.this$0 = hRecommendImpl;
            this.$updateTimestamp = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$healthStatus, this.$requestScope, this.this$0, this.$updateTimestamp, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecommendService recommendService = RecommendService.a;
                    HealthStatus healthStatus = this.$healthStatus;
                    String str = this.$requestScope;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = recommendService.e(healthStatus, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Pair pair = (Pair) obj;
                f2b.o(HRecommendImpl.TAG, "requestRecommendSportFromCloud() completed, errorCode=" + pair.getSecond());
                this.this$0.notifyCallbacksForTimestamp(this.$updateTimestamp, (AnalyzeResult) pair.getFirst(), ((Number) pair.getSecond()).intValue(), this.$requestScope);
            } catch (CancellationException e) {
                for (CallbackRegistration callbackRegistration : this.this$0.requestRegistry.d(this.$updateTimestamp)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m4889constructorimpl(Boxing.boxBoolean(callbackRegistration.getCallback().asBinder().unlinkToDeath(callbackRegistration.getDeathRecipient(), 0)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                }
                throw e;
            } catch (Exception e2) {
                f2b.g(HRecommendImpl.TAG, "requestRecommendSportFromCloud() error: " + e2.getMessage());
                this.this$0.notifyCallbacksForTimestamp(this.$updateTimestamp, null, 6, this.$requestScope);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.recommend.impl.HRecommendImpl$checkRegion$1", f = "HRecommendImpl.kt", i = {0, 0}, l = {67}, m = "invokeSuspend", n = {"$this$launch", "runtime"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nHRecommendImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HRecommendImpl.kt\ncom/heytap/sports/recommend/impl/HRecommendImpl$checkRegion$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
    /* renamed from: com.heytap.sports.recommend.impl.HRecommendImpl$checkRegion$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $accountCountry;
        final /* synthetic */ IRecommendRegionCB $callback;
        final /* synthetic */ String $requestScope;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, IRecommendRegionCB iRecommendRegionCB, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$accountCountry = str;
            this.$requestScope = str2;
            this.$callback = iRecommendRegionCB;
        }

        private static final boolean invokeSuspend$isCurrentRequest(FeatureAvailabilityRuntime featureAvailabilityRuntime, String str, String str2) {
            return featureAvailabilityRuntime != null && Intrinsics.areEqual(str, euf.a.f()) && Intrinsics.areEqual(str2, FeatureAvailabilityPolicy.a.e(featureAvailabilityRuntime.j()));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$accountCountry, this.$requestScope, this.$callback, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:69)|(1:(4:5|65|6|7)(2:12|13))(4:14|67|15|(1:(4:18|19|20|(1:22)(1:23))(9:40|41|45|63|46|50|(1:52)|53|54))(8:42|45|63|46|50|(0)|53|54))|24|(1:41)(3:26|(1:28)(1:29)|(1:31)(0))|45|63|46|50|(0)|53|54|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00c7, code lost:
        
            r13 = kotlin.Result.INSTANCE;
            r12 = kotlin.Result.m4889constructorimpl(kotlin.ResultKt.createFailure(r0));
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x007f A[Catch: Exception -> 0x0071, CancellationException -> 0x0074, PHI: r9
  0x007f: PHI (r9v10 com.heytap.sports.recommend.impl.HRecommendImpl$checkRegion$1) = 
  (r9v8 com.heytap.sports.recommend.impl.HRecommendImpl$checkRegion$1)
  (r9v11 com.heytap.sports.recommend.impl.HRecommendImpl$checkRegion$1)
  (r9v11 com.heytap.sports.recommend.impl.HRecommendImpl$checkRegion$1)
 binds: [B:40:0x007e, B:25:0x0060, B:30:0x006e] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {CancellationException -> 0x0074, Exception -> 0x0071, blocks: (B:24:0x005e, B:26:0x0062, B:41:0x007f, B:20:0x0056, B:42:0x0082), top: B:69:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Exception exc;
            CancellationException cancellationException;
            AnonymousClass1 anonymousClass1;
            AiCoachRegionState aiCoachRegionState;
            AnonymousClass1 anonymousClass12;
            Object objM4889constructorimpl;
            FeatureAvailabilityRuntime featureAvailabilityRuntimeA;
            FeatureAvailabilityRuntime featureAvailabilityRuntime;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (CancellationException e) {
                e = e;
            } catch (Exception e2) {
                e = e2;
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    FeatureAvailabilityRuntime.Companion companion = FeatureAvailabilityRuntime.INSTANCE;
                    Context contextA = jf8.a();
                    Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                    featureAvailabilityRuntimeA = companion.a(contextA);
                } catch (CancellationException e3) {
                    e = e3;
                    anonymousClass12 = this;
                    cancellationException = e;
                    IRecommendRegionCB iRecommendRegionCB = anonymousClass12.$callback;
                    Result.Companion companion2 = Result.INSTANCE;
                    iRecommendRegionCB.onResult(AiCoachRegionState.UNKNOWN.getWireValue());
                    Result.m4889constructorimpl(Unit.INSTANCE);
                    throw cancellationException;
                } catch (Exception e4) {
                    e = e4;
                    anonymousClass1 = this;
                    exc = e;
                    f2b.v(HRecommendImpl.TAG, "region check failed: " + exc.getMessage());
                    aiCoachRegionState = AiCoachRegionState.UNKNOWN;
                    f2b.o(HRecommendImpl.TAG, "checkRegion() completed, state=" + aiCoachRegionState);
                    IRecommendRegionCB iRecommendRegionCB2 = anonymousClass1.$callback;
                    Result.Companion companion3 = Result.INSTANCE;
                    iRecommendRegionCB2.onResult(aiCoachRegionState.getWireValue());
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                    if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (!invokeSuspend$isCurrentRequest(featureAvailabilityRuntimeA, this.$requestScope, this.$accountCountry)) {
                    anonymousClass1 = this;
                    aiCoachRegionState = AiCoachRegionState.UNKNOWN;
                    f2b.o(HRecommendImpl.TAG, "checkRegion() completed, state=" + aiCoachRegionState);
                    IRecommendRegionCB iRecommendRegionCB22 = anonymousClass1.$callback;
                    Result.Companion companion32 = Result.INSTANCE;
                    iRecommendRegionCB22.onResult(aiCoachRegionState.getWireValue());
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                    if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (featureAvailabilityRuntimeA == null) {
                    anonymousClass1 = this;
                    aiCoachRegionState = AiCoachRegionState.UNKNOWN;
                    f2b.o(HRecommendImpl.TAG, "checkRegion() completed, state=" + aiCoachRegionState);
                    IRecommendRegionCB iRecommendRegionCB222 = anonymousClass1.$callback;
                    Result.Companion companion322 = Result.INSTANCE;
                    iRecommendRegionCB222.onResult(aiCoachRegionState.getWireValue());
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                    if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                        f2b.v(HRecommendImpl.TAG, "region callback unavailable");
                    }
                    return Unit.INSTANCE;
                }
                String str = this.$accountCountry;
                this.L$0 = coroutineScope;
                this.L$1 = featureAvailabilityRuntimeA;
                this.label = 1;
                anonymousClass1 = this;
                obj = FeatureAvailabilityRuntime.n(featureAvailabilityRuntimeA, str, null, anonymousClass1, 2, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                featureAvailabilityRuntime = featureAvailabilityRuntimeA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                featureAvailabilityRuntime = (FeatureAvailabilityRuntime) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    anonymousClass1 = this;
                } catch (CancellationException e5) {
                    cancellationException = e5;
                    anonymousClass12 = this;
                    IRecommendRegionCB iRecommendRegionCB3 = anonymousClass12.$callback;
                    try {
                        Result.Companion companion22 = Result.INSTANCE;
                        iRecommendRegionCB3.onResult(AiCoachRegionState.UNKNOWN.getWireValue());
                        Result.m4889constructorimpl(Unit.INSTANCE);
                        throw cancellationException;
                    } catch (Throwable th) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                        throw cancellationException;
                    }
                } catch (Exception e6) {
                    exc = e6;
                    anonymousClass1 = this;
                    f2b.v(HRecommendImpl.TAG, "region check failed: " + exc.getMessage());
                    aiCoachRegionState = AiCoachRegionState.UNKNOWN;
                    f2b.o(HRecommendImpl.TAG, "checkRegion() completed, state=" + aiCoachRegionState);
                    IRecommendRegionCB iRecommendRegionCB2222 = anonymousClass1.$callback;
                    Result.Companion companion3222 = Result.INSTANCE;
                    iRecommendRegionCB2222.onResult(aiCoachRegionState.getWireValue());
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                    if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                    }
                    return Unit.INSTANCE;
                }
            }
            aiCoachRegionState = (AiCoachRegionState) obj;
            if (aiCoachRegionState == null) {
                aiCoachRegionState = AiCoachRegionState.UNKNOWN;
            } else {
                if (!invokeSuspend$isCurrentRequest(featureAvailabilityRuntime, anonymousClass1.$requestScope, anonymousClass1.$accountCountry)) {
                    aiCoachRegionState = null;
                }
                if (aiCoachRegionState != null) {
                }
            }
            f2b.o(HRecommendImpl.TAG, "checkRegion() completed, state=" + aiCoachRegionState);
            IRecommendRegionCB iRecommendRegionCB22222 = anonymousClass1.$callback;
            Result.Companion companion32222 = Result.INSTANCE;
            iRecommendRegionCB22222.onResult(aiCoachRegionState.getWireValue());
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void analyze$lambda$2(HRecommendImpl hRecommendImpl, int i, IBinder iBinder) {
        Intrinsics.checkNotNull(iBinder);
        hRecommendImpl.removeDeadCallback(i, iBinder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyCallbacksForTimestamp(int updateTimestamp, AnalyzeResult analyzeResult, int errorCode, String sourceScope) {
        Object objM4889constructorimpl;
        List<CallbackRegistration> listD = this.requestRegistry.d(updateTimestamp);
        if (listD.isEmpty()) {
            f2b.v(TAG, "notifyCallbacksForTimestamp() no live callbacks");
            return;
        }
        f2b.o(TAG, "notifyCallbacksForTimestamp() callbackCount=" + listD.size());
        for (CallbackRegistration callbackRegistration : listD) {
            IBinder iBinderAsBinder = callbackRegistration.getCallback().asBinder();
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m4889constructorimpl(Boolean.valueOf(iBinderAsBinder.unlinkToDeath(callbackRegistration.getDeathRecipient(), 0)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (iBinderAsBinder.isBinderAlive()) {
                try {
                    if (Intrinsics.areEqual(callbackRegistration.getRequestScope(), sourceScope) && Intrinsics.areEqual(sourceScope, euf.a.f())) {
                        callbackRegistration.getCallback().onResult(analyzeResult, errorCode);
                    } else {
                        callbackRegistration.getCallback().onResult(null, RequestConstant.TYPE_PROFILE_REQUEST);
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                    f2b.v(TAG, "notifyCallbacksForTimestamp() callback unavailable");
                }
            }
        }
    }

    private final void removeDeadCallback(int updateTimestamp, final IBinder binder) {
        this.requestRegistry.c(updateTimestamp, new Function1() { // from class: com.oplus.aiunit.vision.dn8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HRecommendImpl.removeDeadCallback$lambda$7(binder, (HRecommendImpl.CallbackRegistration) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeDeadCallback$lambda$7(IBinder iBinder, CallbackRegistration it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getCallback().asBinder(), iBinder);
    }

    @Override // com.heytap.sports.recommend.IRecommendAidl
    public void analyze(@NotNull HealthStatus healthStatus, @NotNull IRecommendCB callBack) throws RemoteException {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(healthStatus, "healthStatus");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        f2b.o(TAG, "analyze() request received");
        if (xye.f()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                callBack.onResult(null, 4);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                f2b.v(TAG, "cloud sync rejection callback unavailable");
                return;
            }
            return;
        }
        final int updateTimestamp = healthStatus.getUpdateTimestamp();
        String strF = euf.a.f();
        final IBinder iBinderAsBinder = callBack.asBinder();
        IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.en8
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                HRecommendImpl.analyze$lambda$2(this.a, updateTimestamp, iBinderAsBinder);
            }
        };
        try {
            iBinderAsBinder.linkToDeath(deathRecipient, 0);
            if (this.requestRegistry.b(updateTimestamp, new CallbackRegistration(callBack, deathRecipient, strF))) {
                BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new AnonymousClass4(healthStatus, strF, this, updateTimestamp, null), 3, null);
            } else {
                f2b.o(TAG, "analyze() same request processing, callback added to list");
            }
        } catch (RemoteException unused) {
            f2b.v(TAG, "callback already dead");
        }
    }

    @Override // com.heytap.sports.recommend.IRecommendAidl
    public void checkRegion(@NotNull String accountCountry, @NotNull String requestScope, @NotNull IRecommendRegionCB callback) {
        Intrinsics.checkNotNullParameter(accountCountry, "accountCountry");
        Intrinsics.checkNotNullParameter(requestScope, "requestScope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        f2b.o(TAG, "checkRegion() request received, process=" + c0f.a());
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new AnonymousClass1(accountCountry, requestScope, callback, null), 3, null);
    }

    public final void close() {
        CoroutineScopeKt.cancel$default(this.mCoroutineScope, null, 1, null);
        for (CallbackRegistration callbackRegistration : this.requestRegistry.a()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m4889constructorimpl(Boolean.valueOf(callbackRegistration.getCallback().asBinder().unlinkToDeath(callbackRegistration.getDeathRecipient(), 0)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
