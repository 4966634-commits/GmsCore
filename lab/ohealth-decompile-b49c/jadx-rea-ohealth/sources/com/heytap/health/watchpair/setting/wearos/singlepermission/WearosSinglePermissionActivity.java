package com.heytap.health.watchpair.setting.wearos.singlepermission;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.libraries.wear.companion.setup.PermissionSetupStep;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.singlepermission.WearosSinglePermissionActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.mb1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0005J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/singlepermission/WearosSinglePermissionActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/singlepermission/WearosSinglePermissionViewModel;", "Lcom/google/android/libraries/wear/companion/setup/PermissionSetupStep$Status;", "<init>", "()V", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Ta", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "Eb", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "Wa", "Ob", "Pb", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "status", "Nb", "(Lcom/google/android/libraries/wear/companion/setup/PermissionSetupStep$Status;)V", "", "C", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosSinglePermissionActivity extends BaseWearosOobeActivity<WearosSinglePermissionViewModel, PermissionSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosSinglePermissionActivity";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment Mb() {
        return new WearosSinglePermissionUiFragment();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity
    public void Eb(@NotNull WatchView watchView) {
        Intrinsics.checkNotNullParameter(watchView, "watchView");
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Nb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull PermissionSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
    }

    public final void Ob() {
        zb().M();
    }

    public final void Pb() {
        gp4.d(this.TAG, "skip");
        zb().N();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.vap
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearosSinglePermissionActivity.Mb();
            }
        }, "wearos_single_perm_content");
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        OobeAbility.b bVarC = gjd.c(this.l);
        TextView textViewNa = Na();
        Integer num = bVarC.K5()[0];
        Intrinsics.checkNotNull(num);
        textViewNa.setText(num.intValue());
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        zb().K();
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        zb().K();
        zb().M();
    }
}
