package com.heytap.sports.fatmax;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxTrendViewModel$ensureInitialized$1", f = "FatMaxTrendViewModel.kt", i = {1, 1}, l = {44, 50}, m = "invokeSuspend", n = {"latestDate", "anchor"}, s = {"L$0", "L$1"})
/* loaded from: classes7.dex */
public final class FatMaxTrendViewModel$ensureInitialized$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FatMaxTrendViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxTrendViewModel$ensureInitialized$1$1", f = "FatMaxTrendViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.fatmax.FatMaxTrendViewModel$ensureInitialized$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDate $anchor;
        int label;
        final /* synthetic */ FatMaxTrendViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FatMaxTrendViewModel fatMaxTrendViewModel, LocalDate localDate, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fatMaxTrendViewModel;
            this.$anchor = localDate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$anchor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0._anchorDate.getValue() != 0 && !Intrinsics.areEqual(this.this$0._anchorDate.getValue(), this.$anchor)) {
                return Unit.INSTANCE;
            }
            this.this$0._anchorDate.setValue(this.$anchor);
            this.this$0.D(this.$anchor);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxTrendViewModel$ensureInitialized$1(FatMaxTrendViewModel fatMaxTrendViewModel, Continuation<? super FatMaxTrendViewModel$ensureInitialized$1> continuation) {
        super(2, continuation);
        this.this$0 = fatMaxTrendViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FatMaxTrendViewModel$ensureInitialized$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r4, r7) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FatMaxRepository fatMaxRepository = this.this$0.repository;
            this.label = 1;
            obj = fatMaxRepository.m(this);
            if (obj != coroutine_suspended) {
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
        ResultKt.throwOnFailure(obj);
        LocalDate localDateNow = (LocalDate) obj;
        if (localDateNow == null) {
            localDateNow = LocalDate.now();
        }
        FatMaxTrendViewModel fatMaxTrendViewModel = this.this$0;
        Intrinsics.checkNotNull(localDateNow);
        LocalDate localDateX = fatMaxTrendViewModel.x(fatMaxTrendViewModel.w(localDateNow));
        if (!this.this$0.hasInitializedAnchor.compareAndSet(false, true)) {
            return Unit.INSTANCE;
        }
        f2b.o("FatMaxTrendViewModel", "ensureInitialized latest=" + localDateNow + " anchor=" + localDateX + " page=" + this.this$0.getPage());
        CoroutineContext coroutineContextC = fw8.a.c("FatMaxTrend");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, localDateX, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(localDateNow);
        this.L$1 = SpillingKt.nullOutSpilledVariable(localDateX);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FatMaxTrendViewModel$ensureInitialized$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
