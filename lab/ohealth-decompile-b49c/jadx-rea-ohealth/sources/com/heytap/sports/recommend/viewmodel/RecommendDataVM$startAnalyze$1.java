package com.heytap.sports.recommend.viewmodel;

import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.repo.RecommendRepo;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.tlo;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.viewmodel.RecommendDataVM$startAnalyze$1", f = "RecommendDataVM.kt", i = {0, 1, 1, 2, 2, 2, 2}, l = {312, 325, 341}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "cached", "$this$launch", "cached", "result", "errorCode"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes7.dex */
public final class RecommendDataVM$startAnalyze$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HealthStatus $healthData;
    final /* synthetic */ boolean $isAuto;
    final /* synthetic */ String $requestScope;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.recommend.viewmodel.RecommendDataVM$startAnalyze$1$1", f = "RecommendDataVM.kt", i = {}, l = {326}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.recommend.viewmodel.RecommendDataVM$startAnalyze$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends AnalyzeResult, ? extends Integer>>, Object> {
        final /* synthetic */ HealthStatus $healthData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HealthStatus healthStatus, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$healthData = healthStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$healthData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends AnalyzeResult, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<AnalyzeResult, Integer>>) continuation);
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
            RecommendRepo recommendRepo = new RecommendRepo();
            HealthStatus healthStatus = this.$healthData;
            this.label = 1;
            Object objA = recommendRepo.a(healthStatus, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<AnalyzeResult, Integer>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendDataVM$startAnalyze$1(String str, boolean z, HealthStatus healthStatus, Continuation<? super RecommendDataVM$startAnalyze$1> continuation) {
        super(2, continuation);
        this.$requestScope = str;
        this.$isAuto = z;
        this.$healthData = healthStatus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendDataVM$startAnalyze$1 recommendDataVM$startAnalyze$1 = new RecommendDataVM$startAnalyze$1(this.$requestScope, this.$isAuto, this.$healthData, continuation);
        recommendDataVM$startAnalyze$1.L$0 = obj;
        return recommendDataVM$startAnalyze$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.heytap.sports.recommend.viewmodel.RecommendDataVM.analyzeJob, r0.getCoroutineContext().get(kotlinx.coroutines.Job.INSTANCE)) != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0282 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0187 A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0020, B:64:0x017f, B:66:0x0187, B:71:0x01a0, B:73:0x01b2, B:78:0x01cb, B:80:0x01d4, B:81:0x01e7, B:83:0x01f6, B:85:0x01fb, B:84:0x01f9, B:15:0x0034, B:51:0x0126, B:53:0x0146, B:60:0x0160, B:91:0x0220, B:96:0x0245, B:101:0x026a, B:16:0x0039, B:22:0x0053, B:24:0x005b, B:30:0x007f, B:32:0x0089, B:34:0x0091, B:36:0x009d, B:38:0x00ad, B:40:0x00bf, B:42:0x00c3, B:43:0x00c6, B:48:0x00ee, B:19:0x0040), top: B:110:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a0 A[Catch: all -> 0x0025, TRY_ENTER, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0020, B:64:0x017f, B:66:0x0187, B:71:0x01a0, B:73:0x01b2, B:78:0x01cb, B:80:0x01d4, B:81:0x01e7, B:83:0x01f6, B:85:0x01fb, B:84:0x01f9, B:15:0x0034, B:51:0x0126, B:53:0x0146, B:60:0x0160, B:91:0x0220, B:96:0x0245, B:101:0x026a, B:16:0x0039, B:22:0x0053, B:24:0x005b, B:30:0x007f, B:32:0x0089, B:34:0x0091, B:36:0x009d, B:38:0x00ad, B:40:0x00bf, B:42:0x00c3, B:43:0x00c6, B:48:0x00ee, B:19:0x0040), top: B:110:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0245 A[Catch: all -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0020, B:64:0x017f, B:66:0x0187, B:71:0x01a0, B:73:0x01b2, B:78:0x01cb, B:80:0x01d4, B:81:0x01e7, B:83:0x01f6, B:85:0x01fb, B:84:0x01f9, B:15:0x0034, B:51:0x0126, B:53:0x0146, B:60:0x0160, B:91:0x0220, B:96:0x0245, B:101:0x026a, B:16:0x0039, B:22:0x0053, B:24:0x005b, B:30:0x007f, B:32:0x0089, B:34:0x0091, B:36:0x009d, B:38:0x00ad, B:40:0x00bf, B:42:0x00c3, B:43:0x00c6, B:48:0x00ee, B:19:0x0040), top: B:110:0x000e }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AnalyzeResult analyzeResultJ;
        RecommendDataVM recommendDataVM;
        Unit unit;
        int iIntValue;
        String str;
        euf eufVar;
        int i;
        AnalyzeResult analyzeResult;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                RecommendDataVM recommendDataVM2 = RecommendDataVM.a;
                String str2 = this.$requestScope;
                boolean z = !this.$isAuto;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = recommendDataVM2.A(str2, z, this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.I$0;
                    analyzeResult = (AnalyzeResult) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        unit = Unit.INSTANCE;
                        if (!Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                            return unit;
                        }
                    } else {
                        if (this.$healthData.getUpdateTimestamp() == euf.a.n().getUpdateTimestamp()) {
                            RecommendDataVM recommendDataVM3 = RecommendDataVM.a;
                            recommendDataVM3.w(analyzeResult, i, this.$isAuto);
                            if (analyzeResult == null) {
                                iin.e(w0h.j(R$string.recommend_region_check_failed));
                                recommendDataVM3.s().setValue(tlo.c.a);
                            } else {
                                recommendDataVM3.n().setValue(analyzeResult);
                                recommendDataVM3.s().setValue(this.$isAuto ? tlo.c.a : tlo.a.a);
                            }
                            if (Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                                recommendDataVM3.q().setValue(Boxing.boxBoolean(false));
                            }
                            return Unit.INSTANCE;
                        }
                        unit = Unit.INSTANCE;
                        if (!Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                            return unit;
                        }
                    }
                    recommendDataVM = RecommendDataVM.a;
                    recommendDataVM.q().setValue(Boxing.boxBoolean(false));
                    return unit;
                }
                analyzeResultJ = (AnalyzeResult) this.L$1;
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) obj;
                AnalyzeResult analyzeResult2 = (AnalyzeResult) pair.component1();
                iIntValue = ((Number) pair.component2()).intValue();
                str = this.$requestScope;
                eufVar = euf.a;
                if (Intrinsics.areEqual(str, eufVar.f()) && this.$healthData.getUpdateTimestamp() == eufVar.n().getUpdateTimestamp()) {
                    if (iIntValue != -1002) {
                        recommendDataVM = RecommendDataVM.a;
                        recommendDataVM.i(AiCoachRegionState.UNKNOWN, this.$requestScope, !this.$isAuto);
                        unit = Unit.INSTANCE;
                        if (!Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                            return unit;
                        }
                    } else {
                        if (iIntValue != -1001) {
                            RecommendDataVM recommendDataVM4 = RecommendDataVM.a;
                            String str3 = this.$requestScope;
                            boolean z2 = true ^ this.$isAuto;
                            this.L$0 = coroutineScope;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(analyzeResultJ);
                            this.L$2 = analyzeResult2;
                            this.I$0 = iIntValue;
                            this.label = 3;
                            Object objA = recommendDataVM4.A(str3, z2, this);
                            if (objA != coroutine_suspended) {
                                i = iIntValue;
                                obj = objA;
                                analyzeResult = analyzeResult2;
                                if (((Boolean) obj).booleanValue()) {
                                }
                                recommendDataVM = RecommendDataVM.a;
                            }
                            return coroutine_suspended;
                        }
                        recommendDataVM = RecommendDataVM.a;
                        recommendDataVM.i(AiCoachRegionState.DISABLED, this.$requestScope, !this.$isAuto);
                        unit = Unit.INSTANCE;
                        if (!Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                            return unit;
                        }
                    }
                    recommendDataVM.q().setValue(Boxing.boxBoolean(false));
                    return unit;
                }
                unit = Unit.INSTANCE;
                if (!Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                    return unit;
                }
                recommendDataVM = RecommendDataVM.a;
                recommendDataVM.q().setValue(Boxing.boxBoolean(false));
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                euf eufVar2 = euf.a;
                analyzeResultJ = eufVar2.j(this.$requestScope);
                if (analyzeResultJ != null && this.$healthData.getUpdateTimestamp() > 0 && analyzeResultJ.getDeviceUpdateTime() == this.$healthData.getUpdateTimestamp() && this.$healthData.getUpdateTimestamp() == eufVar2.n().getUpdateTimestamp()) {
                    recommendDataVM = RecommendDataVM.a;
                    if (!recommendDataVM.m().getValue().booleanValue()) {
                        if (!this.$isAuto) {
                            recommendDataVM.w(analyzeResultJ, 1, false);
                        }
                        recommendDataVM.n().setValue(analyzeResultJ);
                        recommendDataVM.s().setValue(tlo.a.a);
                        unit = Unit.INSTANCE;
                        if (!Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                            return unit;
                        }
                        recommendDataVM.q().setValue(Boxing.boxBoolean(false));
                        return unit;
                    }
                }
                RecommendDataVM recommendDataVM5 = RecommendDataVM.a;
                recommendDataVM5.x(this.$isAuto);
                recommendDataVM5.s().setValue(tlo.b.a);
                recommendDataVM5.q().setValue(Boxing.boxBoolean(false));
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$healthData, null);
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(analyzeResultJ);
                this.label = 2;
                obj = BuildersKt.withContext(io2, anonymousClass1, this);
                if (obj != coroutine_suspended) {
                    Pair pair2 = (Pair) obj;
                    AnalyzeResult analyzeResult22 = (AnalyzeResult) pair2.component1();
                    iIntValue = ((Number) pair2.component2()).intValue();
                    str = this.$requestScope;
                    eufVar = euf.a;
                    if (Intrinsics.areEqual(str, eufVar.f())) {
                        if (iIntValue != -1002) {
                        }
                        recommendDataVM.q().setValue(Boxing.boxBoolean(false));
                        return unit;
                    }
                    unit = Unit.INSTANCE;
                    if (!Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                    }
                    recommendDataVM = RecommendDataVM.a;
                    recommendDataVM.q().setValue(Boxing.boxBoolean(false));
                    return unit;
                }
                return coroutine_suspended;
            }
            unit = Unit.INSTANCE;
        } catch (Throwable th) {
            if (Intrinsics.areEqual(RecommendDataVM.analyzeJob, coroutineScope.getCoroutineContext().get(Job.INSTANCE))) {
                RecommendDataVM.a.q().setValue(Boxing.boxBoolean(false));
            }
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendDataVM$startAnalyze$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
