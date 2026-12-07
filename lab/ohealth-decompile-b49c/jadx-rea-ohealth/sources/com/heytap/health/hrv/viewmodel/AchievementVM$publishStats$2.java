package com.heytap.health.hrv.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementVM$publishStats$2", f = "AchievementVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementVM$publishStats$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<LocalDate, List<PhysicalMentalAchievement>> $byDate;
    final /* synthetic */ boolean $forceNotifyUi;
    final /* synthetic */ long $generation;
    final /* synthetic */ boolean $historyReady;
    final /* synthetic */ List<PhysicalMentalAchievement> $stats;
    int label;
    final /* synthetic */ AchievementVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AchievementVM$publishStats$2(long j, AchievementVM achievementVM, List<PhysicalMentalAchievement> list, Map<LocalDate, ? extends List<PhysicalMentalAchievement>> map, boolean z, boolean z2, Continuation<? super AchievementVM$publishStats$2> continuation) {
        super(2, continuation);
        this.$generation = j;
        this.this$0 = achievementVM;
        this.$stats = list;
        this.$byDate = map;
        this.$forceNotifyUi = z;
        this.$historyReady = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementVM$publishStats$2(this.$generation, this.this$0, this.$stats, this.$byDate, this.$forceNotifyUi, this.$historyReady, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$generation != this.this$0.fetchGeneration) {
            return Unit.INSTANCE;
        }
        boolean z = true;
        boolean zAreEqual = Intrinsics.areEqual(this.this$0._historyReady.getValue(), Boxing.boxBoolean(true));
        List<PhysicalMentalAchievement> listF = this.this$0.F();
        this.this$0.dayStatCache = this.$stats;
        this.this$0.mapByDateCache = this.$byDate;
        if (this.$forceNotifyUi || !zAreEqual) {
            this.this$0._mapByDate.setValue(this.$byDate);
            this.this$0._dayStatList.setValue(this.$stats);
            f2b.o("AchievementVM", "notify map/dayStatList size=" + this.$stats.size() + " forceNotifyUi=" + this.$forceNotifyUi + " alreadyReady=" + zAreEqual + " focusUiChanged=" + this.this$0.L(listF, this.$stats));
        } else {
            f2b.o("AchievementVM", "silent soft refresh merge size=" + this.$stats.size() + ", skip map/dayStatList notify alreadyReady=" + zAreEqual);
        }
        MutableLiveData mutableLiveData = this.this$0._historyReady;
        if (!this.$historyReady && !zAreEqual) {
            z = false;
        }
        mutableLiveData.setValue(Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementVM$publishStats$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
