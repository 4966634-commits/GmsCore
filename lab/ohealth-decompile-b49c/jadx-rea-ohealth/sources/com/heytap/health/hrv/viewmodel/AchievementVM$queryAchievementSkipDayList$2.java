package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.model.AchievementRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.wv8;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementVM$queryAchievementSkipDayList$2", f = "AchievementVM.kt", i = {0, 0, 0}, l = {327}, m = "invokeSuspend", n = {"curTime", "startDate", "endDate"}, s = {"J$0", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class AchievementVM$queryAchievementSkipDayList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PhysicalMentalAchievement> $dbDataList;
    int I$0;
    int I$1;
    long J$0;
    int label;
    final /* synthetic */ AchievementVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementVM$queryAchievementSkipDayList$2(AchievementVM achievementVM, List<PhysicalMentalAchievement> list, Continuation<? super AchievementVM$queryAchievementSkipDayList$2> continuation) {
        super(2, continuation);
        this.this$0 = achievementVM;
        this.$dbDataList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementVM$queryAchievementSkipDayList$2(this.this$0, this.$dbDataList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iD;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            wv8 wv8Var = wv8.a;
            iD = wv8Var.d(wv8Var.l(jCurrentTimeMillis));
            int iD2 = wv8Var.d(jCurrentTimeMillis);
            AchievementRepository achievementRepositoryM = this.this$0.M();
            this.J$0 = jCurrentTimeMillis;
            this.I$0 = iD;
            this.I$1 = iD2;
            this.label = 1;
            Object objR = achievementRepositoryM.r(iD, iD2, this);
            if (objR == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = iD2;
            obj = objR;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$1;
            iD = this.I$0;
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        if (((Number) pair.getFirst()).intValue() == 0) {
            this.this$0.S().postValue(this.this$0.T().a(iD, i, (List) pair.getSecond(), this.$dbDataList));
        } else {
            f2b.o("AchievementVM", "queryAchievementSkipDayList cloud failed: " + pair.getFirst());
            this.this$0.S().postValue(null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementVM$queryAchievementSkipDayList$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
