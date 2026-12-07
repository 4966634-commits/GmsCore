package com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.pqc;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeCaloriesGoal$2", f = "WellbeingGoalSettingViewModel.kt", i = {}, l = {116, 113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WellbeingGoalSettingViewModel$changeCaloriesGoal$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ int $caloriesGoal;
    Object L$0;
    int label;
    final /* synthetic */ WellbeingGoalSettingViewModel this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeCaloriesGoal$2$1", f = "WellbeingGoalSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeCaloriesGoal$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super DeviceSettings>, Object> {
        final /* synthetic */ int $caloriesGoal;
        int label;
        final /* synthetic */ WellbeingGoalSettingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$caloriesGoal = i;
            this.this$0 = wellbeingGoalSettingViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$caloriesGoal, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            pqc.a().a("moduleid", Boxing.boxInt(-1)).a("position1", Boxing.boxInt(2)).a("depletion", Boxing.boxInt(this.$caloriesGoal)).b();
            return this.this$0.p0().v();
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super DeviceSettings> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WellbeingGoalSettingViewModel$changeCaloriesGoal$2(WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel, int i, Continuation<? super WellbeingGoalSettingViewModel$changeCaloriesGoal$2> continuation) {
        super(1, continuation);
        this.this$0 = wellbeingGoalSettingViewModel;
        this.$caloriesGoal = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WellbeingGoalSettingViewModel$changeCaloriesGoal$2(this.this$0, this.$caloriesGoal, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            wellbeingGoalSettingViewModel = this.this$0;
            MutableLiveData<Integer> mutableLiveDataP = wellbeingGoalSettingViewModel.p0().p(SportHealthSetting.CALORIE_GOAL_VALUE, this.$caloriesGoal);
            this.L$0 = wellbeingGoalSettingViewModel;
            this.label = 1;
            obj = ExpandKt.a(mutableLiveDataP, this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        wellbeingGoalSettingViewModel = (WellbeingGoalSettingViewModel) this.L$0;
        ResultKt.throwOnFailure(obj);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$caloriesGoal, this.this$0, null);
        this.L$0 = null;
        this.label = 2;
        Object objB0 = wellbeingGoalSettingViewModel.B0((Integer) obj, anonymousClass1, this);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((WellbeingGoalSettingViewModel$changeCaloriesGoal$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
