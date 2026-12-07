package com.heytap.health.hrv.model;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.model.AchievementRepository;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/hrv/model/AchievementRepository$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/hrv/model/AchievementRepository$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.hrv.model.AchievementRepository$fetchDataWithGoals$resolvedGoals$1", f = "AchievementRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {156, 157, Opcodes.IFLE}, m = "invokeSuspend", n = {"$this$coroutineScope", "sportDataDeferred", "detailMapDeferred", "goalsDeferred", "$this$coroutineScope", "sportDataDeferred", "detailMapDeferred", "goalsDeferred", "dailyActivityDataStatList", "$this$coroutineScope", "sportDataDeferred", "detailMapDeferred", "goalsDeferred", "dailyActivityDataStatList", "detailMap"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
@SourceDebugExtension({"SMAP\nAchievementRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementRepository.kt\ncom/heytap/health/hrv/model/AchievementRepository$fetchDataWithGoals$resolvedGoals$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,490:1\n1869#2,2:491\n*S KotlinDebug\n*F\n+ 1 AchievementRepository.kt\ncom/heytap/health/hrv/model/AchievementRepository$fetchDataWithGoals$resolvedGoals$1\n*L\n172#1:491,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementRepository$fetchDataWithGoals$resolvedGoals$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AchievementRepository.AchievementGoals>, Object> {
    final /* synthetic */ boolean $applyLiveGoalsToToday;
    final /* synthetic */ List<PhysicalMentalAchievement> $details;
    final /* synthetic */ long $endTime;
    final /* synthetic */ AchievementRepository.AchievementGoals $goals;
    final /* synthetic */ String $ssoid;
    final /* synthetic */ long $startTime;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ AchievementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementRepository$fetchDataWithGoals$resolvedGoals$1(AchievementRepository.AchievementGoals achievementGoals, AchievementRepository achievementRepository, List<PhysicalMentalAchievement> list, boolean z, String str, long j, long j2, Continuation<? super AchievementRepository$fetchDataWithGoals$resolvedGoals$1> continuation) {
        super(2, continuation);
        this.$goals = achievementGoals;
        this.this$0 = achievementRepository;
        this.$details = list;
        this.$applyLiveGoalsToToday = z;
        this.$ssoid = str;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AchievementRepository$fetchDataWithGoals$resolvedGoals$1 achievementRepository$fetchDataWithGoals$resolvedGoals$1 = new AchievementRepository$fetchDataWithGoals$resolvedGoals$1(this.$goals, this.this$0, this.$details, this.$applyLiveGoalsToToday, this.$ssoid, this.$startTime, this.$endTime, continuation);
        achievementRepository$fetchDataWithGoals$resolvedGoals$1.L$0 = obj;
        return achievementRepository$fetchDataWithGoals$resolvedGoals$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0165 A[LOOP:0: B:36:0x015f->B:38:0x0165, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Object objAwait;
        Deferred deferred;
        Deferred deferred2;
        List list;
        Object objAwait2;
        AchievementRepository.AchievementGoals achievementGoals;
        Map map;
        Object objAwait3;
        Map map2;
        Iterator it;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementRepository$fetchDataWithGoals$resolvedGoals$1$sportDataDeferred$1(this.this$0, this.$ssoid, this.$startTime, this.$endTime, null), 3, null);
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementRepository$fetchDataWithGoals$resolvedGoals$1$detailMapDeferred$1(this.this$0, this.$ssoid, this.$startTime, this.$endTime, null), 3, null);
            deferredAsync$default = this.$goals == null ? BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementRepository$fetchDataWithGoals$resolvedGoals$1$goalsDeferred$1(this.this$0, this.$ssoid, null), 3, null) : null;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.L$2 = deferredAsync$default3;
            this.L$3 = deferredAsync$default;
            this.label = 1;
            objAwait = deferredAsync$default2.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default2;
                deferred2 = deferredAsync$default3;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map2 = (Map) this.L$5;
                List list2 = (List) this.L$4;
                ResultKt.throwOnFailure(obj);
                list = list2;
                objAwait3 = obj;
                achievementGoals = (AchievementRepository.AchievementGoals) objAwait3;
                map = map2;
                this.this$0.m(list, map, achievementGoals.getRelaxGoal(), achievementGoals.getRegularEarlyBedtime(), achievementGoals.getSunshineDuration(), achievementGoals.getNewGoalSetting(), this.$details, this.$applyLiveGoalsToToday);
                if (this.$details.isEmpty() && !map.isEmpty()) {
                    Collection collectionValues = map.values();
                    List<PhysicalMentalAchievement> list3 = this.$details;
                    it = collectionValues.iterator();
                    while (it.hasNext()) {
                        list3.addAll((List) it.next());
                    }
                }
                this.this$0.g(this.$details, achievementGoals);
                return achievementGoals;
            }
            list = (List) this.L$4;
            deferredAsync$default = (Deferred) this.L$3;
            deferred2 = (Deferred) this.L$2;
            deferred = (Deferred) this.L$1;
            ResultKt.throwOnFailure(obj);
            objAwait2 = obj;
            Map map3 = (Map) objAwait2;
            achievementGoals = this.$goals;
            if (achievementGoals == null) {
                map = map3;
                this.this$0.m(list, map, achievementGoals.getRelaxGoal(), achievementGoals.getRegularEarlyBedtime(), achievementGoals.getSunshineDuration(), achievementGoals.getNewGoalSetting(), this.$details, this.$applyLiveGoalsToToday);
                if (this.$details.isEmpty()) {
                }
                this.this$0.g(this.$details, achievementGoals);
                return achievementGoals;
            }
            Intrinsics.checkNotNull(deferredAsync$default);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$4 = list;
            this.L$5 = map3;
            this.label = 3;
            objAwait3 = deferredAsync$default.await(this);
            if (objAwait3 != coroutine_suspended) {
                map2 = map3;
                achievementGoals = (AchievementRepository.AchievementGoals) objAwait3;
                map = map2;
                this.this$0.m(list, map, achievementGoals.getRelaxGoal(), achievementGoals.getRegularEarlyBedtime(), achievementGoals.getSunshineDuration(), achievementGoals.getNewGoalSetting(), this.$details, this.$applyLiveGoalsToToday);
                if (this.$details.isEmpty()) {
                    Collection collectionValues2 = map.values();
                    List<PhysicalMentalAchievement> list32 = this.$details;
                    it = collectionValues2.iterator();
                    while (it.hasNext()) {
                    }
                }
                this.this$0.g(this.$details, achievementGoals);
                return achievementGoals;
            }
            return coroutine_suspended;
        }
        Deferred deferred3 = (Deferred) this.L$3;
        Deferred deferred4 = (Deferred) this.L$2;
        Deferred deferred5 = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferred = deferred5;
        deferred2 = deferred4;
        deferredAsync$default = deferred3;
        objAwait = obj;
        list = (List) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
        this.L$3 = deferredAsync$default;
        this.L$4 = list;
        this.label = 2;
        objAwait2 = deferred2.await(this);
        if (objAwait2 != coroutine_suspended) {
            Map map32 = (Map) objAwait2;
            achievementGoals = this.$goals;
            if (achievementGoals == null) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AchievementRepository.AchievementGoals> continuation) {
        return ((AchievementRepository$fetchDataWithGoals$resolvedGoals$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
