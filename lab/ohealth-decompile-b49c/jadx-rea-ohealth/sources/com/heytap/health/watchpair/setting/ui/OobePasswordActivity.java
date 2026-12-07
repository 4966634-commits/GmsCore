package com.heytap.health.watchpair.setting.ui;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.heytap.health.watchpair.setting.ui.OobePasswordActivity;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.xkd;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/watchpair/setting/ui/OobePasswordActivity;", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "Lcom/oplus/aiunit/vision/jp4$a;", "<init>", "()V", "", "wb", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Wa", "Ab", "xb", "onDestroy", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "back", "ub", "(Z)V", "z", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class OobePasswordActivity extends BaseOobeCompatActivity implements jp4.a {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OobePasswordActivity";

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watchpair/setting/ui/OobePasswordActivity$a", "Lcom/heytap/health/watchpair/manager/OobeHelper$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", "e", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "throwable", "g", "(Ljava/lang/Throwable;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends OobeHelper.a {
        public a() {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            gp4.b(OobePasswordActivity.this.TAG, "sendReceivedSetPasswordEnd fail " + throwable.getMessage());
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watchpair/setting/ui/OobePasswordActivity$b", "Lcom/heytap/health/watchpair/manager/OobeHelper$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", "e", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "throwable", "g", "(Ljava/lang/Throwable;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends OobeHelper.a {
        public b() {
        }

        public static final void j(OobePasswordActivity oobePasswordActivity) {
            oobePasswordActivity.ub(true);
            oobePasswordActivity.Ka().setCurrentPageType(DevicePageType.NORMAL);
            iin.e(oobePasswordActivity.getString(R$string.settings_operation_failed));
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            gp4.b(OobePasswordActivity.this.TAG, "sendStartSetPassword fail " + throwable.getMessage());
            final OobePasswordActivity oobePasswordActivity = OobePasswordActivity.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fkd
                @Override // java.lang.Runnable
                public final void run() {
                    OobePasswordActivity.b.j(oobePasswordActivity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment vb() {
        return new PasswordUiFragment();
    }

    private final void wb() {
        lo4.devicePrimary.messageApi.r(11, 28, this);
        xkd.O(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yb(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void zb(OobePasswordActivity oobePasswordActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        oobePasswordActivity.wb();
    }

    public final void Ab() {
        Ka().setCurrentPageType(DevicePageType.LOADING);
        Ka().setLoadingTips(getString(R$string.oobe_wearos_lock_pin_loading));
        ub(false);
        OobeHelper oobeHelper = OobeHelper.a;
        String mDeviceMac = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        oobeHelper.n(mDeviceMac, new b());
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.ckd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OobePasswordActivity.vb();
            }
        }, "password_content");
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) {
        Na().setText(getString(R$string.oobe_wearos_lock_title));
        lo4.devicePrimary.messageApi.e(11, 28, this);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lo4.devicePrimary.messageApi.r(11, 28, this);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        gp4.a(this.TAG, "onMessageReceived " + event);
        if (event.getServiceId() == 11 && event.getCommandId() == 28) {
            OobeHelper oobeHelper = OobeHelper.a;
            String mDeviceMac = this.k;
            Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
            oobeHelper.l(mDeviceMac, new a());
            wb();
        }
    }

    public final void ub(boolean back) {
        za(back);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(back);
        }
    }

    public final void xb() {
        new COUIAlertDialogBuilder(this).setTitle(getString(R$string.oobe_lock_skip_tips)).setPositiveButton(com.heytap.health.base.R$string.lib_base_setting, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.dkd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OobePasswordActivity.yb(dialogInterface, i);
            }
        }).setNegativeButton(com.heytap.health.base.R$string.lib_base_not_yet, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ekd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OobePasswordActivity.zb(this.i, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }
}
