package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.AutoRecognizeSportActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepbreathingrate.SleepBreathingRateActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment.SnoringRiskAssessmentActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.SleepSpo2IntervalMonitorSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2DailyMonitorSettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2SettingActivity;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainVm;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.SHSettingHomeData;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.dh4;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.fw0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u001a\u0010\u0018J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u001c\u0010\u0018J\u0018\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u001e\u0010\u0018J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b \u0010\u0018J\u0015\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020#2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b*\u0010%J\u0015\u0010+\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b+\u0010%J\u0015\u0010,\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b,\u0010%J\u001d\u0010.\u001a\u00020#2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b0\u0010%J\u0015\u00101\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b1\u0010%J\u0015\u00102\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b2\u0010%J\u0015\u00103\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b3\u0010%J\u0015\u00104\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b4\u0010%J\u0015\u00105\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b5\u0010%J\u0015\u00106\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b6\u0010%J\u0015\u00107\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b7\u0010%J\u0015\u00108\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b8\u0010%J\u0015\u00109\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b9\u0010%J\r\u0010:\u001a\u00020#¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020#H\u0014¢\u0006\u0004\b<\u0010;J\u001d\u0010?\u001a\u00020#2\u0006\u0010>\u001a\u00020=2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0002H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0007H\u0002¢\u0006\u0004\bC\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010J\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001b\u0010M\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010G\u001a\u0004\bL\u0010\t¨\u0006N"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainVm;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/lhh;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "stateHandle", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settingItem", "newStatus", "N0", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mode", "L0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stepGoal", "M0", "caloriesGoal", "J0", "exerciseTimeGoal", "K0", "activityGoal", "I0", "Landroid/app/Activity;", "activity", "", "g1", "(Landroid/app/Activity;)V", "", "dataFrom", "Y0", "(Landroid/app/Activity;Ljava/lang/String;)V", "i1", "h1", "X0", DBHealthReviewPlan.TITLE, "W0", "(ILandroid/app/Activity;)V", "j1", "k1", "d1", "e1", "c1", "f1", "a1", "V0", "b1", "l1", "m1", "()V", "onCleared", "Landroid/content/Context;", "requireContext", "U0", "(Landroid/content/Context;I)V", "Q0", "()Lcom/oplus/aiunit/vision/lhh;", "R0", "y", "Landroidx/lifecycle/SavedStateHandle;", "z", "Lkotlin/Lazy;", "P0", "()I", "pageType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "O0", "onlyStepAndCalorie", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSHSettingMainVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SHSettingMainVm.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainVm\n+ 2 SHSettingMainVm.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainVm$goTo$1\n*L\n1#1,333:1\n217#1,8:334\n225#1,2:343\n217#1,8:345\n225#1,2:354\n217#1,8:356\n225#1,2:365\n217#1,8:367\n225#1,2:376\n217#1,8:378\n225#1,2:387\n218#1,9:389\n217#1,8:398\n225#1,2:407\n217#1,8:409\n225#1,2:418\n217#1,8:420\n225#1,2:429\n217#1,8:431\n225#1,2:440\n217#1,8:442\n225#1,2:451\n217#1,8:453\n225#1,2:462\n217#1,8:464\n225#1,2:473\n217#1,8:475\n225#1,2:484\n217#1,8:486\n225#1,2:495\n217#1,8:497\n225#1,2:506\n217#2:342\n217#2:353\n217#2:364\n217#2:375\n217#2:386\n217#2:406\n217#2:417\n217#2:428\n217#2:439\n217#2:450\n217#2:461\n217#2:472\n217#2:483\n217#2:494\n217#2:505\n*S KotlinDebug\n*F\n+ 1 SHSettingMainVm.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainVm\n*L\n229#1:334,8\n229#1:343,2\n248#1:345,8\n248#1:354,2\n252#1:356,8\n252#1:365,2\n257#1:367,8\n257#1:376,2\n259#1:378,8\n259#1:387,2\n264#1:389,9\n270#1:398,8\n270#1:407,2\n274#1:409,8\n274#1:418,2\n278#1:420,8\n278#1:429,2\n286#1:431,8\n286#1:440,2\n291#1:442,8\n291#1:451,2\n295#1:453,8\n295#1:462,2\n299#1:464,8\n299#1:473,2\n303#1:475,8\n303#1:484,2\n307#1:486,8\n307#1:495,2\n314#1:497,8\n314#1:506,2\n229#1:342\n248#1:353\n252#1:364\n257#1:375\n259#1:386\n270#1:406\n274#1:417\n278#1:428\n286#1:439\n291#1:450\n295#1:461\n299#1:472\n303#1:483\n307#1:494\n314#1:505\n*E\n"})
/* loaded from: classes11.dex */
public final class SHSettingMainVm extends SHSettingBaseViewModel<SHSettingHomeData> {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy onlyStepAndCalorie;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final SavedStateHandle savedStateHandle;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy pageType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingMainVm(@NotNull SavedStateHandle savedStateHandle) {
        super(savedStateHandle);
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.pageType = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lmh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SHSettingMainVm.T0(this.i));
            }
        });
        this.onlyStepAndCalorie = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mmh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SHSettingMainVm.S0(this.i));
            }
        });
    }

    private final boolean R0() {
        return (nl0.f() || wrc.e()) ? false : true;
    }

    public static final boolean S0(SHSettingMainVm sHSettingMainVm) {
        Boolean bool = (Boolean) sHSettingMainVm.savedStateHandle.get("stepAndCalorie");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final int T0(SHSettingMainVm sHSettingMainVm) {
        Integer num = (Integer) sHSettingMainVm.savedStateHandle.get("SHSettingMainUI_page_type");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static /* synthetic */ void Z0(SHSettingMainVm sHSettingMainVm, Activity activity, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "data_from_phone";
        }
        sHSettingMainVm.Y0(activity, str);
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super SHSettingHomeData> continuation) {
        return new SHSettingHomeData(p0().v());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I0(int i, @NotNull Continuation<? super Boolean> continuation) {
        SHSettingMainVm$changeActivityGoal$1 sHSettingMainVm$changeActivityGoal$1;
        SHSettingMainVm sHSettingMainVm;
        if (continuation instanceof SHSettingMainVm$changeActivityGoal$1) {
            sHSettingMainVm$changeActivityGoal$1 = (SHSettingMainVm$changeActivityGoal$1) continuation;
            int i2 = sHSettingMainVm$changeActivityGoal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sHSettingMainVm$changeActivityGoal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sHSettingMainVm$changeActivityGoal$1 = new SHSettingMainVm$changeActivityGoal$1(this, continuation);
            }
        }
        Object objA = sHSettingMainVm$changeActivityGoal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sHSettingMainVm$changeActivityGoal$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (R0()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.ACTIVITY_GOAL_VALUE, i);
            sHSettingMainVm$changeActivityGoal$1.L$0 = this;
            sHSettingMainVm$changeActivityGoal$1.I$0 = i;
            sHSettingMainVm$changeActivityGoal$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, sHSettingMainVm$changeActivityGoal$1);
            if (objA != coroutine_suspended) {
                sHSettingMainVm = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i = sHSettingMainVm$changeActivityGoal$1.I$0;
        sHSettingMainVm = (SHSettingMainVm) sHSettingMainVm$changeActivityGoal$1.L$0;
        ResultKt.throwOnFailure(objA);
        SHSettingMainVm$changeActivityGoal$2 sHSettingMainVm$changeActivityGoal$2 = new SHSettingMainVm$changeActivityGoal$2(this, null);
        sHSettingMainVm$changeActivityGoal$1.L$0 = null;
        sHSettingMainVm$changeActivityGoal$1.I$0 = i;
        sHSettingMainVm$changeActivityGoal$1.label = 2;
        Object objB0 = sHSettingMainVm.B0((Integer) objA, sHSettingMainVm$changeActivityGoal$2, sHSettingMainVm$changeActivityGoal$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J0(int i, @NotNull Continuation<? super Boolean> continuation) {
        SHSettingMainVm$changeCaloriesGoal$1 sHSettingMainVm$changeCaloriesGoal$1;
        SHSettingMainVm sHSettingMainVm;
        if (continuation instanceof SHSettingMainVm$changeCaloriesGoal$1) {
            sHSettingMainVm$changeCaloriesGoal$1 = (SHSettingMainVm$changeCaloriesGoal$1) continuation;
            int i2 = sHSettingMainVm$changeCaloriesGoal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sHSettingMainVm$changeCaloriesGoal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sHSettingMainVm$changeCaloriesGoal$1 = new SHSettingMainVm$changeCaloriesGoal$1(this, continuation);
            }
        }
        Object objA = sHSettingMainVm$changeCaloriesGoal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sHSettingMainVm$changeCaloriesGoal$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (R0()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.CALORIE_GOAL_VALUE, i);
            sHSettingMainVm$changeCaloriesGoal$1.L$0 = this;
            sHSettingMainVm$changeCaloriesGoal$1.I$0 = i;
            sHSettingMainVm$changeCaloriesGoal$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, sHSettingMainVm$changeCaloriesGoal$1);
            if (objA != coroutine_suspended) {
                sHSettingMainVm = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i = sHSettingMainVm$changeCaloriesGoal$1.I$0;
        sHSettingMainVm = (SHSettingMainVm) sHSettingMainVm$changeCaloriesGoal$1.L$0;
        ResultKt.throwOnFailure(objA);
        SHSettingMainVm$changeCaloriesGoal$2 sHSettingMainVm$changeCaloriesGoal$2 = new SHSettingMainVm$changeCaloriesGoal$2(this, null);
        sHSettingMainVm$changeCaloriesGoal$1.L$0 = null;
        sHSettingMainVm$changeCaloriesGoal$1.I$0 = i;
        sHSettingMainVm$changeCaloriesGoal$1.label = 2;
        Object objB0 = sHSettingMainVm.B0((Integer) objA, sHSettingMainVm$changeCaloriesGoal$2, sHSettingMainVm$changeCaloriesGoal$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K0(int i, @NotNull Continuation<? super Boolean> continuation) {
        SHSettingMainVm$changeExerciseTimeGoal$1 sHSettingMainVm$changeExerciseTimeGoal$1;
        SHSettingMainVm sHSettingMainVm;
        if (continuation instanceof SHSettingMainVm$changeExerciseTimeGoal$1) {
            sHSettingMainVm$changeExerciseTimeGoal$1 = (SHSettingMainVm$changeExerciseTimeGoal$1) continuation;
            int i2 = sHSettingMainVm$changeExerciseTimeGoal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sHSettingMainVm$changeExerciseTimeGoal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sHSettingMainVm$changeExerciseTimeGoal$1 = new SHSettingMainVm$changeExerciseTimeGoal$1(this, continuation);
            }
        }
        Object objA = sHSettingMainVm$changeExerciseTimeGoal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sHSettingMainVm$changeExerciseTimeGoal$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (R0()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.EXERCISE_TIME_GOAL_VALUE, i);
            sHSettingMainVm$changeExerciseTimeGoal$1.L$0 = this;
            sHSettingMainVm$changeExerciseTimeGoal$1.I$0 = i;
            sHSettingMainVm$changeExerciseTimeGoal$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, sHSettingMainVm$changeExerciseTimeGoal$1);
            if (objA != coroutine_suspended) {
                sHSettingMainVm = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i = sHSettingMainVm$changeExerciseTimeGoal$1.I$0;
        sHSettingMainVm = (SHSettingMainVm) sHSettingMainVm$changeExerciseTimeGoal$1.L$0;
        ResultKt.throwOnFailure(objA);
        SHSettingMainVm$changeExerciseTimeGoal$2 sHSettingMainVm$changeExerciseTimeGoal$2 = new SHSettingMainVm$changeExerciseTimeGoal$2(this, null);
        sHSettingMainVm$changeExerciseTimeGoal$1.L$0 = null;
        sHSettingMainVm$changeExerciseTimeGoal$1.I$0 = i;
        sHSettingMainVm$changeExerciseTimeGoal$1.label = 2;
        Object objB0 = sHSettingMainVm.B0((Integer) objA, sHSettingMainVm$changeExerciseTimeGoal$2, sHSettingMainVm$changeExerciseTimeGoal$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L0(int i, @NotNull Continuation<? super Boolean> continuation) {
        SHSettingMainVm$changeSportCastQueryMode$1 sHSettingMainVm$changeSportCastQueryMode$1;
        SHSettingMainVm sHSettingMainVm;
        if (continuation instanceof SHSettingMainVm$changeSportCastQueryMode$1) {
            sHSettingMainVm$changeSportCastQueryMode$1 = (SHSettingMainVm$changeSportCastQueryMode$1) continuation;
            int i2 = sHSettingMainVm$changeSportCastQueryMode$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sHSettingMainVm$changeSportCastQueryMode$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sHSettingMainVm$changeSportCastQueryMode$1 = new SHSettingMainVm$changeSportCastQueryMode$1(this, continuation);
            }
        }
        Object objA = sHSettingMainVm$changeSportCastQueryMode$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sHSettingMainVm$changeSportCastQueryMode$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (R0()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.SPORT_CAST_QUERY_MODE, i);
            sHSettingMainVm$changeSportCastQueryMode$1.L$0 = this;
            sHSettingMainVm$changeSportCastQueryMode$1.I$0 = i;
            sHSettingMainVm$changeSportCastQueryMode$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, sHSettingMainVm$changeSportCastQueryMode$1);
            if (objA != coroutine_suspended) {
                sHSettingMainVm = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i = sHSettingMainVm$changeSportCastQueryMode$1.I$0;
        sHSettingMainVm = (SHSettingMainVm) sHSettingMainVm$changeSportCastQueryMode$1.L$0;
        ResultKt.throwOnFailure(objA);
        SHSettingMainVm$changeSportCastQueryMode$2 sHSettingMainVm$changeSportCastQueryMode$2 = new SHSettingMainVm$changeSportCastQueryMode$2(this, null);
        sHSettingMainVm$changeSportCastQueryMode$1.L$0 = null;
        sHSettingMainVm$changeSportCastQueryMode$1.I$0 = i;
        sHSettingMainVm$changeSportCastQueryMode$1.label = 2;
        Object objB0 = sHSettingMainVm.B0((Integer) objA, sHSettingMainVm$changeSportCastQueryMode$2, sHSettingMainVm$changeSportCastQueryMode$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M0(int i, @NotNull Continuation<? super Boolean> continuation) {
        SHSettingMainVm$changeStepGoal$1 sHSettingMainVm$changeStepGoal$1;
        SHSettingMainVm sHSettingMainVm;
        if (continuation instanceof SHSettingMainVm$changeStepGoal$1) {
            sHSettingMainVm$changeStepGoal$1 = (SHSettingMainVm$changeStepGoal$1) continuation;
            int i2 = sHSettingMainVm$changeStepGoal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sHSettingMainVm$changeStepGoal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sHSettingMainVm$changeStepGoal$1 = new SHSettingMainVm$changeStepGoal$1(this, continuation);
            }
        }
        Object objA = sHSettingMainVm$changeStepGoal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sHSettingMainVm$changeStepGoal$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (R0()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.STEP_GOAL_VALUE, i);
            sHSettingMainVm$changeStepGoal$1.L$0 = this;
            sHSettingMainVm$changeStepGoal$1.I$0 = i;
            sHSettingMainVm$changeStepGoal$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, sHSettingMainVm$changeStepGoal$1);
            if (objA != coroutine_suspended) {
                sHSettingMainVm = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i = sHSettingMainVm$changeStepGoal$1.I$0;
        sHSettingMainVm = (SHSettingMainVm) sHSettingMainVm$changeStepGoal$1.L$0;
        ResultKt.throwOnFailure(objA);
        SHSettingMainVm$changeStepGoal$2 sHSettingMainVm$changeStepGoal$2 = new SHSettingMainVm$changeStepGoal$2(this, null);
        sHSettingMainVm$changeStepGoal$1.L$0 = null;
        sHSettingMainVm$changeStepGoal$1.I$0 = i;
        sHSettingMainVm$changeStepGoal$1.label = 2;
        Object objB0 = sHSettingMainVm.B0((Integer) objA, sHSettingMainVm$changeStepGoal$2, sHSettingMainVm$changeStepGoal$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N0(@NotNull SportHealthSetting sportHealthSetting, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        SHSettingMainVm$changeSwitch$1 sHSettingMainVm$changeSwitch$1;
        SportHealthSetting sportHealthSetting2;
        SHSettingMainVm sHSettingMainVm;
        boolean z2;
        SportHealthSetting sportHealthSetting3;
        boolean zBooleanValue;
        if (continuation instanceof SHSettingMainVm$changeSwitch$1) {
            sHSettingMainVm$changeSwitch$1 = (SHSettingMainVm$changeSwitch$1) continuation;
            int i = sHSettingMainVm$changeSwitch$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sHSettingMainVm$changeSwitch$1.label = i - Integer.MIN_VALUE;
            } else {
                sHSettingMainVm$changeSwitch$1 = new SHSettingMainVm$changeSwitch$1(this, continuation);
            }
        }
        Object objA = sHSettingMainVm$changeSwitch$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sHSettingMainVm$changeSwitch$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            MutableLiveData<Integer> mutableLiveDataR = p0().r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, bbo.h(z))));
            sHSettingMainVm$changeSwitch$1.L$0 = sportHealthSetting;
            sHSettingMainVm$changeSwitch$1.L$1 = this;
            sHSettingMainVm$changeSwitch$1.Z$0 = z;
            sHSettingMainVm$changeSwitch$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, sHSettingMainVm$changeSwitch$1);
            if (objA != coroutine_suspended) {
                sportHealthSetting2 = sportHealthSetting;
                sHSettingMainVm = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = sHSettingMainVm$changeSwitch$1.Z$0;
            sportHealthSetting3 = (SportHealthSetting) sHSettingMainVm$changeSwitch$1.L$0;
            ResultKt.throwOnFailure(objA);
            zBooleanValue = ((Boolean) objA).booleanValue();
            if (zBooleanValue && sportHealthSetting3 == SportHealthSetting.SPORTS_VOICE_BROADCAST_ENABLE) {
                SHSettingViewModel sHSettingViewModelP0 = p0();
                SportHealthSetting sportHealthSetting4 = SportHealthSetting.DOUBLE_CLICK_SCREEN_VOICE_BROADCAST_ENABLE;
                sHSettingViewModelP0.r(sportHealthSetting4, MapsKt.mapOf(TuplesKt.to(sportHealthSetting4, bbo.h(z2))));
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        z = sHSettingMainVm$changeSwitch$1.Z$0;
        sHSettingMainVm = (SHSettingMainVm) sHSettingMainVm$changeSwitch$1.L$1;
        sportHealthSetting2 = (SportHealthSetting) sHSettingMainVm$changeSwitch$1.L$0;
        ResultKt.throwOnFailure(objA);
        SHSettingMainVm$changeSwitch$result$1 sHSettingMainVm$changeSwitch$result$1 = new SHSettingMainVm$changeSwitch$result$1(this, null);
        sHSettingMainVm$changeSwitch$1.L$0 = sportHealthSetting2;
        sHSettingMainVm$changeSwitch$1.L$1 = null;
        sHSettingMainVm$changeSwitch$1.Z$0 = z;
        sHSettingMainVm$changeSwitch$1.label = 2;
        objA = sHSettingMainVm.B0((Integer) objA, sHSettingMainVm$changeSwitch$result$1, sHSettingMainVm$changeSwitch$1);
        if (objA != coroutine_suspended) {
            z2 = z;
            sportHealthSetting3 = sportHealthSetting2;
            zBooleanValue = ((Boolean) objA).booleanValue();
            if (zBooleanValue) {
                SHSettingViewModel sHSettingViewModelP02 = p0();
                SportHealthSetting sportHealthSetting42 = SportHealthSetting.DOUBLE_CLICK_SCREEN_VOICE_BROADCAST_ENABLE;
                sHSettingViewModelP02.r(sportHealthSetting42, MapsKt.mapOf(TuplesKt.to(sportHealthSetting42, bbo.h(z2))));
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        return coroutine_suspended;
    }

    public final boolean O0() {
        return ((Boolean) this.onlyStepAndCalorie.getValue()).booleanValue();
    }

    public final int P0() {
        return ((Number) this.pageType.getValue()).intValue();
    }

    public final SHSettingHomeData Q0() {
        return new SHSettingHomeData(p0().v());
    }

    public final void U0(@NotNull Context requireContext, int mode) {
        Intrinsics.checkNotNullParameter(requireContext, "requireContext");
        Intent intent = new Intent("com.heytap.health.action.sport_fluid_cloud_changed");
        intent.putExtra("mode", mode);
        intent.setPackage(requireContext.getPackageName());
        requireContext.sendBroadcast(intent);
    }

    public final void V0(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) AFibSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void W0(int title, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) AutoRecognizeSportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        intent.putExtra(DBHealthReviewPlan.TITLE, title);
        activity.startActivity(intent);
    }

    public final void X0(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (((Boolean) ur5.d(n0().deviceMac).a(SHSettingMainVm$toBloodOxygenMonitorActivity$1.INSTANCE)).booleanValue()) {
            Intent intent = new Intent(activity, (Class<?>) Spo2SettingActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("setting_device_params", n0());
            intent.putExtra("sleep_setting_bundle_key", bundle);
            intent.putExtra("setting_device_params", n0());
            intent.putExtra("settingsDeviceMac", n0().deviceMac);
            activity.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(activity, (Class<?>) SleepSpo2IntervalMonitorSettingActivity.class);
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("setting_device_params", n0());
        intent2.putExtra("sleep_setting_bundle_key", bundle2);
        intent2.putExtra("setting_device_params", n0());
        intent2.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent2);
    }

    public final void Y0(@NotNull Activity activity, @NotNull String dataFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        int iC = f46.a(getCom.heytap.accessory.pair.seeker.IDeviceEvent.FLAG_MAC java.lang.String()).C(true);
        if (iC != -1) {
            xt7.l(iC);
        } else {
            dh4.a(activity, dataFrom, n0().deviceMac, n0().deviceModel);
        }
    }

    public final void a1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) DailyActivityNotificationSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void b1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) FallDownSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void c1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) HeartRateSettingActivity2.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void d1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) PhysicalMentalHealthGoalSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void e1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        fw0 autoMeasureHeartRate = p0().v().getAutoMeasureHeartRate();
        if (!autoMeasureHeartRate.getAutoMeasureHeartRateEnable() || autoMeasureHeartRate.getHeartRateInterval() == 2) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) QuietHeartRateSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void f1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) SedentarySettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void g1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) SleepAndRemindSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void h1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) SleepBreathingRateActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void i1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) SleepRapidEyeMonitorSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void j1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) SnoringRiskAssessmentActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void k1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) Spo2DailyMonitorSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    public final void l1(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (p0().v().getSportsHeartRate().getHighHeartRateValue() == 0) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) SportHeartRateSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("setting_device_params", n0());
        intent.putExtra("sleep_setting_bundle_key", bundle);
        intent.putExtra("setting_device_params", n0());
        intent.putExtra("settingsDeviceMac", n0().deviceMac);
        activity.startActivity(intent);
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return P0() == 0 && !O0();
    }

    public final void m1() {
        u1.c().a("/settings/me/UnitsActivity").navigation();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel, com.heytap.sporthealth.blib.basic.BasicStateViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        p0().G();
        super.onCleared();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return O0() ? SetsKt.linkedSetOf(SportHealthSetting.STEP_GOAL_VALUE, SportHealthSetting.CALORIE_GOAL_VALUE, SportHealthSetting.EXERCISE_TIME_GOAL_VALUE, SportHealthSetting.ACTIVITY_GOAL_VALUE) : P0() == 1 ? SetsKt.linkedSetOf(SportHealthSetting.STEP_GOAL_VALUE, SportHealthSetting.CALORIE_GOAL_VALUE, SportHealthSetting.EXERCISE_TIME_GOAL_VALUE, SportHealthSetting.ACTIVITY_GOAL_VALUE, SportHealthSetting.SEDENTARY_REMIND_ENABLE, SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE, SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE, SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE, SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE) : P0() == 2 ? SetsKt.linkedSetOf(SportHealthSetting.FALL_DOWN_ENABLE) : P0() == 3 ? SetsKt.linkedSetOf(SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE, SportHealthSetting.HEART_RATE_TYPE, SportHealthSetting.QUIET_RATE_NOTIFICATION_ENABLE, SportHealthSetting.QUIET_RATE_VALUE, SportHealthSetting.QUIET_RATE_LOW_VALUE, SportHealthSetting.AFIB_ENABLE) : P0() == 4 ? SetsKt.linkedSetOf(SportHealthSetting.STRESS_AUTO_MEASURE_ENABLE, SportHealthSetting.STRESS_HIGH_NOTIFY_ENABLE, SportHealthSetting.ACHIEVEMENT_REMINDER_ENABLE, SportHealthSetting.MEDITATION_BREATH_VALUE) : P0() == 5 ? SetsKt.linkedSetOf(SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE) : P0() == 6 ? SetsKt.linkedSetOf(SportHealthSetting.MENSTRUAL_CYCLE_ENABLE) : P0() == 7 ? SetsKt.linkedSetOf(SportHealthSetting.OSA_ENABLE, SportHealthSetting.SLEEP_BREATHING_RATE_ENABLE, SportHealthSetting.OXIMETRY, SportHealthSetting.OXIMETRY_TYPE, SportHealthSetting.SLEEP_REM_ENABLE) : P0() == 8 ? SetsKt.linkedSetOf(SportHealthSetting.AUTO_PAUSE_SPORT_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE, SportHealthSetting.CONTINUE_SPORT_REMINDER_ENABLE, SportHealthSetting.END_SPORT_REMINDER_ENABLE, SportHealthSetting.SPORTS_VOICE_BROADCAST_ENABLE, SportHealthSetting.DOUBLE_CLICK_SCREEN_VOICE_BROADCAST_ENABLE, SportHealthSetting.BUTTON_TO_PAUSE_OR_RESUME_ENABLE, SportHealthSetting.HIGH_RATE_NOTIFICATION_ENABLE, SportHealthSetting.HIGH_RATE_VALUE, SportHealthSetting.METRIC_IMPERIAL_UNIT_VALUE, SportHealthSetting.SPORT_CAST_QUERY_MODE) : new LinkedHashSet();
    }
}
