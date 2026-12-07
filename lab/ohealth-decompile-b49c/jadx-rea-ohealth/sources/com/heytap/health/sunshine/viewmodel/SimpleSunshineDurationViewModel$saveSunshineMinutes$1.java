package com.heytap.health.sunshine.viewmodel;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$saveSunshineMinutes$1", f = "SimpleSunshineDurationViewModel.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SimpleSunshineDurationViewModel$saveSunshineMinutes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $minutes;
    final /* synthetic */ String $traceId;
    int label;
    final /* synthetic */ SimpleSunshineDurationViewModel this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$saveSunshineMinutes$1$1", f = "SimpleSunshineDurationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$saveSunshineMinutes$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $minutes;
        final /* synthetic */ String $traceId;
        int label;
        final /* synthetic */ SimpleSunshineDurationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SimpleSunshineDurationViewModel simpleSunshineDurationViewModel, int i, String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = simpleSunshineDurationViewModel;
            this.$minutes = i;
            this.$traceId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$minutes, this.$traceId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.z(this.$minutes, this.$traceId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleSunshineDurationViewModel$saveSunshineMinutes$1(SimpleSunshineDurationViewModel simpleSunshineDurationViewModel, int i, String str, Continuation<? super SimpleSunshineDurationViewModel$saveSunshineMinutes$1> continuation) {
        super(2, continuation);
        this.this$0 = simpleSunshineDurationViewModel;
        this.$minutes = i;
        this.$traceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleSunshineDurationViewModel$saveSunshineMinutes$1(this.this$0, this.$minutes, this.$traceId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SimpleSunshineDurationViewModel simpleSunshineDurationViewModel = this.this$0;
            int i2 = this.$minutes;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(simpleSunshineDurationViewModel, i2, this.$traceId, null);
            this.label = 1;
            if (simpleSunshineDurationViewModel.A(i2, anonymousClass1, this) == coroutine_suspended) {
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
        return ((SimpleSunshineDurationViewModel$saveSunshineMinutes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
