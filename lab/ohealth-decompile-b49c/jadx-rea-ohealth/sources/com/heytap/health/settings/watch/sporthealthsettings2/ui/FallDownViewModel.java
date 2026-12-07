package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$string;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.qe7;
import com.oplus.aiunit.vision.w0h;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/FallDownViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/qe7;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", XmlReader.VALUE_ENABLE, "E0", "(Landroid/app/Activity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FallDownViewModel extends SHSettingBaseViewModel<qe7> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallDownViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E0(@NotNull Activity activity, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        FallDownViewModel$changeSetting$1 fallDownViewModel$changeSetting$1;
        Activity activity2;
        boolean z2;
        FallDownViewModel fallDownViewModel;
        if (continuation instanceof FallDownViewModel$changeSetting$1) {
            fallDownViewModel$changeSetting$1 = (FallDownViewModel$changeSetting$1) continuation;
            int i = fallDownViewModel$changeSetting$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fallDownViewModel$changeSetting$1.label = i - Integer.MIN_VALUE;
            } else {
                fallDownViewModel$changeSetting$1 = new FallDownViewModel$changeSetting$1(this, continuation);
            }
        }
        Object objA = fallDownViewModel$changeSetting$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fallDownViewModel$changeSetting$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (z) {
                String strJ = w0h.j(R$string.settings_tips);
                String strJ2 = w0h.j(R$string.settings_enable_fall_down_tips);
                fallDownViewModel$changeSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                fallDownViewModel$changeSetting$1.Z$0 = z;
                fallDownViewModel$changeSetting$1.label = 1;
                if (kki.o(activity, strJ, strJ2, fallDownViewModel$changeSetting$1) != coroutine_suspended) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
                return objA;
            }
            z2 = fallDownViewModel$changeSetting$1.Z$0;
            fallDownViewModel = (FallDownViewModel) fallDownViewModel$changeSetting$1.L$1;
            activity2 = (Activity) fallDownViewModel$changeSetting$1.L$0;
            ResultKt.throwOnFailure(objA);
            FallDownViewModel$changeSetting$2 fallDownViewModel$changeSetting$2 = new FallDownViewModel$changeSetting$2(this, null);
            fallDownViewModel$changeSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
            fallDownViewModel$changeSetting$1.L$1 = null;
            fallDownViewModel$changeSetting$1.Z$0 = z2;
            fallDownViewModel$changeSetting$1.label = 3;
            Object objB0 = fallDownViewModel.B0((Integer) objA, fallDownViewModel$changeSetting$2, fallDownViewModel$changeSetting$1);
            return objB0 != coroutine_suspended ? coroutine_suspended : objB0;
        }
        z = fallDownViewModel$changeSetting$1.Z$0;
        activity = (Activity) fallDownViewModel$changeSetting$1.L$0;
        ResultKt.throwOnFailure(objA);
        MutableLiveData<Integer> mutableLiveDataS = p0().s(SportHealthSetting.FALL_DOWN_ENABLE, z);
        fallDownViewModel$changeSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(activity);
        fallDownViewModel$changeSetting$1.L$1 = this;
        fallDownViewModel$changeSetting$1.Z$0 = z;
        fallDownViewModel$changeSetting$1.label = 2;
        objA = ExpandKt.a(mutableLiveDataS, fallDownViewModel$changeSetting$1);
        if (objA != coroutine_suspended) {
            activity2 = activity;
            z2 = z;
            fallDownViewModel = this;
            FallDownViewModel$changeSetting$2 fallDownViewModel$changeSetting$22 = new FallDownViewModel$changeSetting$2(this, null);
            fallDownViewModel$changeSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
            fallDownViewModel$changeSetting$1.L$1 = null;
            fallDownViewModel$changeSetting$1.Z$0 = z2;
            fallDownViewModel$changeSetting$1.label = 3;
            Object objB02 = fallDownViewModel.B0((Integer) objA, fallDownViewModel$changeSetting$22, fallDownViewModel$changeSetting$1);
            if (objB02 != coroutine_suspended) {
            }
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super qe7> continuation) {
        return p0().v().getFallDown();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.FALL_DOWN_ENABLE);
    }
}
