package com.heytap.health.watchpair.setting.wearos.tos;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.coui.appcompat.button.COUIButton;
import com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.xkd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005R\u001a\u0010\u0014\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/tos/WearosTOSActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/tos/WearosTOSViewModel;", "Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "status", "Lb", "(Lcom/google/android/libraries/wear/companion/setup/TermsOfServiceSetupStep$Status;)V", "Wa", "", "C", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosTOSActivity extends BaseWearosOobeActivity<WearosTOSViewModel, TermsOfServiceSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosTOSActivity";

    @Override // androidx.lifecycle.Observer
    /* renamed from: Lb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull TermsOfServiceSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (Intrinsics.areEqual(status, TermsOfServiceSetupStep.Status.Failed.INSTANCE)) {
            OobeHelper.a.g();
            xkd.u(this, false, false, 5000L, null, 22, null);
            return;
        }
        if (Intrinsics.areEqual(status, TermsOfServiceSetupStep.Status.Declined.INSTANCE)) {
            OobeHelper.a.g();
            xkd.u(this, false, false, 5000L, null, 22, null);
        } else if (Intrinsics.areEqual(status, TermsOfServiceSetupStep.Status.Initialized.INSTANCE)) {
            zb().N();
        } else if (status instanceof TermsOfServiceSetupStep.Status.TermsAccepted) {
            LiveData<TermsOfServiceSetupStep.Status> liveDataA = zb().A();
            if (liveDataA != null) {
                liveDataA.removeObserver(this);
            }
            zb().L();
        }
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        COUIButton cOUIButton = this.btn;
        if (cOUIButton != null) {
            cOUIButton.setVisibility(8);
        }
        Ka().setCurrentPageType(DevicePageType.LOADING);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
