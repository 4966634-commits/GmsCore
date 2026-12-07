package com.heytap.health.watchpair.setting.wearos.disablebattery;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.coui.appcompat.button.COUIButton;
import com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.llo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/disablebattery/WearosDisableBatteryActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/disablebattery/WearosDisableBatteryViewModel;", "Lcom/google/android/libraries/wear/companion/setup/DisableBatteryOptimizationSetupStep$Status;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "Eb", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "Wa", "Xa", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "status", "Lb", "(Lcom/google/android/libraries/wear/companion/setup/DisableBatteryOptimizationSetupStep$Status;)V", "", "C", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosDisableBatteryActivity extends BaseWearosOobeActivity<WearosDisableBatteryViewModel, DisableBatteryOptimizationSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosDisableBatteryActivity";

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity
    public void Eb(@NotNull WatchView watchView) {
        Intrinsics.checkNotNullParameter(watchView, "watchView");
        gjd.c(this.l).M3(watchView);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Lb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull DisableBatteryOptimizationSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (status instanceof DisableBatteryOptimizationSetupStep.Status.Failed) {
            gp4.b(this.TAG, "Failed:" + ((DisableBatteryOptimizationSetupStep.Status.Failed) status).getError());
            zb().Q();
            return;
        }
        if (Intrinsics.areEqual(status, DisableBatteryOptimizationSetupStep.Status.InProgress.INSTANCE) || Intrinsics.areEqual(status, DisableBatteryOptimizationSetupStep.Status.NotStarted.INSTANCE)) {
            return;
        }
        if (!Intrinsics.areEqual(status, DisableBatteryOptimizationSetupStep.Status.Success.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        LiveData<DisableBatteryOptimizationSetupStep.Status> liveDataA = zb().A();
        if (liveDataA != null) {
            liveDataA.removeObserver(this);
        }
        zb().M();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        Na().setText(getString(R$string.oobe_wearos_disable_battery_title));
        Oa().setText(getString(R$string.oobe_wearos_disable_battery_title_tip));
        COUIButton cOUIButton = this.btn;
        if (cOUIButton != null) {
            cOUIButton.setText(getString(R$string.oobe_permission_allow));
        }
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
        gp4.d(this.TAG, "requestDisableBatteryOptimization");
        zb().O();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Xa() {
        super.Xa();
        gp4.d(this.TAG, "skip");
        zb().Q();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.c(R$string.oobe_setting_next);
        return lloVarAb;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
