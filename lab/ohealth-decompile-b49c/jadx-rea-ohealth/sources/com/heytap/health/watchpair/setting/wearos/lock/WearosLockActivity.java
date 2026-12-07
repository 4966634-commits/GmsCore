package com.heytap.health.watchpair.setting.wearos.lock;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.google.android.libraries.wear.companion.setup.LockScreenSetupStep;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.lock.WearosLockActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.mb1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0005J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0005J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/lock/WearosLockActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/lock/WearosLockViewModel;", "Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;", "<init>", "()V", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "Eb", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "Wa", "Tb", "Rb", "Sb", "status", "Qb", "(Lcom/google/android/libraries/wear/companion/setup/LockScreenSetupStep$Status;)V", "Ob", "", "C", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosLockActivity extends BaseWearosOobeActivity<WearosLockViewModel, LockScreenSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosLockActivity";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment Pb() {
        return new WearosLockUiFragment();
    }

    public static final void Ub(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void Vb(WearosLockActivity wearosLockActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        wearosLockActivity.Ka().setCurrentPageType(DevicePageType.LOADING);
        wearosLockActivity.Ka().setLoadingTips("");
        wearosLockActivity.Ob();
        wearosLockActivity.zb().T();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity
    public void Eb(@NotNull WatchView watchView) {
        Intrinsics.checkNotNullParameter(watchView, "watchView");
    }

    public final void Ob() {
        La().setVisible(false);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Qb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull LockScreenSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (status instanceof LockScreenSetupStep.Status.Failed) {
            gp4.b(this.TAG, "Failed:" + ((LockScreenSetupStep.Status.Failed) status).getError());
            Ka().setCurrentPageType(DevicePageType.NORMAL);
            return;
        }
        if (Intrinsics.areEqual(status, LockScreenSetupStep.Status.InProgress.INSTANCE) || Intrinsics.areEqual(status, LockScreenSetupStep.Status.NotStarted.INSTANCE) || Intrinsics.areEqual(status, LockScreenSetupStep.Status.Started.INSTANCE)) {
            return;
        }
        if (!Intrinsics.areEqual(status, LockScreenSetupStep.Status.Success.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        LiveData<LockScreenSetupStep.Status> liveDataA = zb().A();
        if (liveDataA != null) {
            liveDataA.removeObserver(this);
        }
        zb().N();
    }

    public final void Rb() {
        gp4.d(this.TAG, "selectPattern");
        Ob();
        Ka().setCurrentPageType(DevicePageType.LOADING);
        Ka().setLoadingTips(getString(R$string.oobe_wearos_lock_pattern_loading));
        zb().P();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.a9p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearosLockActivity.Pb();
            }
        }, "wearos_lock_content");
    }

    public final void Sb() {
        gp4.d(this.TAG, "selectPin");
        Ob();
        Ka().setCurrentPageType(DevicePageType.LOADING);
        Ka().setLoadingTips(getString(R$string.oobe_wearos_lock_pin_loading));
        zb().R();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        Na().setText(getString(R$string.oobe_wearos_lock_title));
    }

    public final void Tb() {
        gp4.d(this.TAG, "skip");
        new COUIAlertDialogBuilder(this).setTitle(getString(R$string.oobe_lock_skip_tips)).setPositiveButton(com.heytap.health.base.R$string.lib_base_setting, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.b9p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WearosLockActivity.Ub(dialogInterface, i);
            }
        }).setNegativeButton(com.heytap.health.base.R$string.lib_base_not_yet, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.c9p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WearosLockActivity.Vb(this.i, dialogInterface, i);
            }
        }).setCancelable(false).show();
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
}
