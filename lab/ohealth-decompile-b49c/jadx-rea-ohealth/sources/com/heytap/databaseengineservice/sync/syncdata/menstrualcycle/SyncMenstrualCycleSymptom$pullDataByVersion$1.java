package com.heytap.databaseengineservice.sync.syncdata.menstrualcycle;

import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.z12;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1", f = "SyncMenstrualCycleSymptom.kt", i = {0, 0, 0, 1}, l = {79, 123}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-SyncMenstrualCycleSymptom$pullDataByVersion$1$1", "$this$launch"}, s = {"L$0", "L$4", "I$0", "L$0"})
@SourceDebugExtension({"SMAP\nSyncMenstrualCycleSymptom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncMenstrualCycleSymptom.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycleSymptom$pullDataByVersion$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,291:1\n49#2:292\n51#2:296\n46#3:293\n51#3:295\n105#4:294\n*S KotlinDebug\n*F\n+ 1 SyncMenstrualCycleSymptom.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycleSymptom$pullDataByVersion$1\n*L\n101#1:292\n101#1:296\n101#1:293\n101#1:295\n101#1:294\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncMenstrualCycleSymptom$pullDataByVersion$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Long> $cloudVersion;
    final /* synthetic */ Ref.IntRef $hasMore;
    final /* synthetic */ Ref.LongRef $modifiedTime;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ SyncMenstrualCycleSymptom this$0;

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$4", f = "SyncMenstrualCycleSymptom.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends Unit>>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends Unit>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Result<Unit>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            wm4.b("SyncMenstrualCycleSymptom", "query data by version error");
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Result<Unit>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass4(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$5", f = "SyncMenstrualCycleSymptom.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends Unit>>, Throwable, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SyncMenstrualCycleSymptom this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(SyncMenstrualCycleSymptom syncMenstrualCycleSymptom, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.this$0 = syncMenstrualCycleSymptom;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends Unit>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Result<Unit>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.this$0.b;
            Intrinsics.checkNotNullExpressionValue(str, "access$getSsoid$p$s1586687981(...)");
            MenstrualCycleDeleteHelper.c(str);
            this.this$0.x();
            z12.e(this.this$0.a, 21);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Result<Unit>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass5(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncMenstrualCycleSymptom$pullDataByVersion$1(Ref.IntRef intRef, SyncMenstrualCycleSymptom syncMenstrualCycleSymptom, List<Long> list, Ref.LongRef longRef, Continuation<? super SyncMenstrualCycleSymptom$pullDataByVersion$1> continuation) {
        super(2, continuation);
        this.$hasMore = intRef;
        this.this$0 = syncMenstrualCycleSymptom;
        this.$cloudVersion = list;
        this.$modifiedTime = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncMenstrualCycleSymptom$pullDataByVersion$1 syncMenstrualCycleSymptom$pullDataByVersion$1 = new SyncMenstrualCycleSymptom$pullDataByVersion$1(this.$hasMore, this.this$0, this.$cloudVersion, this.$modifiedTime, continuation);
        syncMenstrualCycleSymptom$pullDataByVersion$1.L$0 = obj;
        return syncMenstrualCycleSymptom$pullDataByVersion$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01af, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.collect(r14, r13) == r1) goto L53;
     */
    /* JADX WARN: Path cross not found for [B:21:0x006d, B:42:0x00f7], limit reached: 55 */
    /* JADX WARN: Path cross not found for [B:42:0x00f7, B:21:0x006d], limit reached: 55 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:10:0x0033, B:19:0x0063, B:21:0x006d, B:23:0x0073, B:25:0x007c, B:27:0x0084, B:29:0x008a, B:31:0x00a6, B:33:0x00b0, B:35:0x00c1, B:37:0x00c7, B:39:0x00e3, B:41:0x00e9, B:43:0x0100, B:16:0x0045, B:42:0x00f7), top: B:56:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0063). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Ref.LongRef longRef;
        Ref.IntRef intRef;
        List<Long> list;
        Throwable thM4892exceptionOrNullimpl;
        VersionListRspBodyNewModify versionListRspBodyNewModify;
        Object objBoxBoolean;
        List<Long> modifiedTimestampList;
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SyncMenstrualCycleSymptom syncMenstrualCycleSymptom = this.this$0;
            longRef = this.$modifiedTime;
            intRef = this.$hasMore;
            list = this.$cloudVersion;
            Result.Companion companion = Result.INSTANCE;
            long j = longRef.element;
            this.L$0 = coroutineScope;
            this.L$1 = longRef;
            this.L$2 = intRef;
            this.L$3 = list;
            this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.I$0 = 0;
            this.label = 1;
            obj = syncMenstrualCycleSymptom.M(j, this);
            if (obj == coroutine_suspended) {
            }
            DBBaseResponse dBBaseResponse = (DBBaseResponse) obj;
            versionListRspBodyNewModify = (VersionListRspBodyNewModify) dBBaseResponse.getBody();
            if (versionListRspBodyNewModify == null) {
            }
            wm4.b("SyncMenstrualCycleSymptom", "query version list is null or empty");
            intRef.element = 0;
            objBoxBoolean = Unit.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(objBoxBoolean);
            Ref.IntRef intRef2 = this.$hasMore;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            if (this.$hasMore.element <= 0) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        list = (List) this.L$3;
        intRef = (Ref.IntRef) this.L$2;
        longRef = (Ref.LongRef) this.L$1;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        DBBaseResponse dBBaseResponse2 = (DBBaseResponse) obj;
        versionListRspBodyNewModify = (VersionListRspBodyNewModify) dBBaseResponse2.getBody();
        if (versionListRspBodyNewModify == null && (modifiedTimestampList = versionListRspBodyNewModify.getModifiedTimestampList()) != null && (!modifiedTimestampList.isEmpty())) {
            VersionListRspBodyNewModify versionListRspBodyNewModify2 = (VersionListRspBodyNewModify) dBBaseResponse2.getBody();
            wm4.c("SyncMenstrualCycleSymptom", "rsp versionList: " + (versionListRspBodyNewModify2 != null ? versionListRspBodyNewModify2.getModifiedTimestampList() : null));
            VersionListRspBodyNewModify versionListRspBodyNewModify3 = (VersionListRspBodyNewModify) dBBaseResponse2.getBody();
            Integer numBoxInt = versionListRspBodyNewModify3 != null ? Boxing.boxInt(versionListRspBodyNewModify3.getHasMore()) : null;
            Intrinsics.checkNotNull(numBoxInt);
            intRef.element = numBoxInt.intValue();
            VersionListRspBodyNewModify versionListRspBodyNewModify4 = (VersionListRspBodyNewModify) dBBaseResponse2.getBody();
            List<Long> modifiedTimestampList2 = versionListRspBodyNewModify4 != null ? versionListRspBodyNewModify4.getModifiedTimestampList() : null;
            Intrinsics.checkNotNull(modifiedTimestampList2);
            Object objMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Object>) modifiedTimestampList2);
            Intrinsics.checkNotNull(objMaxOrNull);
            longRef.element = ((Number) objMaxOrNull).longValue();
            VersionListRspBodyNewModify versionListRspBodyNewModify5 = (VersionListRspBodyNewModify) dBBaseResponse2.getBody();
            List<Long> modifiedTimestampList3 = versionListRspBodyNewModify5 != null ? versionListRspBodyNewModify5.getModifiedTimestampList() : null;
            Intrinsics.checkNotNull(modifiedTimestampList3);
            objBoxBoolean = Boxing.boxBoolean(list.addAll(modifiedTimestampList3));
        } else {
            wm4.b("SyncMenstrualCycleSymptom", "query version list is null or empty");
            intRef.element = 0;
            objBoxBoolean = Unit.INSTANCE;
        }
        objM4889constructorimpl = Result.m4889constructorimpl(objBoxBoolean);
        Ref.IntRef intRef22 = this.$hasMore;
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.d("SyncMenstrualCycleSymptom", "query version error:" + thM4892exceptionOrNullimpl.getMessage());
            intRef22.element = 0;
        }
        if (this.$hasMore.element <= 0) {
            SyncMenstrualCycleSymptom syncMenstrualCycleSymptom2 = this.this$0;
            syncMenstrualCycleSymptom2.l(this.$cloudVersion, syncMenstrualCycleSymptom2.sVersions);
            n2m.b(this.this$0.m(), this.this$0.sVersions, this.this$0.b);
            wm4.c("SyncMenstrualCycleSymptom", "unSync versionList: " + this.this$0.sVersions);
            wm4.c("SyncMenstrualCycleSymptom", "query data by version start!");
            final Flow flowAsFlow = FlowKt.asFlow(this.this$0.sVersions);
            final SyncMenstrualCycleSymptom syncMenstrualCycleSymptom3 = this.this$0;
            Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.m6396catch(new Flow<Result<? extends Unit>>() { // from class: com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$invokeSuspend$$inlined$map$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 SyncMenstrualCycleSymptom.kt\ncom/heytap/databaseengineservice/sync/syncdata/menstrualcycle/SyncMenstrualCycleSymptom$pullDataByVersion$1\n*L\n1#1,49:1\n50#2:50\n102#3,10:51\n*E\n"})
                /* renamed from: com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;
                    public final /* synthetic */ CoroutineScope j;
                    public final /* synthetic */ SyncMenstrualCycleSymptom k;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$invokeSuspend$$inlined$map$1$2", f = "SyncMenstrualCycleSymptom.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {52, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "version", "$this$invokeSuspend_u24lambda_u245_u24lambda_u243", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-SyncMenstrualCycleSymptom$pullDataByVersion$1$3", "$i$a$-runCatching-SyncMenstrualCycleSymptom$pullDataByVersion$1$3$1", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.databaseengineservice.sync.syncdata.menstrualcycle.SyncMenstrualCycleSymptom$pullDataByVersion$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                    public AnonymousClass2(FlowCollector flowCollector, CoroutineScope coroutineScope, SyncMenstrualCycleSymptom syncMenstrualCycleSymptom) {
                        this.i = flowCollector;
                        this.j = coroutineScope;
                        this.k = syncMenstrualCycleSymptom;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:36:0x0169, code lost:
                    
                        if (r6.emit(r13, r0) != r1) goto L38;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x0124  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        Long l;
                        FlowCollector flowCollector;
                        FlowCollector flowCollector2;
                        AnonymousClass1 anonymousClass12;
                        int i;
                        Object obj2;
                        Object objO;
                        FlowCollector flowCollector3;
                        FlowCollector flowCollector4;
                        AnonymousClass1 anonymousClass13;
                        Object objM4889constructorimpl;
                        Throwable thM4892exceptionOrNullimpl;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i2 = anonymousClass1.label;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj3 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i3 = anonymousClass1.label;
                        if (i3 == 0) {
                            ResultKt.throwOnFailure(obj3);
                            FlowCollector flowCollector5 = this.i;
                            l = (Long) obj;
                            CoroutineScope coroutineScope = this.j;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                SyncMenstrualCycleSymptom syncMenstrualCycleSymptom = this.k;
                                Intrinsics.checkNotNull(l);
                                long jLongValue = l.longValue();
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector5);
                                anonymousClass1.L$4 = flowCollector5;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$6 = l;
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.I$1 = 0;
                                anonymousClass1.I$2 = 0;
                                anonymousClass1.label = 1;
                                objO = syncMenstrualCycleSymptom.O(jLongValue, anonymousClass1);
                            } catch (Throwable th) {
                                th = th;
                                flowCollector = flowCollector5;
                                flowCollector2 = flowCollector;
                                anonymousClass12 = anonymousClass1;
                                i = 0;
                                obj2 = obj;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                anonymousClass13 = anonymousClass12;
                                flowCollector4 = flowCollector2;
                                flowCollector3 = flowCollector;
                                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (thM4892exceptionOrNullimpl != null) {
                                }
                                Result resultM4888boximpl = Result.m4888boximpl(objM4889constructorimpl);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass13);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.L$6 = null;
                                anonymousClass1.L$7 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 2;
                            }
                            if (objO != coroutine_suspended) {
                                flowCollector3 = flowCollector5;
                                flowCollector4 = flowCollector3;
                                anonymousClass13 = anonymousClass1;
                                i = 0;
                                obj2 = obj;
                                this.k.R((List) ((DBBaseResponse) objO).getBody());
                                wm4.c("SyncMenstrualCycleSymptom", "query data by version:" + l);
                                this.k.sVersions.remove(l);
                                n2m.b(this.k.m(), this.k.sVersions, this.k.b);
                                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (thM4892exceptionOrNullimpl != null) {
                                }
                                Result resultM4888boximpl2 = Result.m4888boximpl(objM4889constructorimpl);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass13);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.L$6 = null;
                                anonymousClass1.L$7 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 2;
                            }
                            return coroutine_suspended;
                        }
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj3);
                            return Unit.INSTANCE;
                        }
                        int i4 = anonymousClass1.I$0;
                        l = (Long) anonymousClass1.L$6;
                        flowCollector = (FlowCollector) anonymousClass1.L$4;
                        flowCollector2 = (FlowCollector) anonymousClass1.L$3;
                        obj2 = anonymousClass1.L$2;
                        anonymousClass12 = (AnonymousClass1) anonymousClass1.L$1;
                        Object obj4 = anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj3);
                            i = i4;
                            obj = obj4;
                            anonymousClass13 = anonymousClass12;
                            flowCollector4 = flowCollector2;
                            flowCollector3 = flowCollector;
                            objO = obj3;
                            try {
                                this.k.R((List) ((DBBaseResponse) objO).getBody());
                                wm4.c("SyncMenstrualCycleSymptom", "query data by version:" + l);
                                this.k.sVersions.remove(l);
                                n2m.b(this.k.m(), this.k.sVersions, this.k.b);
                                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                th = th2;
                                flowCollector = flowCollector3;
                                flowCollector2 = flowCollector4;
                                anonymousClass12 = anonymousClass13;
                                Result.Companion companion22 = Result.INSTANCE;
                                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                anonymousClass13 = anonymousClass12;
                                flowCollector4 = flowCollector2;
                                flowCollector3 = flowCollector;
                                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (thM4892exceptionOrNullimpl != null) {
                                }
                                Result resultM4888boximpl22 = Result.m4888boximpl(objM4889constructorimpl);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass13);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.L$6 = null;
                                anonymousClass1.L$7 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i = i4;
                            obj = obj4;
                            Result.Companion companion222 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                            anonymousClass13 = anonymousClass12;
                            flowCollector4 = flowCollector2;
                            flowCollector3 = flowCollector;
                            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                            if (thM4892exceptionOrNullimpl != null) {
                            }
                            Result resultM4888boximpl222 = Result.m4888boximpl(objM4889constructorimpl);
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass13);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 2;
                        }
                        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl != null) {
                            wm4.d("SyncMenstrualCycleSymptom", "query data by version error:" + thM4892exceptionOrNullimpl.getMessage());
                        }
                        Result resultM4888boximpl2222 = Result.m4888boximpl(objM4889constructorimpl);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass13);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.L$6 = null;
                        anonymousClass1.L$7 = null;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.label = 2;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Result<? extends Unit>> flowCollector, Continuation continuation) {
                    Object objCollect = flowAsFlow.collect(new AnonymousClass2(flowCollector, coroutineScope, syncMenstrualCycleSymptom3), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, new AnonymousClass4(null)), new AnonymousClass5(this.this$0, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 2;
        } else {
            SyncMenstrualCycleSymptom syncMenstrualCycleSymptom4 = this.this$0;
            longRef = this.$modifiedTime;
            intRef = this.$hasMore;
            list = this.$cloudVersion;
            Result.Companion companion3 = Result.INSTANCE;
            long j2 = longRef.element;
            this.L$0 = coroutineScope;
            this.L$1 = longRef;
            this.L$2 = intRef;
            this.L$3 = list;
            this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.I$0 = 0;
            this.label = 1;
            obj = syncMenstrualCycleSymptom4.M(j2, this);
            if (obj == coroutine_suspended) {
            }
            DBBaseResponse dBBaseResponse22 = (DBBaseResponse) obj;
            versionListRspBodyNewModify = (VersionListRspBodyNewModify) dBBaseResponse22.getBody();
            if (versionListRspBodyNewModify == null) {
            }
            wm4.b("SyncMenstrualCycleSymptom", "query version list is null or empty");
            intRef.element = 0;
            objBoxBoolean = Unit.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(objBoxBoolean);
            Ref.IntRef intRef222 = this.$hasMore;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            if (this.$hasMore.element <= 0) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncMenstrualCycleSymptom$pullDataByVersion$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
