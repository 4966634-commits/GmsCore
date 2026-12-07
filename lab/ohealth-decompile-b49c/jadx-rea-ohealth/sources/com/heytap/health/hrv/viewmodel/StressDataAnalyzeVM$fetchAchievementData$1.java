package com.heytap.health.hrv.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.h55;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressDataAnalyzeVM$fetchAchievementData$1", f = "StressDataAnalyzeVM.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_SUNLIGHT_STAT_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StressDataAnalyzeVM$fetchAchievementData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ StressDataAnalyzeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDataAnalyzeVM$fetchAchievementData$1(StressDataAnalyzeVM stressDataAnalyzeVM, long j, long j2, Continuation<? super StressDataAnalyzeVM$fetchAchievementData$1> continuation) {
        super(2, continuation);
        this.this$0 = stressDataAnalyzeVM;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressDataAnalyzeVM$fetchAchievementData$1(this.this$0, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StressDataAnalyzeVM$fetchAchievementData$1 stressDataAnalyzeVM$fetchAchievementData$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StressDetailRepository stressDetailRepository = this.this$0.mRepository;
            String str = this.this$0.ssoid;
            long j = this.$startTime;
            long j2 = this.$endTime;
            this.label = 1;
            stressDataAnalyzeVM$fetchAchievementData$1 = this;
            obj = stressDetailRepository.b(str, j, j2, stressDataAnalyzeVM$fetchAchievementData$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            stressDataAnalyzeVM$fetchAchievementData$1 = this;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            MutableLiveData mutableLiveData = stressDataAnalyzeVM$fetchAchievementData$1.this$0._todayAchievement;
            PhysicalMentalAchievement physicalMentalAchievement = new PhysicalMentalAchievement();
            physicalMentalAchievement.setDate(h55.i(stressDataAnalyzeVM$fetchAchievementData$1.$startTime));
            mutableLiveData.postValue(physicalMentalAchievement);
        } else {
            stressDataAnalyzeVM$fetchAchievementData$1.this$0._todayAchievement.postValue(CollectionsKt.first(list));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressDataAnalyzeVM$fetchAchievementData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
