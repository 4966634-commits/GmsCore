package com.heytap.health.main.card;

import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.heytap.health.cervical_vertebra.repository.CSRepository;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.main.card.CervicalSpineCard$fetchData$1", f = "CervicalSpineCard.kt", i = {0, 1, 1}, l = {211, 221}, m = "invokeSuspend", n = {"$i$a$-runCatching-CervicalSpineCard$fetchData$1$1", "statList", "$i$a$-runCatching-CervicalSpineCard$fetchData$1$1"}, s = {"I$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class CervicalSpineCard$fetchData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CervicalSpineCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CervicalSpineCard$fetchData$1(CervicalSpineCard cervicalSpineCard, Continuation<? super CervicalSpineCard$fetchData$1> continuation) {
        super(2, continuation);
        this.this$0 = cervicalSpineCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CervicalSpineCard$fetchData$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ed A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x001c, B:29:0x00ca, B:31:0x00ed, B:33:0x00f7, B:14:0x0033, B:21:0x005d, B:23:0x0065, B:25:0x0085, B:17:0x003d), top: B:41:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0125  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        int i;
        CervicalSpineCard$fetchData$1 cervicalSpineCard$fetchData$1;
        CervicalSpineCard cervicalSpineCard;
        CervicalSpineCard cervicalSpineCard2;
        CervicalSpineCard cervicalSpineCard3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CervicalSpineCard cervicalSpineCard4 = this.this$0;
            Result.Companion companion2 = Result.INSTANCE;
            CSRepository cSRepositoryX = cervicalSpineCard4.X();
            long j = cervicalSpineCard4.mStartTime;
            long j2 = cervicalSpineCard4.mEndTime;
            this.L$0 = cervicalSpineCard4;
            i = 0;
            this.I$0 = 0;
            this.label = 1;
            cervicalSpineCard$fetchData$1 = this;
            Object objB = cSRepositoryX.b(4, j, j2, cervicalSpineCard$fetchData$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            cervicalSpineCard = cervicalSpineCard4;
            obj = objB;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cervicalSpineCard3 = (CervicalSpineCard) this.L$2;
                cervicalSpineCard2 = (CervicalSpineCard) this.L$0;
                ResultKt.throwOnFailure(obj);
                cervicalSpineCard3.detail = (List) obj;
                f2b.c("CervicalSpineCard", "fetchData detail:" + cervicalSpineCard2.detail);
                List list = cervicalSpineCard2.detail;
                f2b.o("CervicalSpineCard", "detail size:" + (list == null ? Boxing.boxInt(list.size()) : null));
                cervicalSpineCard2.r();
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    f2b.v("CervicalSpineCard", "e:" + thM4892exceptionOrNullimpl.getMessage());
                }
                return Unit.INSTANCE;
            }
            i = this.I$0;
            cervicalSpineCard = (CervicalSpineCard) this.L$0;
            ResultKt.throwOnFailure(obj);
            cervicalSpineCard$fetchData$1 = this;
        }
        List list2 = (List) obj;
        if (list2.isEmpty()) {
            f2b.g("CervicalSpineCard", "something error, lastDataTime:" + cervicalSpineCard.lastFetchDataTime + ", stat from db is null");
            return Unit.INSTANCE;
        }
        cervicalSpineCard.stat = (CSStatData) CollectionsKt.last(list2);
        f2b.c("CervicalSpineCard", "fetch stat:" + cervicalSpineCard.stat);
        CSRepository cSRepositoryX2 = cervicalSpineCard.X();
        long j3 = cervicalSpineCard.mStartTime;
        long j4 = cervicalSpineCard.mEndTime;
        cervicalSpineCard$fetchData$1.L$0 = cervicalSpineCard;
        cervicalSpineCard$fetchData$1.L$1 = SpillingKt.nullOutSpilledVariable(list2);
        cervicalSpineCard$fetchData$1.L$2 = cervicalSpineCard;
        cervicalSpineCard$fetchData$1.I$0 = i;
        cervicalSpineCard$fetchData$1.label = 2;
        obj = cSRepositoryX2.a(3, j3, j4, cervicalSpineCard$fetchData$1);
        if (obj != coroutine_suspended) {
            cervicalSpineCard2 = cervicalSpineCard;
            cervicalSpineCard3 = cervicalSpineCard2;
            cervicalSpineCard3.detail = (List) obj;
            f2b.c("CervicalSpineCard", "fetchData detail:" + cervicalSpineCard2.detail);
            List list3 = cervicalSpineCard2.detail;
            if (list3 == null) {
            }
            f2b.o("CervicalSpineCard", "detail size:" + (list3 == null ? Boxing.boxInt(list3.size()) : null));
            cervicalSpineCard2.r();
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CervicalSpineCard$fetchData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
