package com.heytap.health.main.card;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.main.card.MenstrualPeriodCard$fetchData$1", f = "MenstrualPeriodCard.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"$i$a$-runCatching-MenstrualPeriodCard$fetchData$1$1"}, s = {"I$0"})
/* loaded from: classes10.dex */
public final class MenstrualPeriodCard$fetchData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $queryCloudSetting;
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ MenstrualPeriodCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualPeriodCard$fetchData$1(boolean z, MenstrualPeriodCard menstrualPeriodCard, Continuation<? super MenstrualPeriodCard$fetchData$1> continuation) {
        super(2, continuation);
        this.$queryCloudSetting = z;
        this.this$0 = menstrualPeriodCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MenstrualPeriodCard$fetchData$1(this.$queryCloudSetting, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        boolean z;
        MenstrualPeriodCard menstrualPeriodCard;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z2 = this.$queryCloudSetting;
                MenstrualPeriodCard menstrualPeriodCard2 = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                CoroutineContext coroutineContextE = fw8.a.e();
                MenstrualPeriodCard$fetchData$1$1$1 menstrualPeriodCard$fetchData$1$1$1 = new MenstrualPeriodCard$fetchData$1$1$1(menstrualPeriodCard2, null);
                this.L$0 = menstrualPeriodCard2;
                this.Z$0 = z2;
                this.I$0 = 0;
                this.label = 1;
                if (BuildersKt.withContext(coroutineContextE, menstrualPeriodCard$fetchData$1$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = z2;
                menstrualPeriodCard = menstrualPeriodCard2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$0;
                menstrualPeriodCard = (MenstrualPeriodCard) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (z) {
                menstrualPeriodCard.T().i1();
            }
            menstrualPeriodCard.periodSettingDays = menstrualPeriodCard.T().S();
            f2b.c("MenstrualPeriodCard", "fetchData(). cycleData=" + menstrualPeriodCard.cycleList);
            if (menstrualPeriodCard.cycleList.isEmpty()) {
                f2b.v("MenstrualPeriodCard", "fetchData(). cycleList is empty");
            }
            menstrualPeriodCard.r();
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("MenstrualPeriodCard", "fetchData e:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MenstrualPeriodCard$fetchData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
