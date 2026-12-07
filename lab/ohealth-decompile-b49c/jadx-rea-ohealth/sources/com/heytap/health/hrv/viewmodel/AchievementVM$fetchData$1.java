package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.model.AchievementRepository;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gm8;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementVM$fetchData$1", f = "AchievementVM.kt", i = {0, 0, 0, 0, 0}, l = {165}, m = "invokeSuspend", n = {"focusStart", "focusEnd", "historyStart", "historyEnd", "isFocusToday"}, s = {"J$0", "J$1", "J$2", "J$3", "Z$0"})
/* loaded from: classes10.dex */
public final class AchievementVM$fetchData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $focusDate;
    final /* synthetic */ boolean $forceNotifyUi;
    final /* synthetic */ long $generation;
    final /* synthetic */ boolean $softRefresh;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    boolean Z$0;
    int label;
    final /* synthetic */ AchievementVM this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementVM$fetchData$1$1", f = "AchievementVM.kt", i = {0, 0, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6}, l = {FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE, 183, FitnessProto$FitnessCmdId.CMD_MCU_AUTO_PAUSE_SPORT_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE, 205, 209}, m = "invokeSuspend", n = {"$this$coroutineScope", "goalsDeferred", "$this$coroutineScope", "goalsDeferred", "focusDbStats", "$this$coroutineScope", "goalsDeferred", "$this$coroutineScope", "goalsDeferred", "goals", "$this$coroutineScope", "goalsDeferred", "goals", "focusLiveStats", "$this$coroutineScope", "goalsDeferred", "goals", "$this$coroutineScope", "goalsDeferred", "goals", "historyStats"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.heytap.health.hrv.viewmodel.AchievementVM$fetchData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $focusEnd;
        final /* synthetic */ long $focusStart;
        final /* synthetic */ boolean $forceNotifyUi;
        final /* synthetic */ long $generation;
        final /* synthetic */ long $historyEnd;
        final /* synthetic */ long $historyStart;
        final /* synthetic */ boolean $isFocusToday;
        final /* synthetic */ boolean $softRefresh;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ AchievementVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, AchievementVM achievementVM, long j, long j2, long j3, boolean z2, long j4, long j5, boolean z3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$softRefresh = z;
            this.this$0 = achievementVM;
            this.$focusStart = j;
            this.$focusEnd = j2;
            this.$generation = j3;
            this.$isFocusToday = z2;
            this.$historyStart = j4;
            this.$historyEnd = j5;
            this.$forceNotifyUi = z3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$softRefresh, this.this$0, this.$focusStart, this.$focusEnd, this.$generation, this.$isFocusToday, this.$historyStart, this.$historyEnd, this.$forceNotifyUi, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0073 A[PHI: r0 r1 r9 r10
  0x0073: PHI (r0v25 kotlinx.coroutines.Deferred) = (r0v18 kotlinx.coroutines.Deferred), (r0v35 kotlinx.coroutines.Deferred) binds: [B:30:0x0133, B:10:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r1v9 java.lang.Object) = (r1v7 java.lang.Object), (r1v12 java.lang.Object) binds: [B:30:0x0133, B:10:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r9v7 kotlinx.coroutines.CoroutineScope) = (r9v4 kotlinx.coroutines.CoroutineScope), (r9v8 kotlinx.coroutines.CoroutineScope) binds: [B:30:0x0133, B:10:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r10v10 java.lang.Object) = (r10v7 java.lang.Object), (r10v11 java.lang.Object) binds: [B:30:0x0133, B:10:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00e2  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00e5  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0198  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x020b  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x021d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            CoroutineScope coroutineScope;
            Object obj2;
            Deferred deferred;
            Object objL;
            List list;
            Deferred deferred2;
            Object objAwait;
            Deferred deferred3;
            AnonymousClass1 anonymousClass1;
            AchievementRepository.AchievementGoals achievementGoals;
            Object objH;
            Deferred deferred4;
            AchievementRepository.AchievementGoals achievementGoals2;
            List list2;
            AchievementRepository.AchievementGoals achievementGoals3;
            Deferred deferred5;
            Object objH2;
            Deferred deferred6;
            List<PhysicalMentalAchievement> list3;
            AnonymousClass1 anonymousClass12 = this;
            CoroutineScope coroutineScope2 = (CoroutineScope) anonymousClass12.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (anonymousClass12.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new AchievementVM$fetchData$1$1$goalsDeferred$1(anonymousClass12.this$0, null), 3, null);
                    coroutineScope = coroutineScope2;
                    if (anonymousClass12.$softRefresh) {
                        obj2 = null;
                        deferred = deferredAsync$default;
                        anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        anonymousClass12.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                        anonymousClass12.L$2 = obj2;
                        anonymousClass12.label = 3;
                        objAwait = deferred.await(anonymousClass12);
                        if (objAwait != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    AchievementRepository achievementRepository = anonymousClass12.this$0.mRepo;
                    String str = anonymousClass12.this$0.mSsoid;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getMSsoid$p(...)");
                    long j = anonymousClass12.$focusStart;
                    long j2 = anonymousClass12.$focusEnd;
                    anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    anonymousClass12.L$1 = deferredAsync$default;
                    anonymousClass12.label = 1;
                    obj2 = null;
                    objL = achievementRepository.l(str, j, j2, anonymousClass12);
                    if (objL != coroutine_suspended) {
                        List list4 = (List) objL;
                        if (anonymousClass12.$generation == anonymousClass12.this$0.fetchGeneration) {
                            return Unit.INSTANCE;
                        }
                        AchievementVM achievementVM = anonymousClass12.this$0;
                        long j3 = anonymousClass12.$generation;
                        anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        anonymousClass12.L$1 = deferredAsync$default;
                        anonymousClass12.L$2 = list4;
                        anonymousClass12.label = 2;
                        if (achievementVM.V(list4, j3, false, false, anonymousClass12) != coroutine_suspended) {
                            list = list4;
                            deferred2 = deferredAsync$default;
                            f2b.c("AchievementVM", "focus day db posted size:" + list.size());
                            deferred = deferred2;
                            anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            anonymousClass12.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                            anonymousClass12.L$2 = obj2;
                            anonymousClass12.label = 3;
                            objAwait = deferred.await(anonymousClass12);
                            if (objAwait != coroutine_suspended) {
                                deferred3 = deferred;
                                AchievementRepository.AchievementGoals achievementGoals4 = (AchievementRepository.AchievementGoals) objAwait;
                                if (anonymousClass12.$generation == anonymousClass12.this$0.fetchGeneration) {
                                    return Unit.INSTANCE;
                                }
                                if (anonymousClass12.$softRefresh || !anonymousClass12.$isFocusToday) {
                                    anonymousClass1 = anonymousClass12;
                                    achievementGoals = achievementGoals4;
                                    AchievementRepository achievementRepository2 = anonymousClass1.this$0.mRepo;
                                    String str2 = anonymousClass1.this$0.mSsoid;
                                    Intrinsics.checkNotNullExpressionValue(str2, "access$getMSsoid$p(...)");
                                    long j4 = anonymousClass1.$historyStart;
                                    long j5 = anonymousClass1.$historyEnd;
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(achievementGoals);
                                    anonymousClass1.L$3 = obj2;
                                    anonymousClass1.label = 6;
                                    objH2 = achievementRepository2.h(str2, j4, j5, achievementGoals, anonymousClass1);
                                    if (objH2 != coroutine_suspended) {
                                        deferred6 = deferred3;
                                        List<PhysicalMentalAchievement> list5 = (List) objH2;
                                        if (anonymousClass1.$generation == anonymousClass1.this$0.fetchGeneration) {
                                            return Unit.INSTANCE;
                                        }
                                        AchievementVM achievementVM2 = anonymousClass1.this$0;
                                        long j6 = anonymousClass1.$generation;
                                        boolean z = anonymousClass1.$forceNotifyUi;
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(deferred6);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(achievementGoals);
                                        anonymousClass1.L$3 = list5;
                                        anonymousClass1.label = 7;
                                        anonymousClass12 = anonymousClass1;
                                        if (achievementVM2.V(list5, j6, true, z, anonymousClass12) != coroutine_suspended) {
                                            list3 = list5;
                                            f2b.c("AchievementVM", "history posted size:" + list3.size());
                                            anonymousClass12.this$0.W(list3);
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    AchievementRepository achievementRepository3 = anonymousClass12.this$0.mRepo;
                                    String str3 = anonymousClass12.this$0.mSsoid;
                                    Intrinsics.checkNotNullExpressionValue(str3, "access$getMSsoid$p(...)");
                                    long j7 = anonymousClass12.$focusStart;
                                    long j8 = anonymousClass12.$focusEnd;
                                    anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    anonymousClass12.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                                    anonymousClass12.L$2 = achievementGoals4;
                                    anonymousClass12.label = 4;
                                    anonymousClass1 = anonymousClass12;
                                    objH = achievementRepository3.h(str3, j7, j8, achievementGoals4, anonymousClass1);
                                    if (objH != coroutine_suspended) {
                                        deferred4 = deferred3;
                                        achievementGoals2 = achievementGoals4;
                                        List list6 = (List) objH;
                                        if (anonymousClass1.$generation == anonymousClass1.this$0.fetchGeneration) {
                                            return Unit.INSTANCE;
                                        }
                                        AchievementVM achievementVM3 = anonymousClass1.this$0;
                                        long j9 = anonymousClass1.$generation;
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(deferred4);
                                        anonymousClass1.L$2 = achievementGoals2;
                                        anonymousClass1.L$3 = list6;
                                        anonymousClass1.label = 5;
                                        if (achievementVM3.V(list6, j9, false, false, anonymousClass1) != coroutine_suspended) {
                                            list2 = list6;
                                            achievementGoals3 = achievementGoals2;
                                            deferred5 = deferred4;
                                            f2b.c("AchievementVM", "focus day live posted size:" + list2.size());
                                            achievementGoals = achievementGoals3;
                                            deferred3 = deferred5;
                                            AchievementRepository achievementRepository22 = anonymousClass1.this$0.mRepo;
                                            String str22 = anonymousClass1.this$0.mSsoid;
                                            Intrinsics.checkNotNullExpressionValue(str22, "access$getMSsoid$p(...)");
                                            long j42 = anonymousClass1.$historyStart;
                                            long j52 = anonymousClass1.$historyEnd;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(achievementGoals);
                                            anonymousClass1.L$3 = obj2;
                                            anonymousClass1.label = 6;
                                            objH2 = achievementRepository22.h(str22, j42, j52, achievementGoals, anonymousClass1);
                                            if (objH2 != coroutine_suspended) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    Deferred deferred7 = (Deferred) anonymousClass12.L$1;
                    ResultKt.throwOnFailure(obj);
                    deferredAsync$default = deferred7;
                    obj2 = null;
                    coroutineScope = coroutineScope2;
                    objL = obj;
                    List list42 = (List) objL;
                    if (anonymousClass12.$generation == anonymousClass12.this$0.fetchGeneration) {
                    }
                    break;
                case 2:
                    list = (List) anonymousClass12.L$2;
                    deferred2 = (Deferred) anonymousClass12.L$1;
                    ResultKt.throwOnFailure(obj);
                    obj2 = null;
                    coroutineScope = coroutineScope2;
                    f2b.c("AchievementVM", "focus day db posted size:" + list.size());
                    deferred = deferred2;
                    anonymousClass12.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    anonymousClass12.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                    anonymousClass12.L$2 = obj2;
                    anonymousClass12.label = 3;
                    objAwait = deferred.await(anonymousClass12);
                    if (objAwait != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 3:
                    deferred = (Deferred) anonymousClass12.L$1;
                    ResultKt.throwOnFailure(obj);
                    obj2 = null;
                    coroutineScope = coroutineScope2;
                    objAwait = obj;
                    deferred3 = deferred;
                    AchievementRepository.AchievementGoals achievementGoals42 = (AchievementRepository.AchievementGoals) objAwait;
                    if (anonymousClass12.$generation == anonymousClass12.this$0.fetchGeneration) {
                    }
                    break;
                case 4:
                    AchievementRepository.AchievementGoals achievementGoals5 = (AchievementRepository.AchievementGoals) anonymousClass12.L$2;
                    Deferred deferred8 = (Deferred) anonymousClass12.L$1;
                    ResultKt.throwOnFailure(obj);
                    achievementGoals2 = achievementGoals5;
                    obj2 = null;
                    deferred4 = deferred8;
                    coroutineScope = coroutineScope2;
                    objH = obj;
                    anonymousClass1 = anonymousClass12;
                    List list62 = (List) objH;
                    if (anonymousClass1.$generation == anonymousClass1.this$0.fetchGeneration) {
                    }
                    break;
                case 5:
                    list2 = (List) anonymousClass12.L$3;
                    achievementGoals3 = (AchievementRepository.AchievementGoals) anonymousClass12.L$2;
                    deferred5 = (Deferred) anonymousClass12.L$1;
                    ResultKt.throwOnFailure(obj);
                    obj2 = null;
                    coroutineScope = coroutineScope2;
                    anonymousClass1 = anonymousClass12;
                    f2b.c("AchievementVM", "focus day live posted size:" + list2.size());
                    achievementGoals = achievementGoals3;
                    deferred3 = deferred5;
                    AchievementRepository achievementRepository222 = anonymousClass1.this$0.mRepo;
                    String str222 = anonymousClass1.this$0.mSsoid;
                    Intrinsics.checkNotNullExpressionValue(str222, "access$getMSsoid$p(...)");
                    long j422 = anonymousClass1.$historyStart;
                    long j522 = anonymousClass1.$historyEnd;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(achievementGoals);
                    anonymousClass1.L$3 = obj2;
                    anonymousClass1.label = 6;
                    objH2 = achievementRepository222.h(str222, j422, j522, achievementGoals, anonymousClass1);
                    if (objH2 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 6:
                    AchievementRepository.AchievementGoals achievementGoals6 = (AchievementRepository.AchievementGoals) anonymousClass12.L$2;
                    deferred6 = (Deferred) anonymousClass12.L$1;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope2;
                    anonymousClass1 = anonymousClass12;
                    achievementGoals = achievementGoals6;
                    objH2 = obj;
                    List<PhysicalMentalAchievement> list52 = (List) objH2;
                    if (anonymousClass1.$generation == anonymousClass1.this$0.fetchGeneration) {
                    }
                    break;
                case 7:
                    list3 = (List) anonymousClass12.L$3;
                    ResultKt.throwOnFailure(obj);
                    f2b.c("AchievementVM", "history posted size:" + list3.size());
                    anonymousClass12.this$0.W(list3);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementVM$fetchData$1(LocalDate localDate, long j, boolean z, boolean z2, AchievementVM achievementVM, Continuation<? super AchievementVM$fetchData$1> continuation) {
        super(2, continuation);
        this.$focusDate = localDate;
        this.$generation = j;
        this.$softRefresh = z;
        this.$forceNotifyUi = z2;
        this.this$0 = achievementVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementVM$fetchData$1(this.$focusDate, this.$generation, this.$softRefresh, this.$forceNotifyUi, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AchievementVM achievementVM;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        gm8.Companion companion = gm8.INSTANCE;
                        long jK = companion.k(this.$focusDate);
                        LocalDate localDatePlusDays = this.$focusDate.plusDays(1L);
                        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                        long jK2 = companion.k(localDatePlusDays) - 1;
                        long jF = companion.f();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        boolean zAreEqual = Intrinsics.areEqual(this.$focusDate, LocalDate.now());
                        f2b.o("AchievementVM", "fetchData focusDate:" + this.$focusDate + " generation:" + this.$generation + " isFocusToday:" + zAreEqual + " softRefresh:" + this.$softRefresh + " forceNotifyUi:" + this.$forceNotifyUi);
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$softRefresh, this.this$0, jK, jK2, this.$generation, zAreEqual, jF, jCurrentTimeMillis, this.$forceNotifyUi, null);
                        this.J$0 = jK;
                        this.J$1 = jK2;
                        this.J$2 = jF;
                        this.J$3 = jCurrentTimeMillis;
                        this.Z$0 = zAreEqual;
                        this.label = 1;
                        if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Exception e) {
                    f2b.g("AchievementVM", "fetchData error: " + e);
                    if (this.$generation == this.this$0.fetchGeneration && !this.$softRefresh) {
                        this.this$0._historyReady.postValue(Boxing.boxBoolean(false));
                    }
                    if (this.$generation == this.this$0.fetchGeneration) {
                    }
                }
                if (this.$generation == achievementVM.fetchGeneration) {
                    this.this$0.forceNotifyFetchInFlight = false;
                }
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                throw e2;
            }
        } finally {
            if (this.$generation == this.this$0.fetchGeneration) {
                this.this$0.forceNotifyFetchInFlight = false;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementVM$fetchData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
