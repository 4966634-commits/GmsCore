package com.heytap.health.sleep.disturb.util;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.oplus.aiunit.vision.b4e;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oe6;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.v4o;
import com.oplus.aiunit.vision.wv8;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0013\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ \u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/sleep/disturb/util/UsageProcess;", "", "<init>", "()V", "", "startTime", "endTime", "", "d", "(JJ)V", "e", "f", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "it", "", "g", "(Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineScope;", "mScope", "Lcom/oplus/aiunit/vision/oe6;", "b", "Lcom/oplus/aiunit/vision/oe6;", "disturbRepository", "c", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUsageProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UsageProcess.kt\ncom/heytap/health/sleep/disturb/util/UsageProcess\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,175:1\n46#2,4:176\n46#2,4:180\n17#3:184\n19#3:188\n49#3:189\n51#3:193\n46#4:185\n51#4:187\n46#4:190\n51#4:192\n105#5:186\n105#5:191\n*S KotlinDebug\n*F\n+ 1 UsageProcess.kt\ncom/heytap/health/sleep/disturb/util/UsageProcess\n*L\n67#1:176,4\n96#1:180,4\n120#1:184\n120#1:188\n122#1:189\n122#1:193\n120#1:185\n120#1:187\n122#1:190\n122#1:192\n120#1:186\n122#1:191\n*E\n"})
/* loaded from: classes11.dex */
public final class UsageProcess {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("calculate-sleepStat-data").plus(fw8.a.e()));

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final oe6 disturbRepository = new oe6();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/sleep/disturb/util/UsageProcess$a;", "", "<init>", "()V", "Lcom/heytap/health/sleep/disturb/util/UsageProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sleep/disturb/util/UsageProcess;", "", "TAG", "Ljava/lang/String;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.disturb.util.UsageProcess$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UsageProcess a() {
            return b.a.a();
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/sleep/disturb/util/UsageProcess$b;", "", "<init>", "()V", "Lcom/heytap/health/sleep/disturb/util/UsageProcess;", "b", "Lcom/heytap/health/sleep/disturb/util/UsageProcess;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/sleep/disturb/util/UsageProcess;", "sSingle", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        @NotNull
        public static final b a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final UsageProcess sSingle = new UsageProcess();
        public static final int c = 8;

        @NotNull
        public final UsageProcess a() {
            return sSingle;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 UsageProcess.kt\ncom/heytap/health/sleep/disturb/util/UsageProcess\n*L\n1#1,48:1\n68#2,2:49\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public c(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            jd6.c("UsageProcess", "details data:" + exception.getMessage());
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 UsageProcess.kt\ncom/heytap/health/sleep/disturb/util/UsageProcess\n*L\n1#1,48:1\n97#2,2:49\n*E\n"})
    public static final class d extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public d(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            jd6.c("UsageProcess", "calculateStatData:" + exception.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements FlowCollector {
        public static final e<T> i = new e<>();

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            jd6.c("UsageProcess", "stat data collect:" + z);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    public final void d(long startTime, long endTime) {
        Ref.LongRef longRef = new Ref.LongRef();
        wv8 wv8Var = wv8.a;
        longRef.element = wv8Var.o(startTime);
        long jN = wv8Var.n(endTime);
        if (longRef.element >= jN) {
            jd6.c("UsageProcess", "calculate parameter error!");
            return;
        }
        if (!b4e.g()) {
            jd6.c("UsageProcess", "calculate no usage permission");
            return;
        }
        long jC = b4e.c();
        long jQ = hnh.l().q("disturb_data_sync_time");
        jd6.c("UsageProcess", "authorizeTime:" + jC + " ,lastSyncEndTime:" + jQ);
        if (longRef.element < jC) {
            longRef.element = jC;
        }
        if (longRef.element < jQ) {
            longRef.element = jQ;
        }
        long j = longRef.element;
        jd6.c("UsageProcess", "calculate startTime:" + j + " ,:" + wv8Var.x(j, "yyy-MMM-dd HH:mm") + ",endTime:" + jN + " ,:" + wv8Var.x(jN, "yyy-MMM-dd HH:mm"));
        BuildersKt__Builders_commonKt.launch$default(this.mScope, fw8.a.e().plus(new c(CoroutineExceptionHandler.INSTANCE)), null, new UsageProcess$calculate$2(longRef, jN, this, startTime, endTime, null), 2, null);
    }

    public final void e(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mScope, fw8.a.e().plus(new d(CoroutineExceptionHandler.INSTANCE)), null, new UsageProcess$calculateStatData$2(this, startTime, endTime, null), 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d0, code lost:
    
        if (r0.collect(r8, r6) == r7) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(long j, long j2, Continuation<? super Unit> continuation) {
        UsageProcess$calculateStatData2$1 usageProcess$calculateStatData2$1;
        long j3;
        long j4;
        long j5;
        long j6;
        if (continuation instanceof UsageProcess$calculateStatData2$1) {
            usageProcess$calculateStatData2$1 = (UsageProcess$calculateStatData2$1) continuation;
            int i = usageProcess$calculateStatData2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                usageProcess$calculateStatData2$1.label = i - Integer.MIN_VALUE;
            } else {
                usageProcess$calculateStatData2$1 = new UsageProcess$calculateStatData2$1(this, continuation);
            }
        }
        Object objC = usageProcess$calculateStatData2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = usageProcess$calculateStatData2$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            jd6.c("UsageProcess", "calculateStatData");
            wv8 wv8Var = wv8.a;
            long jO = wv8Var.o(j);
            long jN = wv8Var.n(j2);
            if (jO >= jN) {
                jd6.c("UsageProcess", "calculateStatData parameter error!");
                return Unit.INSTANCE;
            }
            if (!b4e.g()) {
                jd6.c("UsageProcess", "calculateStatData no usage permission");
                return Unit.INSTANCE;
            }
            ocd<List<SleepMainData>> ocdVarF = this.disturbRepository.f(jO, jN);
            usageProcess$calculateStatData2$1.J$0 = j;
            usageProcess$calculateStatData2$1.J$1 = j2;
            usageProcess$calculateStatData2$1.J$2 = jO;
            usageProcess$calculateStatData2$1.J$3 = jN;
            usageProcess$calculateStatData2$1.label = 1;
            objC = qeh.c(ocdVarF, usageProcess$calculateStatData2$1);
            if (objC != coroutine_suspended) {
                j3 = j2;
                j4 = jO;
                j5 = j;
                j6 = jN;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
            return Unit.INSTANCE;
        }
        j6 = usageProcess$calculateStatData2$1.J$3;
        j4 = usageProcess$calculateStatData2$1.J$2;
        j3 = usageProcess$calculateStatData2$1.J$1;
        j5 = usageProcess$calculateStatData2$1.J$0;
        ResultKt.throwOnFailure(objC);
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List list = (List) objC;
        final Flow flowAsFlow = FlowKt.asFlow(list);
        final Flow<SleepMainData> flow = new Flow<SleepMainData>() { // from class: com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$filter$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 UsageProcess.kt\ncom/heytap/health/sleep/disturb/util/UsageProcess\n*L\n1#1,49:1\n18#2:50\n19#2:52\n121#3:51\n*E\n"})
            /* renamed from: com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$filter$1$2", f = "UsageProcess.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$filter$1$2$1, reason: invalid class name */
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
                        if (((SleepMainData) obj).getTotalSleepTime() > 0) {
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
            public Object collect(FlowCollector<? super SleepMainData> flowCollector, Continuation continuation2) {
                Object objCollect = flowAsFlow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        Flow flowM6396catch = FlowKt.m6396catch(new Flow<Boolean>() { // from class: com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$map$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 UsageProcess.kt\ncom/heytap/health/sleep/disturb/util/UsageProcess\n*L\n1#1,49:1\n50#2:50\n123#3,9:51\n*E\n"})
            /* renamed from: com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector i;
                public final /* synthetic */ UsageProcess j;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$map$1$2", f = "UsageProcess.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {51, 56, 57, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-UsageProcess$calculateStatData2$3", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-UsageProcess$calculateStatData2$3", "result", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-UsageProcess$calculateStatData2$3", "result", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.heytap.health.sleep.disturb.util.UsageProcess$calculateStatData2$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    boolean Z$0;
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

                public AnonymousClass2(FlowCollector flowCollector, UsageProcess usageProcess) {
                    this.i = flowCollector;
                    this.j = usageProcess;
                }

                /* JADX WARN: Code restructure failed: missing block: B:37:0x01aa, code lost:
                
                    if (r11.emit(r0, r2) == r3) goto L38;
                 */
                /* JADX WARN: Removed duplicated region for block: B:34:0x0174  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    Object obj2;
                    Object obj3;
                    Continuation continuation2;
                    Continuation continuation3;
                    int i;
                    FlowCollector flowCollector2;
                    SleepMainData sleepMainData;
                    int i2;
                    boolean zBooleanValue;
                    int i3;
                    int i4;
                    FlowCollector flowCollector3;
                    FlowCollector flowCollector4;
                    Continuation continuation4;
                    Object obj4;
                    UsageProcess usageProcess;
                    boolean z;
                    Object obj5;
                    Continuation continuation5;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i5 = anonymousClass1.label;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i5 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj6 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = anonymousClass1.label;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj6);
                        flowCollector = this.i;
                        SleepMainData sleepMainData2 = (SleepMainData) obj;
                        UsageProcess usageProcess2 = this.j;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.L$4 = flowCollector;
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$6 = sleepMainData2;
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.I$1 = 0;
                        anonymousClass1.label = 1;
                        Object objG = usageProcess2.g(sleepMainData2, anonymousClass1);
                        if (objG != coroutine_suspended) {
                            obj2 = obj;
                            obj3 = obj2;
                            continuation2 = anonymousClass1;
                            continuation3 = continuation2;
                            i = 0;
                            flowCollector2 = flowCollector;
                            sleepMainData = sleepMainData2;
                            obj6 = objG;
                            i2 = 0;
                        }
                        return coroutine_suspended;
                    }
                    if (i6 == 1) {
                        i2 = anonymousClass1.I$1;
                        i = anonymousClass1.I$0;
                        sleepMainData = (SleepMainData) anonymousClass1.L$6;
                        continuation2 = (Continuation) anonymousClass1.L$5;
                        flowCollector = (FlowCollector) anonymousClass1.L$4;
                        flowCollector2 = (FlowCollector) anonymousClass1.L$3;
                        obj2 = anonymousClass1.L$2;
                        continuation3 = (AnonymousClass1) anonymousClass1.L$1;
                        obj3 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj6);
                    } else {
                        if (i6 == 2) {
                            boolean z2 = anonymousClass1.Z$0;
                            int i7 = anonymousClass1.I$1;
                            int i8 = anonymousClass1.I$0;
                            sleepMainData = (SleepMainData) anonymousClass1.L$6;
                            Continuation continuation6 = (Continuation) anonymousClass1.L$5;
                            FlowCollector flowCollector5 = (FlowCollector) anonymousClass1.L$4;
                            FlowCollector flowCollector6 = (FlowCollector) anonymousClass1.L$3;
                            obj2 = anonymousClass1.L$2;
                            continuation3 = (AnonymousClass1) anonymousClass1.L$1;
                            obj3 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj6);
                            zBooleanValue = z2;
                            i4 = i8;
                            i3 = i7;
                            flowCollector3 = flowCollector5;
                            continuation4 = continuation6;
                            flowCollector4 = flowCollector6;
                            obj4 = obj3;
                            usageProcess = this.j;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(continuation3);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                            anonymousClass1.L$4 = flowCollector3;
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(continuation4);
                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(sleepMainData);
                            anonymousClass1.I$0 = i4;
                            anonymousClass1.I$1 = i3;
                            anonymousClass1.Z$0 = zBooleanValue;
                            anonymousClass1.label = 3;
                            if (usageProcess.g(sleepMainData, anonymousClass1) != coroutine_suspended) {
                                z = zBooleanValue;
                                obj5 = obj2;
                                continuation5 = continuation3;
                                zBooleanValue = z;
                                flowCollector = flowCollector3;
                                flowCollector2 = flowCollector4;
                                obj2 = obj5;
                                continuation3 = continuation5;
                                obj3 = obj4;
                                i = i4;
                                Boolean boolBoxBoolean = Boxing.boxBoolean(zBooleanValue);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(continuation3);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.L$6 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 4;
                            }
                            return coroutine_suspended;
                        }
                        if (i6 != 3) {
                            if (i6 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj6);
                            return Unit.INSTANCE;
                        }
                        z = anonymousClass1.Z$0;
                        i4 = anonymousClass1.I$0;
                        flowCollector3 = (FlowCollector) anonymousClass1.L$4;
                        flowCollector4 = (FlowCollector) anonymousClass1.L$3;
                        obj5 = anonymousClass1.L$2;
                        continuation5 = (AnonymousClass1) anonymousClass1.L$1;
                        obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj6);
                        zBooleanValue = z;
                        flowCollector = flowCollector3;
                        flowCollector2 = flowCollector4;
                        obj2 = obj5;
                        continuation3 = continuation5;
                        obj3 = obj4;
                        i = i4;
                        Boolean boolBoxBoolean2 = Boxing.boxBoolean(zBooleanValue);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(continuation3);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.L$6 = null;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.label = 4;
                    }
                    zBooleanValue = ((Boolean) obj6).booleanValue();
                    if (zBooleanValue) {
                        Boolean boolBoxBoolean22 = Boxing.boxBoolean(zBooleanValue);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(continuation3);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.L$6 = null;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.label = 4;
                    } else {
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(continuation3);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                        anonymousClass1.L$4 = flowCollector;
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(continuation2);
                        anonymousClass1.L$6 = sleepMainData;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.I$1 = i2;
                        anonymousClass1.Z$0 = zBooleanValue;
                        anonymousClass1.label = 2;
                        if (DelayKt.delay(5000L, anonymousClass1) != coroutine_suspended) {
                            int i9 = i;
                            i3 = i2;
                            i4 = i9;
                            flowCollector3 = flowCollector;
                            flowCollector4 = flowCollector2;
                            continuation4 = continuation2;
                            obj4 = obj3;
                            usageProcess = this.j;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(continuation3);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                            anonymousClass1.L$4 = flowCollector3;
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(continuation4);
                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(sleepMainData);
                            anonymousClass1.I$0 = i4;
                            anonymousClass1.I$1 = i3;
                            anonymousClass1.Z$0 = zBooleanValue;
                            anonymousClass1.label = 3;
                            if (usageProcess.g(sleepMainData, anonymousClass1) != coroutine_suspended) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new UsageProcess$calculateStatData2$4(null));
        FlowCollector flowCollector = e.i;
        usageProcess$calculateStatData2$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
        usageProcess$calculateStatData2$1.J$0 = j5;
        usageProcess$calculateStatData2$1.J$1 = j3;
        usageProcess$calculateStatData2$1.J$2 = j4;
        usageProcess$calculateStatData2$1.J$3 = j6;
        usageProcess$calculateStatData2$1.label = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(SleepMainData sleepMainData, Continuation<? super Boolean> continuation) {
        UsageProcess$processDayStatData$1 usageProcess$processDayStatData$1;
        String str;
        long sleepInTime;
        long sleepOutTime;
        long jF;
        long jO;
        SleepMainData sleepMainData2;
        String str2;
        long j;
        String str3;
        if (continuation instanceof UsageProcess$processDayStatData$1) {
            usageProcess$processDayStatData$1 = (UsageProcess$processDayStatData$1) continuation;
            int i = usageProcess$processDayStatData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                usageProcess$processDayStatData$1.label = i - Integer.MIN_VALUE;
            } else {
                usageProcess$processDayStatData$1 = new UsageProcess$processDayStatData$1(this, continuation);
            }
        }
        Object objC = usageProcess$processDayStatData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = usageProcess$processDayStatData$1.label;
        if (i2 == 0) {
            str = "UsageProcess";
            ResultKt.throwOnFailure(objC);
            jd6.c(str, "processDayStatData date:" + sleepMainData.getDate());
            sleepInTime = sleepMainData.getSleepInTime();
            sleepOutTime = sleepMainData.getSleepOutTime();
            wv8 wv8Var = wv8.a;
            jF = wv8Var.f(sleepMainData.getDate());
            jO = wv8Var.o(jF);
            long j2 = (sleepInTime - (sleepInTime % 1800000)) - 10800000;
            if (j2 < jO) {
                j2 = jO;
            }
            ocd<List<DisturbSleep>> ocdVarD = this.disturbRepository.d(j2, sleepOutTime);
            usageProcess$processDayStatData$1.L$0 = sleepMainData;
            usageProcess$processDayStatData$1.J$0 = sleepInTime;
            usageProcess$processDayStatData$1.J$1 = sleepOutTime;
            usageProcess$processDayStatData$1.J$2 = jF;
            usageProcess$processDayStatData$1.J$3 = jO;
            usageProcess$processDayStatData$1.J$4 = j2;
            long j3 = j2;
            usageProcess$processDayStatData$1.label = 1;
            objC = qeh.c(ocdVarD, usageProcess$processDayStatData$1);
            if (objC != coroutine_suspended) {
                sleepMainData2 = sleepMainData;
                str2 = "awaitOnce(...)";
                j = j3;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
            str3 = "awaitOnce(...)";
            str = "UsageProcess";
            Intrinsics.checkNotNullExpressionValue(objC, str3);
            boolean zBooleanValue = ((Boolean) objC).booleanValue();
            jd6.c(str, "save stat data:" + zBooleanValue);
            return Boxing.boxBoolean(zBooleanValue);
        }
        long j4 = usageProcess$processDayStatData$1.J$4;
        jO = usageProcess$processDayStatData$1.J$3;
        jF = usageProcess$processDayStatData$1.J$2;
        sleepOutTime = usageProcess$processDayStatData$1.J$1;
        str = "UsageProcess";
        sleepInTime = usageProcess$processDayStatData$1.J$0;
        SleepMainData sleepMainData3 = (SleepMainData) usageProcess$processDayStatData$1.L$0;
        ResultKt.throwOnFailure(objC);
        sleepMainData2 = sleepMainData3;
        str2 = "awaitOnce(...)";
        j = j4;
        Intrinsics.checkNotNullExpressionValue(objC, str2);
        List list = (List) objC;
        StringBuilder sb = new StringBuilder();
        String str4 = str2;
        sb.append("sleepInTime:");
        sb.append(sleepInTime);
        sb.append(" ,sleepOutTime:");
        sb.append(sleepOutTime);
        sb.append(" ,finalStartTime:");
        sb.append(j);
        jd6.c(str, sb.toString());
        long j5 = j;
        List<DisturbSleepStat> listH = v4o.h(list, j5, sleepOutTime, sleepMainData2.getDate());
        if (!bwa.b(listH, 1)) {
            return Boxing.boxBoolean(false);
        }
        ocd<Boolean> ocdVarH = this.disturbRepository.h(listH);
        usageProcess$processDayStatData$1.L$0 = SpillingKt.nullOutSpilledVariable(sleepMainData2);
        usageProcess$processDayStatData$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
        usageProcess$processDayStatData$1.L$2 = SpillingKt.nullOutSpilledVariable(listH);
        usageProcess$processDayStatData$1.J$0 = sleepInTime;
        usageProcess$processDayStatData$1.J$1 = sleepOutTime;
        usageProcess$processDayStatData$1.J$2 = jF;
        usageProcess$processDayStatData$1.J$3 = jO;
        usageProcess$processDayStatData$1.J$4 = j5;
        usageProcess$processDayStatData$1.label = 2;
        objC = qeh.c(ocdVarH, usageProcess$processDayStatData$1);
        if (objC != coroutine_suspended) {
            str3 = str4;
            Intrinsics.checkNotNullExpressionValue(objC, str3);
            boolean zBooleanValue2 = ((Boolean) objC).booleanValue();
            jd6.c(str, "save stat data:" + zBooleanValue2);
            return Boxing.boxBoolean(zBooleanValue2);
        }
        return coroutine_suspended;
    }
}
