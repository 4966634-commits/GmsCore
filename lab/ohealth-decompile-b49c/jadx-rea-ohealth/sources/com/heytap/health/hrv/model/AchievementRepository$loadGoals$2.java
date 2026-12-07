package com.heytap.health.hrv.model;

import com.heytap.health.hrv.model.AchievementRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/hrv/model/AchievementRepository$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/hrv/model/AchievementRepository$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.hrv.model.AchievementRepository$loadGoals$2", f = "AchievementRepository.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {82, 83, 84, 85}, m = "invokeSuspend", n = {"$this$coroutineScope", "relaxGoalDeferred", "regularEarlyBedtimeDeferred", "sunshineDurationDeferred", "newGoalSettingDeferred", "$this$coroutineScope", "relaxGoalDeferred", "regularEarlyBedtimeDeferred", "sunshineDurationDeferred", "newGoalSettingDeferred", "$this$coroutineScope", "relaxGoalDeferred", "regularEarlyBedtimeDeferred", "sunshineDurationDeferred", "newGoalSettingDeferred", "$this$coroutineScope", "relaxGoalDeferred", "regularEarlyBedtimeDeferred", "sunshineDurationDeferred", "newGoalSettingDeferred"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes10.dex */
public final class AchievementRepository$loadGoals$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AchievementRepository.AchievementGoals>, Object> {
    final /* synthetic */ String $ssoid;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ AchievementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementRepository$loadGoals$2(AchievementRepository achievementRepository, String str, Continuation<? super AchievementRepository$loadGoals$2> continuation) {
        super(2, continuation);
        this.this$0 = achievementRepository;
        this.$ssoid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AchievementRepository$loadGoals$2 achievementRepository$loadGoals$2 = new AchievementRepository$loadGoals$2(this.this$0, this.$ssoid, continuation);
        achievementRepository$loadGoals$2.L$0 = obj;
        return achievementRepository$loadGoals$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0184  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        Object objAwait;
        Deferred deferred;
        Deferred deferred2;
        Object objAwait2;
        Deferred deferred3;
        String str;
        Deferred deferred4;
        Deferred deferred5;
        Deferred deferred6;
        Object objAwait3;
        String str2;
        String str3;
        Deferred deferred7;
        Object objAwait4;
        String str4;
        String str5;
        String str6;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementRepository$loadGoals$2$relaxGoalDeferred$1(this.this$0, this.$ssoid, null), 3, null);
            Deferred deferredAsync$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementRepository$loadGoals$2$regularEarlyBedtimeDeferred$1(this.this$0, this.$ssoid, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementRepository$loadGoals$2$sunshineDurationDeferred$1(this.this$0, this.$ssoid, null), 3, null);
            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AchievementRepository$loadGoals$2$newGoalSettingDeferred$1(this.this$0, this.$ssoid, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default3);
            this.L$2 = deferredAsync$default4;
            this.L$3 = deferredAsync$default;
            this.L$4 = deferredAsync$default2;
            this.label = 1;
            objAwait = deferredAsync$default3.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default3;
                deferred2 = deferredAsync$default4;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str6 = (String) this.L$7;
                    str4 = (String) this.L$6;
                    str5 = (String) this.L$5;
                    ResultKt.throwOnFailure(obj);
                    objAwait4 = obj;
                    return new AchievementRepository.AchievementGoals(str5, str4, str6, (String) objAwait4);
                }
                str3 = (String) this.L$6;
                str2 = (String) this.L$5;
                deferred3 = (Deferred) this.L$4;
                deferred6 = (Deferred) this.L$3;
                deferred7 = (Deferred) this.L$2;
                Deferred deferred8 = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferred5 = deferred8;
                objAwait3 = obj;
                String str7 = (String) objAwait3;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred5);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred7);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred3);
                this.L$5 = str2;
                this.L$6 = str3;
                this.L$7 = str7;
                this.label = 4;
                objAwait4 = deferred3.await(this);
                if (objAwait4 != coroutine_suspended) {
                    str4 = str3;
                    str5 = str2;
                    str6 = str7;
                    return new AchievementRepository.AchievementGoals(str5, str4, str6, (String) objAwait4);
                }
                return coroutine_suspended;
            }
            str = (String) this.L$5;
            Deferred deferred9 = (Deferred) this.L$4;
            Deferred deferred10 = (Deferred) this.L$3;
            Deferred deferred11 = (Deferred) this.L$2;
            Deferred deferred12 = (Deferred) this.L$1;
            ResultKt.throwOnFailure(obj);
            deferred3 = deferred9;
            deferred4 = deferred11;
            deferred6 = deferred10;
            deferred5 = deferred12;
            objAwait2 = obj;
            String str8 = (String) objAwait2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred5);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
            this.L$4 = deferred3;
            this.L$5 = str;
            this.L$6 = str8;
            this.label = 3;
            objAwait3 = deferred6.await(this);
            if (objAwait3 != coroutine_suspended) {
                Deferred deferred13 = deferred4;
                str2 = str;
                str3 = str8;
                deferred7 = deferred13;
                String str72 = (String) objAwait3;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred5);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred7);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred3);
                this.L$5 = str2;
                this.L$6 = str3;
                this.L$7 = str72;
                this.label = 4;
                objAwait4 = deferred3.await(this);
                if (objAwait4 != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        deferredAsync$default2 = (Deferred) this.L$4;
        Deferred deferred14 = (Deferred) this.L$3;
        deferred2 = (Deferred) this.L$2;
        deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferredAsync$default = deferred14;
        objAwait = obj;
        String str9 = (String) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
        this.L$3 = deferredAsync$default;
        this.L$4 = deferredAsync$default2;
        this.L$5 = str9;
        this.label = 2;
        objAwait2 = deferred2.await(this);
        if (objAwait2 != coroutine_suspended) {
            Deferred deferred15 = deferred2;
            deferred3 = deferredAsync$default2;
            str = str9;
            deferred4 = deferred15;
            deferred5 = deferred;
            deferred6 = deferredAsync$default;
            String str82 = (String) objAwait2;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred5);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
            this.L$4 = deferred3;
            this.L$5 = str;
            this.L$6 = str82;
            this.label = 3;
            objAwait3 = deferred6.await(this);
            if (objAwait3 != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AchievementRepository.AchievementGoals> continuation) {
        return ((AchievementRepository$loadGoals$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
