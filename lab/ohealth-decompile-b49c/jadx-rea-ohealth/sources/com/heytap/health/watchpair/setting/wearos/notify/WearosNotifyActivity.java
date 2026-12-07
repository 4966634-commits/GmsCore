package com.heytap.health.watchpair.setting.wearos.notify;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.notify.WearosNotifyActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.mb1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0005J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/notify/WearosNotifyActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/notify/WearosNotifyViewModel;", "Lcom/google/android/libraries/wear/companion/setup/NotificationAccessSetupStep$Status;", "<init>", "()V", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "Eb", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "Wa", "Qb", "Rb", "status", "Pb", "(Lcom/google/android/libraries/wear/companion/setup/NotificationAccessSetupStep$Status;)V", "", "C", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosNotifyActivity extends BaseWearosOobeActivity<WearosNotifyViewModel, NotificationAccessSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosNotifyActivity";

    public static final Fragment Nb() {
        return new WearosNotifyUiFragment();
    }

    public static final void Ob(WearosNotifyActivity wearosNotifyActivity) {
        NotificationListenerUtil.INSTANCE.t(wearosNotifyActivity);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity
    public void Eb(@NotNull WatchView watchView) {
        Intrinsics.checkNotNullParameter(watchView, "watchView");
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Pb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull NotificationAccessSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (status instanceof NotificationAccessSetupStep.Status.Failed) {
            gp4.b(this.TAG, "Failed:" + ((NotificationAccessSetupStep.Status.Failed) status).getError());
            zb().Q();
            return;
        }
        if (Intrinsics.areEqual(status, NotificationAccessSetupStep.Status.InProgress.INSTANCE) || Intrinsics.areEqual(status, NotificationAccessSetupStep.Status.NotStarted.INSTANCE)) {
            return;
        }
        if (!Intrinsics.areEqual(status, NotificationAccessSetupStep.Status.Success.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        LiveData<NotificationAccessSetupStep.Status> liveDataA = zb().A();
        if (liveDataA != null) {
            liveDataA.removeObserver(this);
        }
        zb().M();
    }

    public final void Qb() {
        gp4.d(this.TAG, "onFirstButtonClick");
        zb().O();
    }

    public final void Rb() {
        gp4.d(this.TAG, "skip");
        zb().Q();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.s9p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WearosNotifyActivity.Nb();
            }
        }, "wearos_notify_content");
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        Integer[] numArrR5 = gjd.c(this.l).r5(true);
        TextView textViewNa = Na();
        Integer num = numArrR5[0];
        Intrinsics.checkNotNull(num);
        textViewNa.setText(num.intValue());
        Na().post(new Runnable() { // from class: com.oplus.aiunit.vision.t9p
            @Override // java.lang.Runnable
            public final void run() {
                WearosNotifyActivity.Ob(this.i);
            }
        });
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
