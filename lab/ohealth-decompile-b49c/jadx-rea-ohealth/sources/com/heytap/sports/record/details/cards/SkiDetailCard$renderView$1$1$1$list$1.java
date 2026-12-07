package com.heytap.sports.record.details.cards;

import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.sports.record.details.cards.SkiDetailCard;
import java.util.List;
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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/heytap/sports/record/details/cards/SkiDetailCard$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.sports.record.details.cards.SkiDetailCard$renderView$1$1$1$list$1", f = "SkiDetailCard.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SkiDetailCard$renderView$1$1$1$list$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SkiDetailCard.b>>, Object> {
    final /* synthetic */ SportMetaData $metaData;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SkiDetailCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkiDetailCard$renderView$1$1$1$list$1(SkiDetailCard skiDetailCard, SportMetaData sportMetaData, Continuation<? super SkiDetailCard$renderView$1$1$1$list$1> continuation) {
        super(2, continuation);
        this.this$0 = skiDetailCard;
        this.$metaData = sportMetaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkiDetailCard$renderView$1$1$1$list$1(this.this$0, this.$metaData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends SkiDetailCard.b>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<SkiDetailCard.b>>) continuation);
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
        SkiDetailCard skiDetailCard = this.this$0;
        SportMetaData sportMetaData = this.$metaData;
        this.L$0 = skiDetailCard;
        this.L$1 = sportMetaData;
        this.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
        Result.Companion companion = Result.INSTANCE;
        safeContinuation.resumeWith(Result.m4889constructorimpl(skiDetailCard.R(sportMetaData)));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<SkiDetailCard.b>> continuation) {
        return ((SkiDetailCard$renderView$1$1$1$list$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
