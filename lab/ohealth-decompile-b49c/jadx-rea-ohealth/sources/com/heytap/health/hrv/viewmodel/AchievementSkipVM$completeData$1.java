package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.model.AchievementRepository;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.wv8;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementSkipVM$completeData$1", f = "AchievementSkipVM.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {100, 101, 125}, m = "invokeSuspend", n = {"$this$launch", "ssoId", "dataMapDeferred", "newGoalSettingDeferred", "curTime", "$this$launch", "ssoId", "dataMapDeferred", "newGoalSettingDeferred", "dataMap", "curTime", "$this$launch", "ssoId", "dataMapDeferred", "newGoalSettingDeferred", "dataMap", "newGoalSetting", "statDataList", "physicalMentalAchievement", "curTime", "curDate"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "I$0"})
/* loaded from: classes10.dex */
public final class AchievementSkipVM$completeData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $mac;
    final /* synthetic */ int $reasonValue;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ AchievementSkipVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementSkipVM$completeData$1(int i, String str, AchievementSkipVM achievementSkipVM, Continuation<? super AchievementSkipVM$completeData$1> continuation) {
        super(2, continuation);
        this.$reasonValue = i;
        this.$mac = str;
        this.this$0 = achievementSkipVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AchievementSkipVM$completeData$1 achievementSkipVM$completeData$1 = new AchievementSkipVM$completeData$1(this.$reasonValue, this.$mac, this.this$0, continuation);
        achievementSkipVM$completeData$1.L$0 = obj;
        return achievementSkipVM$completeData$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x018b, code lost:
    
        if (r2 != r1) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String ssoid;
        long j;
        Object objAwait;
        Deferred deferred;
        Deferred deferred2;
        Map map;
        Object objAwait2;
        String str;
        List list;
        PhysicalMentalAchievement physicalMentalAchievement;
        Object objP;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ssoid = bm.a().getSsoid();
            j = jCurrentTimeMillis;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementSkipVM$completeData$1$dataMapDeferred$1(this.this$0, ssoid, jCurrentTimeMillis, null), 3, null);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementSkipVM$completeData$1$newGoalSettingDeferred$1(this.this$0, ssoid, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = ssoid;
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$3 = deferredAsync$default2;
            this.J$0 = j;
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default2;
                deferred2 = deferredAsync$default;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            long j2 = this.J$0;
            Deferred deferred3 = (Deferred) this.L$3;
            Deferred deferred4 = (Deferred) this.L$2;
            String str2 = (String) this.L$1;
            ResultKt.throwOnFailure(obj);
            j = j2;
            ssoid = str2;
            objAwait = obj;
            deferred2 = deferred4;
            deferred = deferred3;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objP = obj;
                this.this$0.z().postValue(Boxing.boxInt(((Boolean) objP).booleanValue() ? 0 : 3));
                return Unit.INSTANCE;
            }
            long j3 = this.J$0;
            map = (Map) this.L$4;
            deferred = (Deferred) this.L$3;
            deferred2 = (Deferred) this.L$2;
            str = (String) this.L$1;
            ResultKt.throwOnFailure(obj);
            j = j3;
            objAwait2 = obj;
            String str3 = (String) objAwait2;
            int iD = wv8.a.d(j);
            list = (List) map.get(Boxing.boxInt(iD));
            if (list != null || list.isEmpty()) {
                physicalMentalAchievement = new PhysicalMentalAchievement();
                Intrinsics.checkNotNull(str);
                physicalMentalAchievement.setSsoid(str);
                physicalMentalAchievement.setDate(iD);
                physicalMentalAchievement.setDataClient(this.$mac);
                physicalMentalAchievement.setStatsVersion(1);
                physicalMentalAchievement.setShouldSkipToday(1);
                physicalMentalAchievement.setTodaySkipReason(this.$reasonValue);
                physicalMentalAchievement.setTargetItemDisplay(str3);
            } else {
                physicalMentalAchievement = (PhysicalMentalAchievement) list.get(0);
                physicalMentalAchievement.setShouldSkipToday(1);
                physicalMentalAchievement.setTodaySkipReason(this.$reasonValue);
            }
            f2b.c("AchievementSkipVM", "insertAchData:" + physicalMentalAchievement);
            AchievementRepository achievementRepositoryX = this.this$0.x();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$4 = SpillingKt.nullOutSpilledVariable(map);
            this.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            this.L$6 = SpillingKt.nullOutSpilledVariable(list);
            this.L$7 = SpillingKt.nullOutSpilledVariable(physicalMentalAchievement);
            this.J$0 = j;
            this.I$0 = iD;
            this.label = 3;
            objP = achievementRepositoryX.p(physicalMentalAchievement, this);
        }
        map = (Map) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = ssoid;
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$4 = map;
        this.J$0 = j;
        this.label = 2;
        objAwait2 = deferred.await(this);
        if (objAwait2 != coroutine_suspended) {
            str = ssoid;
            String str32 = (String) objAwait2;
            int iD2 = wv8.a.d(j);
            list = (List) map.get(Boxing.boxInt(iD2));
            if (list != null) {
            }
            physicalMentalAchievement = new PhysicalMentalAchievement();
            Intrinsics.checkNotNull(str);
            physicalMentalAchievement.setSsoid(str);
            physicalMentalAchievement.setDate(iD2);
            physicalMentalAchievement.setDataClient(this.$mac);
            physicalMentalAchievement.setStatsVersion(1);
            physicalMentalAchievement.setShouldSkipToday(1);
            physicalMentalAchievement.setTodaySkipReason(this.$reasonValue);
            physicalMentalAchievement.setTargetItemDisplay(str32);
            f2b.c("AchievementSkipVM", "insertAchData:" + physicalMentalAchievement);
            AchievementRepository achievementRepositoryX2 = this.this$0.x();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$4 = SpillingKt.nullOutSpilledVariable(map);
            this.L$5 = SpillingKt.nullOutSpilledVariable(str32);
            this.L$6 = SpillingKt.nullOutSpilledVariable(list);
            this.L$7 = SpillingKt.nullOutSpilledVariable(physicalMentalAchievement);
            this.J$0 = j;
            this.I$0 = iD2;
            this.label = 3;
            objP = achievementRepositoryX2.p(physicalMentalAchievement, this);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementSkipVM$completeData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
