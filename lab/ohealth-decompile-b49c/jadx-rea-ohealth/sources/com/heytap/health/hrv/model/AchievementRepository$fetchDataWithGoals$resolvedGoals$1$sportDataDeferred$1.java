package com.heytap.health.hrv.model;

import com.heytap.databaseengine.model.SportDataStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/databaseengine/model/SportDataStat;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.model.AchievementRepository$fetchDataWithGoals$resolvedGoals$1$sportDataDeferred$1", f = "AchievementRepository.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementRepository$fetchDataWithGoals$resolvedGoals$1$sportDataDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<SportDataStat>>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ String $ssoid;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ AchievementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementRepository$fetchDataWithGoals$resolvedGoals$1$sportDataDeferred$1(AchievementRepository achievementRepository, String str, long j, long j2, Continuation<? super AchievementRepository$fetchDataWithGoals$resolvedGoals$1$sportDataDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = achievementRepository;
        this.$ssoid = str;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementRepository$fetchDataWithGoals$resolvedGoals$1$sportDataDeferred$1(this.this$0, this.$ssoid, this.$startTime, this.$endTime, continuation);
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
        AchievementRepository achievementRepository = this.this$0;
        String str = this.$ssoid;
        long j = this.$startTime;
        long j2 = this.$endTime;
        this.label = 1;
        Object objT = achievementRepository.t(str, j, j2, this);
        return objT == coroutine_suspended ? coroutine_suspended : objT;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<SportDataStat>> continuation) {
        return ((AchievementRepository$fetchDataWithGoals$resolvedGoals$1$sportDataDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
