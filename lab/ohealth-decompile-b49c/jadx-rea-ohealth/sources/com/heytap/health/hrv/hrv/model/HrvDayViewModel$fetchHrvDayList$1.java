package com.heytap.health.hrv.hrv.model;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.udd;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.hrv.model.HrvDayViewModel$fetchHrvDayList$1", f = "HrvDayViewModel.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HrvDayViewModel$fetchHrvDayList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ HrvDataType $hrvDataType;
    final /* synthetic */ long $maxTime;
    final /* synthetic */ long $minTime;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ HrvDayViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.hrv.hrv.model.HrvDayViewModel$fetchHrvDayList$1$1", f = "HrvDayViewModel.kt", i = {0, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7}, l = {69, 69, 72, 72, 75, 75, 77, 77}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext", "sleepDayStatList", "$this$withContext", "sleepDayStatList", "$this$withContext", "sleepDayStatList", "hrvStatList", "$this$withContext", "sleepDayStatList", "hrvStatList", "$this$withContext", "sleepDayStatList", "hrvStatList", "$this$withContext", "sleepDayStatList", "hrvStatList"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    /* renamed from: com.heytap.health.hrv.hrv.model.HrvDayViewModel$fetchHrvDayList$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $endTime;
        final /* synthetic */ HrvDataType $hrvDataType;
        final /* synthetic */ long $maxTime;
        final /* synthetic */ long $minTime;
        final /* synthetic */ long $startTime;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ HrvDayViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HrvDataType hrvDataType, HrvDayViewModel hrvDayViewModel, long j, long j2, long j3, long j4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$hrvDataType = hrvDataType;
            this.this$0 = hrvDayViewModel;
            this.$startTime = j;
            this.$endTime = j2;
            this.$minTime = j3;
            this.$maxTime = j4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$hrvDataType, this.this$0, this.$startTime, this.$endTime, this.$minTime, this.$maxTime, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x00b2 A[PHI: r3
  0x00b2: PHI (r3v8 java.lang.Object) = (r3v6 java.lang.Object), (r3v13 java.lang.Object) binds: [B:18:0x00ae, B:12:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00e1 A[PHI: r3 r9
  0x00e1: PHI (r3v14 java.lang.Object) = (r3v12 java.lang.Object), (r3v19 java.lang.Object) binds: [B:21:0x00dd, B:11:0x0066] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r9v3 java.util.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>) = 
  (r9v2 java.util.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>)
  (r9v4 java.util.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>)
 binds: [B:21:0x00dd, B:11:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00f2 A[PHI: r3 r9
  0x00f2: PHI (r3v20 java.lang.Object) = (r3v16 java.lang.Object), (r3v30 java.lang.Object) binds: [B:24:0x00ee, B:10:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x00f2: PHI (r9v5 java.util.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>) = 
  (r9v3 java.util.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>)
  (r9v6 java.util.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>)
 binds: [B:24:0x00ee, B:10:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0146  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0188  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objAwait;
            Object objC;
            List<SleepDayStat> list;
            Object objAwait2;
            Object objC2;
            List<PhysicalMentalStat> list2;
            Object objAwait3;
            List<SleepDayStat> list3;
            Object objAwait4;
            Object objC3;
            List<PhysicalMentalStat> list4;
            List<PhysicalMentalStatus> list5;
            Object objC4;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HrvDayViewModel$fetchHrvDayList$1$1$sleepDayStatList$1(this.this$0, this.$minTime, this.$maxTime, null), 3, null);
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objAwait = deferredAsync$default.await(this);
                    if (objAwait != coroutine_suspended) {
                        this.L$0 = coroutineScope;
                        this.label = 2;
                        objC = qeh.c((udd) objAwait, this);
                        if (objC != coroutine_suspended) {
                            Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
                            list = (List) objC;
                            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1(this.this$0, this.$minTime, this.$maxTime, this.$hrvDataType, null), 3, null);
                            this.L$0 = coroutineScope;
                            this.L$1 = list;
                            this.label = 3;
                            objAwait2 = deferredAsync$default2.await(this);
                            if (objAwait2 != coroutine_suspended) {
                                this.L$0 = coroutineScope;
                                this.L$1 = list;
                                this.label = 4;
                                objC2 = qeh.c((udd) objAwait2, this);
                                if (objC2 != coroutine_suspended) {
                                    Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
                                    list2 = (List) objC2;
                                    if (this.$hrvDataType != HrvDataType.SLEEP) {
                                        Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HrvDayViewModel$fetchHrvDayList$1$1$hrvList$1(this.this$0, this.$startTime, this.$endTime, null), 3, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = list;
                                        this.L$2 = list2;
                                        this.label = 5;
                                        objAwait4 = deferredAsync$default3.await(this);
                                        if (objAwait4 != coroutine_suspended) {
                                            list3 = list;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = list3;
                                            this.L$2 = list2;
                                            this.label = 6;
                                            objC3 = qeh.c((udd) objAwait4, this);
                                            if (objC3 != coroutine_suspended) {
                                                list4 = list2;
                                                list5 = (List) objC3;
                                                List<PhysicalMentalStat> list6 = list4;
                                                List<PhysicalMentalStatus> list7 = list5;
                                                List<SleepDayStat> list8 = list3;
                                                Intrinsics.checkNotNull(list7);
                                                this.this$0.t().postValue(this.this$0.w().a(this.$startTime, this.$endTime, list8, list6, list7, this.$hrvDataType));
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    } else {
                                        Deferred deferredAsync$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HrvDayViewModel$fetchHrvDayList$1$1$hrvList$2(this.this$0, this.$minTime, this.$maxTime, null), 3, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = list;
                                        this.L$2 = list2;
                                        this.label = 7;
                                        objAwait3 = deferredAsync$default4.await(this);
                                        if (objAwait3 != coroutine_suspended) {
                                            list3 = list;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = list3;
                                            this.L$2 = list2;
                                            this.label = 8;
                                            objC4 = qeh.c((udd) objAwait3, this);
                                            if (objC4 != coroutine_suspended) {
                                                list4 = list2;
                                                list5 = (List) objC4;
                                                List<PhysicalMentalStat> list62 = list4;
                                                List<PhysicalMentalStatus> list72 = list5;
                                                List<SleepDayStat> list82 = list3;
                                                Intrinsics.checkNotNull(list72);
                                                this.this$0.t().postValue(this.this$0.w().a(this.$startTime, this.$endTime, list82, list62, list72, this.$hrvDataType));
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    this.L$0 = coroutineScope;
                    this.label = 2;
                    objC = qeh.c((udd) objAwait, this);
                    if (objC != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    objC = obj;
                    Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
                    list = (List) objC;
                    Deferred deferredAsync$default22 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1(this.this$0, this.$minTime, this.$maxTime, this.$hrvDataType, null), 3, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = list;
                    this.label = 3;
                    objAwait2 = deferredAsync$default22.await(this);
                    if (objAwait2 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 3:
                    List<SleepDayStat> list9 = (List) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list = list9;
                    objAwait2 = obj;
                    this.L$0 = coroutineScope;
                    this.L$1 = list;
                    this.label = 4;
                    objC2 = qeh.c((udd) objAwait2, this);
                    if (objC2 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 4:
                    List<SleepDayStat> list10 = (List) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list = list10;
                    objC2 = obj;
                    Intrinsics.checkNotNullExpressionValue(objC2, "awaitOnce(...)");
                    list2 = (List) objC2;
                    if (this.$hrvDataType != HrvDataType.SLEEP) {
                    }
                    return coroutine_suspended;
                case 5:
                    List<PhysicalMentalStat> list11 = (List) this.L$2;
                    list3 = (List) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list2 = list11;
                    objAwait4 = obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = list3;
                    this.L$2 = list2;
                    this.label = 6;
                    objC3 = qeh.c((udd) objAwait4, this);
                    if (objC3 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 6:
                    list4 = (List) this.L$2;
                    List<SleepDayStat> list12 = (List) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list3 = list12;
                    objC3 = obj;
                    list5 = (List) objC3;
                    List<PhysicalMentalStat> list622 = list4;
                    List<PhysicalMentalStatus> list722 = list5;
                    List<SleepDayStat> list822 = list3;
                    Intrinsics.checkNotNull(list722);
                    this.this$0.t().postValue(this.this$0.w().a(this.$startTime, this.$endTime, list822, list622, list722, this.$hrvDataType));
                    return Unit.INSTANCE;
                case 7:
                    List<PhysicalMentalStat> list13 = (List) this.L$2;
                    list3 = (List) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list2 = list13;
                    objAwait3 = obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = list3;
                    this.L$2 = list2;
                    this.label = 8;
                    objC4 = qeh.c((udd) objAwait3, this);
                    if (objC4 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 8:
                    list4 = (List) this.L$2;
                    List<SleepDayStat> list14 = (List) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list3 = list14;
                    objC4 = obj;
                    list5 = (List) objC4;
                    List<PhysicalMentalStat> list6222 = list4;
                    List<PhysicalMentalStatus> list7222 = list5;
                    List<SleepDayStat> list8222 = list3;
                    Intrinsics.checkNotNull(list7222);
                    this.this$0.t().postValue(this.this$0.w().a(this.$startTime, this.$endTime, list8222, list6222, list7222, this.$hrvDataType));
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
    public HrvDayViewModel$fetchHrvDayList$1(HrvDataType hrvDataType, HrvDayViewModel hrvDayViewModel, long j, long j2, long j3, long j4, Continuation<? super HrvDayViewModel$fetchHrvDayList$1> continuation) {
        super(2, continuation);
        this.$hrvDataType = hrvDataType;
        this.this$0 = hrvDayViewModel;
        this.$startTime = j;
        this.$endTime = j2;
        this.$minTime = j3;
        this.$maxTime = j4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HrvDayViewModel$fetchHrvDayList$1(this.$hrvDataType, this.this$0, this.$startTime, this.$endTime, this.$minTime, this.$maxTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$hrvDataType, this.this$0, this.$startTime, this.$endTime, this.$minTime, this.$maxTime, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HrvDayViewModel$fetchHrvDayList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
