package com.heytap.sports.record.merge.vm;

import com.heytap.databaseengine.model.OneTimeSport;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/databaseengine/model/OneTimeSport;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.merge.vm.SkiMergeViewModel$buildTaskAsync$1", f = "SkiMergeViewModel.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SkiMergeViewModel$buildTaskAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OneTimeSport>, Object> {
    final /* synthetic */ String $id;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SkiMergeViewModel this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<OneTimeSport, Unit> {
        public final /* synthetic */ Continuation<OneTimeSport> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super OneTimeSport> continuation) {
            this.i = continuation;
        }

        public final void a(OneTimeSport oneTimeSport) {
            this.i.resumeWith(Result.m4889constructorimpl(oneTimeSport));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OneTimeSport oneTimeSport) {
            a(oneTimeSport);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkiMergeViewModel$buildTaskAsync$1(SkiMergeViewModel skiMergeViewModel, String str, Continuation<? super SkiMergeViewModel$buildTaskAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = skiMergeViewModel;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkiMergeViewModel$buildTaskAsync$1(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        SkiMergeViewModel skiMergeViewModel = this.this$0;
        String str = this.$id;
        this.L$0 = skiMergeViewModel;
        this.L$1 = str;
        this.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
        skiMergeViewModel.mRepository.b(str, new a(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OneTimeSport> continuation) {
        return ((SkiMergeViewModel$buildTaskAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
