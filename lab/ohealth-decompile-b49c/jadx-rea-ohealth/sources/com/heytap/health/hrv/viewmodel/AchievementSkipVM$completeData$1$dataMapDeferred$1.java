package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.model.AchievementRepository;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementSkipVM$completeData$1$dataMapDeferred$1", f = "AchievementSkipVM.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementSkipVM$completeData$1$dataMapDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<Integer, List<PhysicalMentalAchievement>>>, Object> {
    final /* synthetic */ long $curTime;
    final /* synthetic */ String $ssoId;
    int label;
    final /* synthetic */ AchievementSkipVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementSkipVM$completeData$1$dataMapDeferred$1(AchievementSkipVM achievementSkipVM, String str, long j, Continuation<? super AchievementSkipVM$completeData$1$dataMapDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = achievementSkipVM;
        this.$ssoId = str;
        this.$curTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementSkipVM$completeData$1$dataMapDeferred$1(this.this$0, this.$ssoId, this.$curTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        AchievementRepository achievementRepositoryX = this.this$0.x();
        String str = this.$ssoId;
        Intrinsics.checkNotNull(str);
        long j = this.$curTime;
        this.label = 1;
        Object objE = achievementRepositoryX.e(str, j, j, this);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<Integer, List<PhysicalMentalAchievement>>> continuation) {
        return ((AchievementSkipVM$completeData$1$dataMapDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
