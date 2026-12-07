package com.heytap.sports.record.vo2max;

import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.vo2.para.Output;
import com.oplus.aiunit.vision.bpo;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1", f = "Vo2MaxService.kt", i = {}, l = {388}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nVo2MaxService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vo2MaxService.kt\ncom/heytap/sports/record/vo2max/Vo2MaxService$calSportsVo2Max$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,463:1\n49#2:464\n51#2:468\n46#3:465\n51#3:467\n105#4:466\n*S KotlinDebug\n*F\n+ 1 Vo2MaxService.kt\ncom/heytap/sports/record/vo2max/Vo2MaxService$calSportsVo2Max$1\n*L\n360#1:464\n360#1:468\n360#1:465\n360#1:467\n360#1:466\n*E\n"})
/* loaded from: classes7.dex */
public final class Vo2MaxService$calSportsVo2Max$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $finishCal;
    final /* synthetic */ List<TrackMetadataStat> $list;
    final /* synthetic */ Ref.ObjectRef<String> $newMac;
    final /* synthetic */ Ref.ObjectRef<Long> $newRecordTime;
    final /* synthetic */ Ref.ObjectRef<Float> $newVo2Max;
    int label;
    final /* synthetic */ Vo2MaxService this$0;

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$2", f = "Vo2MaxService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $finishCal;
        final /* synthetic */ Ref.ObjectRef<String> $newMac;
        final /* synthetic */ Ref.ObjectRef<Long> $newRecordTime;
        final /* synthetic */ Ref.ObjectRef<Float> $newVo2Max;
        int label;
        final /* synthetic */ Vo2MaxService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Vo2MaxService vo2MaxService, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<Long> objectRef2, Ref.ObjectRef<Float> objectRef3, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.this$0 = vo2MaxService;
            this.$newMac = objectRef;
            this.$newRecordTime = objectRef2;
            this.$newVo2Max = objectRef3;
            this.$finishCal = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.M(this.$newMac.element, this.$newRecordTime.element, this.$newVo2Max.element);
            Vo2MaxService vo2MaxService = this.this$0;
            Long l = this.$newRecordTime.element;
            long jLongValue = l != null ? l.longValue() : 0L;
            Float f = this.$newVo2Max.element;
            vo2MaxService.Q(jLongValue, f != null ? f.floatValue() : 0.0f);
            this.$finishCal.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(this.this$0, this.$newMac, this.$newRecordTime, this.$newVo2Max, this.$finishCal, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$3", f = "Vo2MaxService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $finishCal;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$finishCal = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            bpo.a.a("Vo2MaxService", "calSportsVo2Max error");
            this.$finishCal.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(this.$finishCal, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Vo2MaxService$calSportsVo2Max$1(List<? extends TrackMetadataStat> list, Vo2MaxService vo2MaxService, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<Long> objectRef2, Ref.ObjectRef<Float> objectRef3, Function0<Unit> function0, Continuation<? super Vo2MaxService$calSportsVo2Max$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = vo2MaxService;
        this.$newMac = objectRef;
        this.$newRecordTime = objectRef2;
        this.$newVo2Max = objectRef3;
        this.$finishCal = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Vo2MaxService$calSportsVo2Max$1(this.$list, this.this$0, this.$newMac, this.$newRecordTime, this.$newVo2Max, this.$finishCal, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Flow flowAsFlow = FlowKt.asFlow(this.$list);
            final Vo2MaxService vo2MaxService = this.this$0;
            final Ref.ObjectRef<String> objectRef = this.$newMac;
            final Ref.ObjectRef<Long> objectRef2 = this.$newRecordTime;
            final Ref.ObjectRef<Float> objectRef3 = this.$newVo2Max;
            Flow flowM6396catch = FlowKt.m6396catch(FlowKt.onCompletion(new Flow<Unit>() { // from class: com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$invokeSuspend$$inlined$map$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Vo2MaxService.kt\ncom/heytap/sports/record/vo2max/Vo2MaxService$calSportsVo2Max$1\n*L\n1#1,49:1\n50#2:50\n361#3,18:51\n*E\n"})
                /* renamed from: com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;
                    public final /* synthetic */ Vo2MaxService j;
                    public final /* synthetic */ Ref.ObjectRef k;
                    public final /* synthetic */ Ref.ObjectRef l;
                    public final /* synthetic */ Ref.ObjectRef m;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$invokeSuspend$$inlined$map$1$2", f = "Vo2MaxService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {51, 66, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-Vo2MaxService$calSportsVo2Max$1$1", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "it", "oneTimeSport", "vo2MaxResult", "result", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-Vo2MaxService$calSportsVo2Max$1$1", "hasVo2Max", "$i$a$-let-Vo2MaxService$calSportsVo2Max$1$1$1", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "Z$0", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.sports.record.vo2max.Vo2MaxService$calSportsVo2Max$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        int I$1;
                        int I$2;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        Object L$7;
                        Object L$8;
                        Object L$9;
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

                    public AnonymousClass2(FlowCollector flowCollector, Vo2MaxService vo2MaxService, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
                        this.i = flowCollector;
                        this.j = vo2MaxService;
                        this.k = objectRef;
                        this.l = objectRef2;
                        this.m = objectRef3;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:43:0x01d3, code lost:
                    
                        if (r4.emit(r0, r2) == r3) goto L44;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x0199  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        Object obj2;
                        Object obj3;
                        FlowCollector flowCollector;
                        Object obj4;
                        Object obj5;
                        int i;
                        TrackMetadataStat trackMetadataStat;
                        int i2;
                        FlowCollector flowCollector2;
                        boolean zG;
                        Object obj6;
                        Vo2MaxUtil vo2MaxUtil;
                        int i3;
                        FlowCollector flowCollector3;
                        Object obj7;
                        Object obj8;
                        Object obj9;
                        Unit unit;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i4 = anonymousClass1.label;
                            if ((i4 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i4 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj10 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i5 = anonymousClass1.label;
                        if (i5 == 0) {
                            ResultKt.throwOnFailure(obj10);
                            FlowCollector flowCollector4 = this.i;
                            TrackMetadataStat trackMetadataStat2 = (TrackMetadataStat) obj;
                            Vo2MaxUtil vo2MaxUtil2 = Vo2MaxUtil.a;
                            String clientDataId = trackMetadataStat2.getClientDataId();
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                            anonymousClass1.L$4 = flowCollector4;
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(trackMetadataStat2);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.I$1 = 0;
                            anonymousClass1.label = 1;
                            Object objH = vo2MaxUtil2.H(clientDataId, anonymousClass1);
                            if (objH != coroutine_suspended) {
                                obj2 = obj;
                                obj3 = obj2;
                                flowCollector = flowCollector4;
                                obj4 = anonymousClass1;
                                obj5 = obj4;
                                i = 0;
                                trackMetadataStat = trackMetadataStat2;
                                obj10 = objH;
                                i2 = 0;
                                flowCollector2 = flowCollector;
                            }
                            return coroutine_suspended;
                        }
                        if (i5 == 1) {
                            int i6 = anonymousClass1.I$1;
                            i = anonymousClass1.I$0;
                            TrackMetadataStat trackMetadataStat3 = (TrackMetadataStat) anonymousClass1.L$6;
                            Object obj11 = (Continuation) anonymousClass1.L$5;
                            FlowCollector flowCollector5 = (FlowCollector) anonymousClass1.L$4;
                            flowCollector = (FlowCollector) anonymousClass1.L$3;
                            obj2 = anonymousClass1.L$2;
                            obj5 = (AnonymousClass1) anonymousClass1.L$1;
                            obj3 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj10);
                            i2 = i6;
                            flowCollector2 = flowCollector5;
                            obj4 = obj11;
                            trackMetadataStat = trackMetadataStat3;
                        } else {
                            if (i5 != 2) {
                                if (i5 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj10);
                                return Unit.INSTANCE;
                            }
                            i3 = anonymousClass1.I$0;
                            flowCollector2 = (FlowCollector) anonymousClass1.L$4;
                            flowCollector3 = (FlowCollector) anonymousClass1.L$3;
                            obj7 = anonymousClass1.L$2;
                            obj8 = (AnonymousClass1) anonymousClass1.L$1;
                            obj9 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj10);
                            flowCollector = flowCollector3;
                            obj2 = obj7;
                            obj5 = obj8;
                            obj3 = obj9;
                            i = i3;
                            unit = Unit.INSTANCE;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.L$8 = null;
                            anonymousClass1.L$9 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 3;
                        }
                        OneTimeSport oneTimeSport = (OneTimeSport) obj10;
                        if (oneTimeSport == null || (zG = this.j.G(oneTimeSport))) {
                            unit = Unit.INSTANCE;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.L$8 = null;
                            anonymousClass1.L$9 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 3;
                        } else {
                            Vo2MaxService vo2MaxService = this.j;
                            Output outputZ = vo2MaxService.z(oneTimeSport, vo2MaxService.mChecksumStr);
                            if (outputZ != null) {
                                String checksumStr = outputZ.checksumStr;
                                TrackMetadataStat trackMetadataStat4 = trackMetadataStat;
                                if (checksumStr != null) {
                                    Intrinsics.checkNotNullExpressionValue(checksumStr, "checksumStr");
                                    if (checksumStr.length() > 0) {
                                        Vo2MaxService vo2MaxService2 = this.j;
                                        obj6 = obj4;
                                        String checksumStr2 = outputZ.checksumStr;
                                        Intrinsics.checkNotNullExpressionValue(checksumStr2, "checksumStr");
                                        vo2MaxService2.mChecksumStr = checksumStr2;
                                        this.k.element = (T) oneTimeSport.getDeviceUniqueId();
                                        this.l.element = (T) Boxing.boxLong(oneTimeSport.getEndTimestamp());
                                        this.m.element = (T) Boxing.boxFloat(outputZ.vo2max);
                                    }
                                    bpo.a.b("Vo2MaxService", "save vo2maxExtra");
                                    vo2MaxUtil = Vo2MaxUtil.a;
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.L$4 = flowCollector2;
                                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj6);
                                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(trackMetadataStat4);
                                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(oneTimeSport);
                                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(outputZ);
                                    anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(outputZ);
                                    anonymousClass1.I$0 = i;
                                    anonymousClass1.I$1 = i2;
                                    anonymousClass1.Z$0 = zG;
                                    anonymousClass1.I$2 = 0;
                                    anonymousClass1.label = 2;
                                    if (vo2MaxUtil.M(outputZ, oneTimeSport, anonymousClass1) != coroutine_suspended) {
                                        i3 = i;
                                        flowCollector3 = flowCollector;
                                        obj7 = obj2;
                                        obj8 = obj5;
                                        obj9 = obj3;
                                        flowCollector = flowCollector3;
                                        obj2 = obj7;
                                        obj5 = obj8;
                                        obj3 = obj9;
                                        i = i3;
                                    }
                                    return coroutine_suspended;
                                }
                                obj6 = obj4;
                                bpo.a.b("Vo2MaxService", "save vo2maxExtra");
                                vo2MaxUtil = Vo2MaxUtil.a;
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.L$4 = flowCollector2;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(obj6);
                                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(trackMetadataStat4);
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(oneTimeSport);
                                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(outputZ);
                                anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(outputZ);
                                anonymousClass1.I$0 = i;
                                anonymousClass1.I$1 = i2;
                                anonymousClass1.Z$0 = zG;
                                anonymousClass1.I$2 = 0;
                                anonymousClass1.label = 2;
                                if (vo2MaxUtil.M(outputZ, oneTimeSport, anonymousClass1) != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            unit = Unit.INSTANCE;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(obj5);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.L$8 = null;
                            anonymousClass1.L$9 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 3;
                        }
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                    Object objCollect = flowAsFlow.collect(new AnonymousClass2(flowCollector, vo2MaxService, objectRef, objectRef2, objectRef3), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, new AnonymousClass2(this.this$0, this.$newMac, this.$newRecordTime, this.$newVo2Max, this.$finishCal, null)), new AnonymousClass3(this.$finishCal, null));
            this.label = 1;
            if (FlowKt.collect(flowM6396catch, this) == coroutine_suspended) {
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
        return ((Vo2MaxService$calSportsVo2Max$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
