package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$string;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.HeartRateDetect;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.w0h;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\tJ(\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/HeartRateSettingViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/j59;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I0", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "", "type", "Landroid/app/Activity;", "activity", "G0", "(ZILandroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", XmlReader.VALUE_ENABLE, "J0", "(ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K0", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class HeartRateSettingViewModel extends SHSettingBaseViewModel<HeartRateDetect> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateSettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G0(boolean z, int i, @NotNull Activity activity, @NotNull Continuation<? super Boolean> continuation) {
        HeartRateSettingViewModel$autoDetectSwitch$1 heartRateSettingViewModel$autoDetectSwitch$1;
        Activity activity2;
        int i2;
        Object obj;
        Activity activity3;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        if (continuation instanceof HeartRateSettingViewModel$autoDetectSwitch$1) {
            heartRateSettingViewModel$autoDetectSwitch$1 = (HeartRateSettingViewModel$autoDetectSwitch$1) continuation;
            int i3 = heartRateSettingViewModel$autoDetectSwitch$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                heartRateSettingViewModel$autoDetectSwitch$1.label = i3 - Integer.MIN_VALUE;
            } else {
                heartRateSettingViewModel$autoDetectSwitch$1 = new HeartRateSettingViewModel$autoDetectSwitch$1(this, continuation);
            }
        }
        HeartRateSettingViewModel$autoDetectSwitch$1 heartRateSettingViewModel$autoDetectSwitch$12 = heartRateSettingViewModel$autoDetectSwitch$1;
        Object objX = heartRateSettingViewModel$autoDetectSwitch$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = heartRateSettingViewModel$autoDetectSwitch$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objX);
            if (!z) {
                int i5 = R$string.settings_watch_auto_measure_heart_rate;
                String strJ = w0h.j(R$string.settings_dialog_disable_auto_measure_heart_rate);
                int i6 = com.heytap.health.base.R$string.lib_base_not_yet;
                int i7 = R$string.settings_dialog_close_ensure;
                heartRateSettingViewModel$autoDetectSwitch$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                heartRateSettingViewModel$autoDetectSwitch$12.Z$0 = z;
                heartRateSettingViewModel$autoDetectSwitch$12.I$0 = i;
                heartRateSettingViewModel$autoDetectSwitch$12.label = 4;
                objX = kki.x(activity, i5, strJ, i6, i7, heartRateSettingViewModel$autoDetectSwitch$12);
                if (objX != coroutine_suspended) {
                    activity2 = activity;
                    zBooleanValue2 = ((Boolean) objX).booleanValue();
                    if (zBooleanValue2) {
                    }
                    return Boxing.boxBoolean(false);
                }
            } else if (h0().w3()) {
                i2 = h0().n() ? R$string.settings_auto_measure_heart_rate_high_power_desc_with_days : R$string.settings_auto_measure_heart_rate_high_power_desc;
                int i8 = R$string.settings_auto_measure_heart_rate_high_power_title;
                String strJ2 = w0h.j(i2);
                int i9 = R$string.settings_cancel;
                int i10 = R$string.band_setting_spo2_dialog_sure;
                heartRateSettingViewModel$autoDetectSwitch$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                heartRateSettingViewModel$autoDetectSwitch$12.Z$0 = z;
                heartRateSettingViewModel$autoDetectSwitch$12.I$0 = i;
                heartRateSettingViewModel$autoDetectSwitch$12.I$1 = i2;
                heartRateSettingViewModel$autoDetectSwitch$12.label = 1;
                Object objX2 = kki.x(activity, i8, strJ2, i9, i10, heartRateSettingViewModel$autoDetectSwitch$12);
                if (objX2 != coroutine_suspended) {
                    obj = objX2;
                    activity3 = activity;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    if (zBooleanValue) {
                    }
                    return Boxing.boxBoolean(false);
                }
            } else {
                heartRateSettingViewModel$autoDetectSwitch$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                heartRateSettingViewModel$autoDetectSwitch$12.Z$0 = z;
                heartRateSettingViewModel$autoDetectSwitch$12.I$0 = i;
                heartRateSettingViewModel$autoDetectSwitch$12.label = 3;
                Object objJ0 = J0(z, i, heartRateSettingViewModel$autoDetectSwitch$12);
                if (objJ0 != coroutine_suspended) {
                    return objJ0;
                }
            }
        }
        if (i4 == 1) {
            int i11 = heartRateSettingViewModel$autoDetectSwitch$12.I$1;
            i = heartRateSettingViewModel$autoDetectSwitch$12.I$0;
            boolean z2 = heartRateSettingViewModel$autoDetectSwitch$12.Z$0;
            Activity activity4 = (Activity) heartRateSettingViewModel$autoDetectSwitch$12.L$0;
            ResultKt.throwOnFailure(objX);
            i2 = i11;
            z = z2;
            activity3 = activity4;
            obj = objX;
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                heartRateSettingViewModel$autoDetectSwitch$12.L$0 = SpillingKt.nullOutSpilledVariable(activity3);
                heartRateSettingViewModel$autoDetectSwitch$12.Z$0 = z;
                heartRateSettingViewModel$autoDetectSwitch$12.I$0 = i;
                heartRateSettingViewModel$autoDetectSwitch$12.I$1 = i2;
                heartRateSettingViewModel$autoDetectSwitch$12.Z$1 = zBooleanValue;
                heartRateSettingViewModel$autoDetectSwitch$12.label = 2;
                Object objJ02 = J0(z, i, heartRateSettingViewModel$autoDetectSwitch$12);
                if (objJ02 != coroutine_suspended) {
                    return objJ02;
                }
            }
            return Boxing.boxBoolean(false);
        }
        if (i4 != 2 && i4 != 3) {
            if (i4 == 4) {
                i = heartRateSettingViewModel$autoDetectSwitch$12.I$0;
                z = heartRateSettingViewModel$autoDetectSwitch$12.Z$0;
                activity2 = (Activity) heartRateSettingViewModel$autoDetectSwitch$12.L$0;
                ResultKt.throwOnFailure(objX);
                zBooleanValue2 = ((Boolean) objX).booleanValue();
                if (zBooleanValue2) {
                    heartRateSettingViewModel$autoDetectSwitch$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
                    heartRateSettingViewModel$autoDetectSwitch$12.Z$0 = z;
                    heartRateSettingViewModel$autoDetectSwitch$12.I$0 = i;
                    heartRateSettingViewModel$autoDetectSwitch$12.Z$1 = zBooleanValue2;
                    heartRateSettingViewModel$autoDetectSwitch$12.label = 5;
                    Object objJ03 = J0(z, i, heartRateSettingViewModel$autoDetectSwitch$12);
                    return objJ03 == coroutine_suspended ? coroutine_suspended : objJ03;
                }
                return Boxing.boxBoolean(false);
            }
            if (i4 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        ResultKt.throwOnFailure(objX);
        return objX;
    }

    @Nullable
    public final Object H0(int i, @NotNull Continuation<? super Boolean> continuation) {
        return K0(true, i, continuation);
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super HeartRateDetect> continuation) {
        return new HeartRateDetect(p0().v().getAutoMeasureHeartRate(), h0().q0());
    }

    public final boolean I0() {
        return h0().V4();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J0(boolean z, int i, Continuation<? super Boolean> continuation) {
        HeartRateSettingViewModel$switchHeartRateDetect$1 heartRateSettingViewModel$switchHeartRateDetect$1;
        Map<SportHealthSetting, String> mapMutableMapOf;
        if (continuation instanceof HeartRateSettingViewModel$switchHeartRateDetect$1) {
            heartRateSettingViewModel$switchHeartRateDetect$1 = (HeartRateSettingViewModel$switchHeartRateDetect$1) continuation;
            int i2 = heartRateSettingViewModel$switchHeartRateDetect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                heartRateSettingViewModel$switchHeartRateDetect$1.label = i2 - Integer.MIN_VALUE;
            } else {
                heartRateSettingViewModel$switchHeartRateDetect$1 = new HeartRateSettingViewModel$switchHeartRateDetect$1(this, continuation);
            }
        }
        Object objA = heartRateSettingViewModel$switchHeartRateDetect$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = heartRateSettingViewModel$switchHeartRateDetect$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            SportHealthSetting sportHealthSetting = SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE;
            mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(sportHealthSetting, bbo.h(z)), TuplesKt.to(SportHealthSetting.HEART_RATE_TYPE, bbo.s(i)));
            MutableLiveData<Integer> mutableLiveDataR = p0().r(sportHealthSetting, mapMutableMapOf);
            heartRateSettingViewModel$switchHeartRateDetect$1.L$0 = SpillingKt.nullOutSpilledVariable(mapMutableMapOf);
            heartRateSettingViewModel$switchHeartRateDetect$1.Z$0 = z;
            heartRateSettingViewModel$switchHeartRateDetect$1.I$0 = i;
            heartRateSettingViewModel$switchHeartRateDetect$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, heartRateSettingViewModel$switchHeartRateDetect$1);
            if (objA != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i = heartRateSettingViewModel$switchHeartRateDetect$1.I$0;
        z = heartRateSettingViewModel$switchHeartRateDetect$1.Z$0;
        mapMutableMapOf = (Map) heartRateSettingViewModel$switchHeartRateDetect$1.L$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        heartRateSettingViewModel$switchHeartRateDetect$1.L$0 = SpillingKt.nullOutSpilledVariable(mapMutableMapOf);
        heartRateSettingViewModel$switchHeartRateDetect$1.L$1 = SpillingKt.nullOutSpilledVariable(num);
        heartRateSettingViewModel$switchHeartRateDetect$1.Z$0 = z;
        heartRateSettingViewModel$switchHeartRateDetect$1.I$0 = i;
        heartRateSettingViewModel$switchHeartRateDetect$1.label = 2;
        Object objA0 = A0(num, heartRateSettingViewModel$switchHeartRateDetect$1);
        return objA0 == coroutine_suspended ? coroutine_suspended : objA0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K0(boolean z, int i, Continuation<? super Boolean> continuation) {
        HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1 heartRateSettingViewModel$switchHeartRateDetectWithDialog$1;
        if (continuation instanceof HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1) {
            heartRateSettingViewModel$switchHeartRateDetectWithDialog$1 = (HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1) continuation;
            int i2 = heartRateSettingViewModel$switchHeartRateDetectWithDialog$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                heartRateSettingViewModel$switchHeartRateDetectWithDialog$1.label = i2 - Integer.MIN_VALUE;
            } else {
                heartRateSettingViewModel$switchHeartRateDetectWithDialog$1 = new HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1(this, continuation);
            }
        }
        HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1 heartRateSettingViewModel$switchHeartRateDetectWithDialog$12 = heartRateSettingViewModel$switchHeartRateDetectWithDialog$1;
        Object objC = heartRateSettingViewModel$switchHeartRateDetectWithDialog$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = heartRateSettingViewModel$switchHeartRateDetectWithDialog$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2 heartRateSettingViewModel$switchHeartRateDetectWithDialog$2 = new HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2(this, z, i, null);
            heartRateSettingViewModel$switchHeartRateDetectWithDialog$12.Z$0 = z;
            heartRateSettingViewModel$switchHeartRateDetectWithDialog$12.I$0 = i;
            heartRateSettingViewModel$switchHeartRateDetectWithDialog$12.label = 1;
            objC = BasicStateViewModel.C(this, null, heartRateSettingViewModel$switchHeartRateDetectWithDialog$2, heartRateSettingViewModel$switchHeartRateDetectWithDialog$12, 1, null);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Boolean bool = (Boolean) objC;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.AUTO_MEASURE_HEART_RATE_ENABLE, SportHealthSetting.HEART_RATE_TYPE);
    }
}
