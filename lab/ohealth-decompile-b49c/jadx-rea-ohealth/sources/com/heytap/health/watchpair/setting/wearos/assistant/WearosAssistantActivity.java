package com.heytap.health.watchpair.setting.wearos.assistant;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.coui.appcompat.button.COUIButton;
import com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/assistant/WearosAssistantActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/assistant/WearosAssistantViewmodel;", "Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "status", "Lb", "(Lcom/google/android/libraries/wear/companion/setup/steps/assistant/GoogleAssistantSetupStep$Status;)V", "Wa", "", "C", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosAssistantActivity extends BaseWearosOobeActivity<WearosAssistantViewmodel, GoogleAssistantSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosAssistantActivity";

    @Override // androidx.lifecycle.Observer
    /* renamed from: Lb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull GoogleAssistantSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (Intrinsics.areEqual(status, GoogleAssistantSetupStep.Status.Canceled.INSTANCE)) {
            zb().O();
            return;
        }
        if (status instanceof GoogleAssistantSetupStep.Status.Failed) {
            gp4.b(this.TAG, "Fail:" + ((GoogleAssistantSetupStep.Status.Failed) status).getError().name());
            zb().O();
            return;
        }
        if (Intrinsics.areEqual(status, GoogleAssistantSetupStep.Status.InProgress.INSTANCE)) {
            return;
        }
        if (Intrinsics.areEqual(status, GoogleAssistantSetupStep.Status.NotStarted.INSTANCE)) {
            zb().M();
        } else if (Intrinsics.areEqual(status, GoogleAssistantSetupStep.Status.Success.INSTANCE)) {
            zb().Q();
        } else {
            if (!Intrinsics.areEqual(status, GoogleAssistantSetupStep.Status.UserSkipped.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            zb().O();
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
