package com.heytap.sports.record.details.cards;

import android.content.Context;
import com.oplus.aiunit.vision.AdvancedPaceData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.PaceAndHeartCard$initData$1$2", f = "PaceAndHeartCard.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class PaceAndHeartCard$initData$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ AdvancedPaceData $result;
    int label;
    final /* synthetic */ PaceAndHeartCard this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.details.cards.PaceAndHeartCard$initData$1$2$1", f = "PaceAndHeartCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.details.cards.PaceAndHeartCard$initData$1$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdvancedPaceData $result;
        int label;
        final /* synthetic */ PaceAndHeartCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PaceAndHeartCard paceAndHeartCard, AdvancedPaceData advancedPaceData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = paceAndHeartCard;
            this.$result = advancedPaceData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PaceAndHeartCard paceAndHeartCard = this.this$0;
            AdvancedPaceData advancedPaceData = this.$result;
            Intrinsics.checkNotNull(advancedPaceData);
            paceAndHeartCard.M(advancedPaceData);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaceAndHeartCard$initData$1$2(PaceAndHeartCard paceAndHeartCard, Context context, AdvancedPaceData advancedPaceData, Continuation<? super PaceAndHeartCard$initData$1$2> continuation) {
        super(2, continuation);
        this.this$0 = paceAndHeartCard;
        this.$context = context;
        this.$result = advancedPaceData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaceAndHeartCard$initData$1$2(this.this$0, this.$context, this.$result, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("PaceAndHeartCard", "calculate call!");
            CoroutineContext coroutineContextB = fw8.a.b("PaceHrCard");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$result, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineContextB, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        f2b.o("PaceAndHeartCard", "update call!");
        this.this$0.h0(this.$context);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaceAndHeartCard$initData$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
