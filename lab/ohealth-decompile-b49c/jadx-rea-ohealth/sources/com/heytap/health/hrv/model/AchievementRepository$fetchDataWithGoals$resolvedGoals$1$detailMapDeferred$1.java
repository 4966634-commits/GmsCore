package com.heytap.health.hrv.model;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.model.AchievementRepository$fetchDataWithGoals$resolvedGoals$1$detailMapDeferred$1", f = "AchievementRepository.kt", i = {}, l = {Opcodes.LCMP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementRepository$fetchDataWithGoals$resolvedGoals$1$detailMapDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<Integer, List<PhysicalMentalAchievement>>>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ String $ssoid;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ AchievementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementRepository$fetchDataWithGoals$resolvedGoals$1$detailMapDeferred$1(AchievementRepository achievementRepository, String str, long j, long j2, Continuation<? super AchievementRepository$fetchDataWithGoals$resolvedGoals$1$detailMapDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = achievementRepository;
        this.$ssoid = str;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementRepository$fetchDataWithGoals$resolvedGoals$1$detailMapDeferred$1(this.this$0, this.$ssoid, this.$startTime, this.$endTime, continuation);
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
        Object objE = achievementRepository.e(str, j, j2, this);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<Integer, List<PhysicalMentalAchievement>>> continuation) {
        return ((AchievementRepository$fetchDataWithGoals$resolvedGoals$1$detailMapDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
