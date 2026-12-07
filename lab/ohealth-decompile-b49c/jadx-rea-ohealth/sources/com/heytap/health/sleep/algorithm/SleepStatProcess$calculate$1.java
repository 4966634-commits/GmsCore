package com.heytap.health.sleep.algorithm;

import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.sleep.algorithm.SleepStatTimeProcess;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.aiunit.vision.efj;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1", f = "SleepStatProcess.kt", i = {0, 0, 1, 1, 1, 1}, l = {FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE, 140}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "timeList", "$i$f$withLock", "$i$a$-withLock$default-SleepStatProcess$calculate$1$1"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nSleepStatProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepStatProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatProcess$calculate$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,164:1\n116#2,10:165\n126#2:190\n17#3:175\n19#3:179\n49#3:180\n51#3:184\n17#3:185\n19#3:189\n46#4:176\n51#4:178\n46#4:181\n51#4:183\n46#4:186\n51#4:188\n105#5:177\n105#5:182\n105#5:187\n*S KotlinDebug\n*F\n+ 1 SleepStatProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatProcess$calculate$1\n*L\n72#1:165,10\n72#1:190\n95#1:175\n95#1:179\n103#1:180\n103#1:184\n123#1:185\n123#1:189\n95#1:176\n95#1:178\n103#1:181\n103#1:183\n123#1:186\n123#1:188\n95#1:177\n103#1:182\n123#1:187\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepStatProcess$calculate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $calibration;
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ SleepStatProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepStatProcess$calculate$1(SleepStatProcess sleepStatProcess, long j, long j2, boolean z, Continuation<? super SleepStatProcess$calculate$1> continuation) {
        super(2, continuation);
        this.this$0 = sleepStatProcess;
        this.$startTime = j;
        this.$endTime = j2;
        this.$calibration = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SleepStatProcess$calculate$1(this.this$0, this.$startTime, this.$endTime, this.$calibration, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        final SleepStatProcess sleepStatProcess;
        long j;
        boolean z;
        long j2;
        int i;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.this$0.mutex;
                SleepStatProcess sleepStatProcess2 = this.this$0;
                long j3 = this.$startTime;
                long j4 = this.$endTime;
                boolean z2 = this.$calibration;
                this.L$0 = mutex;
                this.L$1 = sleepStatProcess2;
                this.J$0 = j3;
                this.J$1 = j4;
                this.Z$0 = z2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex.lock(null, this) != coroutine_suspended) {
                    sleepStatProcess = sleepStatProcess2;
                    j = j3;
                    z = z2;
                    j2 = j4;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            int i3 = this.I$0;
            boolean z3 = this.Z$0;
            long j5 = this.J$1;
            long j6 = this.J$0;
            SleepStatProcess sleepStatProcess3 = (SleepStatProcess) this.L$1;
            Mutex mutex3 = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
            i = i3;
            mutex = mutex3;
            j2 = j5;
            sleepStatProcess = sleepStatProcess3;
            j = j6;
            z = z3;
            sleepStatProcess.hasCurDaySleepData = false;
            f2b.o("SleepStatProcess", "launch");
            List<SleepStatTimeProcess.SleepNeedSyncTime> listC = sleepStatProcess.process.c(j, j2);
            List<SleepStatTimeProcess.SleepNeedSyncTime> list = listC;
            if (list != null && !list.isEmpty()) {
                sleepStatProcess.sleepTimeList.clear();
                sleepStatProcess.sleepTimeList.addAll(listC);
                final Flow flowFlatMapConcat = FlowKt.flatMapConcat(FlowKt.asFlow(listC), new SleepStatProcess$calculate$1$1$1(sleepStatProcess, null));
                final Flow<List<SleepDayBean>> flow = new Flow<List<SleepDayBean>>() { // from class: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$1

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 SleepStatProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatProcess$calculate$1\n*L\n1#1,49:1\n18#2:50\n19#2:58\n96#3,7:51\n*E\n"})
                    /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector i;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$1$2", f = "SleepStatProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.i = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            boolean z;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.i;
                                List list = (List) obj;
                                if (list == null || list.isEmpty()) {
                                    f2b.o("SleepStatProcess", "no data");
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super List<SleepDayBean>> flowCollector, Continuation continuation) {
                        Object objCollect = flowFlatMapConcat.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final Flow flowFlatMapConcat2 = FlowKt.flatMapConcat(new Flow<SleepDayStat>() { // from class: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$map$1

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 SleepStatProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatProcess$calculate$1\n*L\n1#1,49:1\n50#2:50\n104#3,5:51\n*E\n"})
                    /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector i;
                        public final /* synthetic */ SleepStatProcess j;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$map$1$2", f = "SleepStatProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, SleepStatProcess sleepStatProcess) {
                            this.i = flowCollector;
                            this.j = sleepStatProcess;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.i;
                                SleepDayBean sleepDayBean = (SleepDayBean) ((List) obj).get(0);
                                efj efjVar = this.j.sleepStatTransform;
                                Intrinsics.checkNotNull(sleepDayBean);
                                SleepDayStat sleepDayStatB = efjVar.b(sleepDayBean, 0, SlicePageUtil.CHART_DETAILS_START_TIME, SlicePageUtil.CHART_DETAILS_START_TIME);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(sleepDayStatB, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super SleepDayStat> flowCollector, Continuation continuation) {
                        Object objCollect = flow.collect(new AnonymousClass2(flowCollector, sleepStatProcess), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, new SleepStatProcess$calculate$1$1$4(sleepStatProcess, null));
                Flow flowM6396catch = FlowKt.m6396catch(FlowKt.onCompletion(new Flow<Boolean>() { // from class: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$2

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 SleepStatProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatProcess$calculate$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n124#3:51\n*E\n"})
                    /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$2$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector i;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$2$2", f = "SleepStatProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.heytap.health.sleep.algorithm.SleepStatProcess$calculate$1$invokeSuspend$lambda$3$$inlined$filter$2$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.i = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.i;
                                if (((Boolean) obj).booleanValue()) {
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                        Object objCollect = flowFlatMapConcat2.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, new SleepStatProcess$calculate$1$1$6(sleepStatProcess, z, j, j2, null)), new SleepStatProcess$calculate$1$1$7(null));
                this.L$0 = mutex;
                this.L$1 = SpillingKt.nullOutSpilledVariable(listC);
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 2;
                if (FlowKt.collect(flowM6396catch, this) != coroutine_suspended) {
                    mutex2 = mutex;
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            f2b.o("SleepStatProcess", "not time range");
            Unit unit3 = Unit.INSTANCE;
            mutex.unlock(null);
            return unit3;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SleepStatProcess$calculate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
