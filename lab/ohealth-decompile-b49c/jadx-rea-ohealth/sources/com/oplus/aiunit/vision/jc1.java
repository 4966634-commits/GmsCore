package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public abstract class jc1 implements mt9, up4.a {
    public int i;
    public AlertDialog j;
    public String k;
    public AlertDialog l;

    public class a implements kp4 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            e();
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            e();
        }

        public final /* synthetic */ Unit d(z2h z2hVar) {
            jc1.this.h();
            return Unit.INSTANCE;
        }

        public void e() {
            WearOsHelper.a.s().j(new Function1() { // from class: com.oplus.aiunit.vision.ic1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.i.d((z2h) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        AlertDialog alertDialog = this.l;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.l.cancel();
    }

    public void f() {
        try {
            try {
                AlertDialog alertDialog = this.j;
                if (alertDialog != null && alertDialog.isShowing()) {
                    lo4.devicePrimary.nodeApi.e(this);
                    this.j.dismiss();
                }
            } catch (IllegalArgumentException e) {
                gp4.b("BaseOobeOperator", "dismissInitDialog IllegalArgumentException: " + e.getMessage());
            } catch (Exception e2) {
                gp4.b("BaseOobeOperator", "dismissInitDialog Exception: " + e2.getMessage());
            }
        } finally {
            this.k = "";
            this.j = null;
        }
    }

    public abstract void g(int i, BaseActivity baseActivity, String str);

    public boolean i() {
        Activity activityL = bt.j().l();
        boolean z = activityL instanceof wjd;
        boolean z2 = activityL != null && ConnectErrorActivity.class.getSimpleName().equals(activityL.getClass().getSimpleName());
        gp4.d("BaseOobeOperator", "isFilter isEnterOOBE:" + z + "  topIsConnectError:" + z2 + "  stackTopActivity:" + activityL);
        return !z || z2;
    }

    public final /* synthetic */ void j(DialogInterface dialogInterface) {
        this.j = null;
    }

    public final /* synthetic */ void k(String str, int i, BaseActivity baseActivity, DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        if (((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.gc1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).Z8());
            }
        })).booleanValue()) {
            g(i, baseActivity, str);
            return;
        }
        gp4.b("BaseOobeOperator", d7b.a(str) + " disconnect!!!");
    }

    public final /* synthetic */ void l(BaseActivity baseActivity, String str, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        o(baseActivity);
        lo4.devicePrimary.callApi.h(str, d5c.o0(), new a(), kq4.c.a, 5000L, 1);
    }

    public void m(BaseActivity baseActivity, int i, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        gp4.d("BaseOobeOperator", "showDialog dialogType:" + i);
        if (baseActivity.isFinishing()) {
            this.j = null;
            return;
        }
        if (this.i != i) {
            f();
            this.i = i;
        }
        if (this.j == null) {
            AlertDialog alertDialogCreate = new AlertDismissDialog.Builder(baseActivity).setTitle(str2).setPositiveButton(str3, onClickListener).create();
            this.j = alertDialogCreate;
            alertDialogCreate.setCancelable(false);
            this.j.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.hc1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.i.j(dialogInterface);
                }
            });
            this.j.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.j;
        if (alertDialog == null || alertDialog.isShowing()) {
            return;
        }
        lo4.devicePrimary.nodeApi.h(this);
        this.j.show();
    }

    public void n(final BaseActivity baseActivity, final int i, final String str) {
        gp4.d("BaseOobeOperator", "showInitSettingDialog()");
        int i2 = com.heytap.health.device_settings.impl.R$string.settings_dialog_pls_init_setting;
        this.k = str;
        lo4.managerApi.A(str);
        m(baseActivity, 1, str, baseActivity.getString(i2), baseActivity.getString(com.heytap.health.device_settings.impl.R$string.settings_dialog_pls_init_setting_positive), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ec1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.i.k(str, i, baseActivity, dialogInterface, i3);
            }
        });
    }

    public final void o(Context context) {
        if (this.l == null) {
            this.l = new COUIAlertDialogBuilder(context, com.support.dialog.R$style.COUIAlertDialog_Rotating).setTitle(context.getString(com.heytap.health.device_settings.impl.R$string.device_settings_dialog_reseting)).setCancelable(false).create();
        }
        ed0.a(this.l);
    }

    @Override // com.oplus.aiunit.vision.mt9
    public void onDestroy() {
        f();
        h();
        this.j = null;
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NonNull Node node) {
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NonNull Node node) {
        String nodeId = node.getNodeId();
        gp4.b("BaseOobeOperator", "onPeerDisconnected mac:" + d7b.a(nodeId) + " currShowInitMac:" + d7b.a(this.k));
        if (TextUtils.equals(this.k, nodeId)) {
            f();
        }
    }

    public void p(final BaseActivity baseActivity, final String str) {
        gp4.d("BaseOobeOperator", "showResetDialog()");
        this.k = str;
        AlertDialog alertDialog = this.l;
        if (alertDialog == null || !alertDialog.isShowing()) {
            m(baseActivity, 2, str, baseActivity.getString(com.heytap.health.device_settings.impl.R$string.device_settings_transfer_fail_dialog_title), baseActivity.getString(com.heytap.health.device_settings.impl.R$string.device_settings_transfer_faile_dialog_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fc1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.l(baseActivity, str, dialogInterface, i);
                }
            });
        } else {
            gp4.b("BaseOobeOperator", "showResetDialog(),but resetLoading");
        }
    }
}
