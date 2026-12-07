package com.heytap.sports.record.merge.vm;

import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sports.record.merge.RecordMergeUtils;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.merge.vm.SkiMergeViewModel$merger$1", f = "SkiMergeViewModel.kt", i = {0, 0, 0}, l = {89}, m = "invokeSuspend", n = {"$this$launch", "taskList", "oneTimeSportList"}, s = {"L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nSkiMergeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel$merger$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1869#2,2:164\n*S KotlinDebug\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel$merger$1\n*L\n81#1:164,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SkiMergeViewModel$merger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TrackMetadataStat> $list;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SkiMergeViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.merge.vm.SkiMergeViewModel$merger$1$2", f = "SkiMergeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSkiMergeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel$merger$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1869#2,2:164\n*S KotlinDebug\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel$merger$1$2\n*L\n90#1:164,2\n*E\n"})
    /* renamed from: com.heytap.sports.record.merge.vm.SkiMergeViewModel$merger$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<OneTimeSport> $oneTimeSportList;
        final /* synthetic */ List<Deferred<OneTimeSport>> $taskList;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<Deferred<OneTimeSport>> list, List<OneTimeSport> list2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$taskList = list;
            this.$oneTimeSportList = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$taskList, this.$oneTimeSportList, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Deferred<OneTimeSport>> list = this.$taskList;
            List<OneTimeSport> list2 = this.$oneTimeSportList;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SkiMergeViewModel$merger$1$2$1$1((Deferred) it.next(), list2, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SkiMergeViewModel$merger$1(List<? extends TrackMetadataStat> list, SkiMergeViewModel skiMergeViewModel, Continuation<? super SkiMergeViewModel$merger$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = skiMergeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SkiMergeViewModel$merger$1 skiMergeViewModel$merger$1 = new SkiMergeViewModel$merger$1(this.$list, this.this$0, continuation);
        skiMergeViewModel$merger$1.L$0 = obj;
        return skiMergeViewModel$merger$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<OneTimeSport> list;
        AnonymousClass2 anonymousClass2;
        String clientDataId;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (RecordMergeUtils.a.a(this.$list)) {
                ArrayList arrayList = new ArrayList();
                List<TrackMetadataStat> list2 = this.$list;
                SkiMergeViewModel skiMergeViewModel = this.this$0;
                for (TrackMetadataStat trackMetadataStat : list2) {
                    if (trackMetadataStat != null && (clientDataId = trackMetadataStat.getClientDataId()) != null) {
                        arrayList.add(skiMergeViewModel.v(coroutineScope, clientDataId));
                    }
                }
                f2b.o("SkiMergeViewModel", "start task");
                ArrayList arrayList2 = new ArrayList();
                try {
                    anonymousClass2 = new AnonymousClass2(arrayList, arrayList2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                    this.L$2 = arrayList2;
                    this.label = 1;
                } catch (Exception e) {
                    e = e;
                    list = arrayList2;
                    f2b.c("SkiMergeViewModel", "withTimeout 5000 exception:" + e.getMessage());
                    f2b.o("SkiMergeViewModel", "withTimeout 5000 exception");
                    f2b.o("SkiMergeViewModel", "end task:" + list.size());
                    if (list.isEmpty()) {
                    }
                    return Unit.INSTANCE;
                }
                if (TimeoutKt.withTimeout(5000L, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = arrayList2;
                f2b.o("SkiMergeViewModel", "end task:" + list.size());
                if (list.isEmpty()) {
                }
            } else {
                this.this$0.mMergeData.postValue(Boxing.boxInt(1));
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$2;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                f2b.c("SkiMergeViewModel", "withTimeout 5000 exception:" + e.getMessage());
                f2b.o("SkiMergeViewModel", "withTimeout 5000 exception");
                f2b.o("SkiMergeViewModel", "end task:" + list.size());
                if (list.isEmpty()) {
                }
                return Unit.INSTANCE;
            }
            f2b.o("SkiMergeViewModel", "end task:" + list.size());
            if (list.isEmpty()) {
                OneTimeSport oneTimeSportE = RecordMergeUtils.a.e(list);
                SkiMergeViewModel skiMergeViewModel2 = this.this$0;
                if (oneTimeSportE == null) {
                    f2b.o("SkiMergeViewModel", "merge failure! merge result null");
                    skiMergeViewModel2.mMergeData.postValue(Boxing.boxInt(-1));
                } else {
                    f2b.o("SkiMergeViewModel", "merge success!");
                    f2b.c("SkiMergeViewModel", "merge result:" + oneTimeSportE);
                    skiMergeViewModel2.mMergeOneTimeSport = oneTimeSportE;
                    skiMergeViewModel2.mMergeData.postValue(Boxing.boxInt(0));
                }
            } else {
                f2b.o("SkiMergeViewModel", "merge failure! list empty");
                this.this$0.mMergeData.postValue(Boxing.boxInt(-1));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SkiMergeViewModel$merger$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
