package com.heytap.health.cardiovascular.service;

import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.cardiovascular.R$layout;
import com.heytap.health.cardiovascular.service.CardiovascularServiceImpl$checkCardioPrepareDialog$1;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.xug;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.service.CardiovascularServiceImpl$checkCardioPrepareDialog$1", f = "CardiovascularServiceImpl.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CardiovascularServiceImpl$checkCardioPrepareDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $clickBlock;
    final /* synthetic */ int $contentId;
    final /* synthetic */ int $positiveStrId;
    final /* synthetic */ int $titleId;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cardiovascular.service.CardiovascularServiceImpl$checkCardioPrepareDialog$1$1", f = "CardiovascularServiceImpl.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.cardiovascular.service.CardiovascularServiceImpl$checkCardioPrepareDialog$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $clickBlock;
        final /* synthetic */ int $contentId;
        final /* synthetic */ int $positiveStrId;
        final /* synthetic */ int $titleId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(int i, int i2, int i3, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$titleId = i;
            this.$contentId = i2;
            this.$positiveStrId = i3;
            this.$clickBlock = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(int i, int i2, int i3, Function1 function1) {
            if (xug.a.f(i, i2, i3, R$layout.health_cardiovascular_dialog_remind, true, function1)) {
                CardiovascularUtil.a.o(0L);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$titleId, this.$contentId, this.$positiveStrId, this.$clickBlock, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CardiovascularUtil cardiovascularUtil = CardiovascularUtil.a;
                this.label = 1;
                obj = cardiovascularUtil.g(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                CardiovascularUtil.a.n(true);
            } else {
                final int i2 = this.$titleId;
                final int i3 = this.$contentId;
                final int i4 = this.$positiveStrId;
                final Function1<Boolean, Unit> function1 = this.$clickBlock;
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.heytap.health.cardiovascular.service.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        CardiovascularServiceImpl$checkCardioPrepareDialog$1.AnonymousClass1.invokeSuspend$lambda$1(i2, i3, i4, function1);
                    }
                }, 500L);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardiovascularServiceImpl$checkCardioPrepareDialog$1(int i, int i2, int i3, Function1<? super Boolean, Unit> function1, Continuation<? super CardiovascularServiceImpl$checkCardioPrepareDialog$1> continuation) {
        super(2, continuation);
        this.$titleId = i;
        this.$contentId = i2;
        this.$positiveStrId = i3;
        this.$clickBlock = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardiovascularServiceImpl$checkCardioPrepareDialog$1(this.$titleId, this.$contentId, this.$positiveStrId, this.$clickBlock, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$titleId, this.$contentId, this.$positiveStrId, this.$clickBlock, null);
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
        return ((CardiovascularServiceImpl$checkCardioPrepareDialog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
