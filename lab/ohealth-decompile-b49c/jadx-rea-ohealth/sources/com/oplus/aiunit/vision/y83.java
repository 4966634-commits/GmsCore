package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.doctor.ConnectDoctorActivity;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class y83 {
    public AlertDialog e;
    public Context g;
    public Runnable h;
    public String f = "ClickRecord";
    public String a = null;
    public boolean b = false;
    public int c = 0;
    public long d = 0;

    public y83(final Context context, final Runnable runnable) {
        this.h = runnable;
        this.g = context;
        this.e = new HealthAlertDialogBuilder(context).setTitle(com.heytap.health.device_settings.impl.R$string.device_settings_dialog_doctor_connect_fail_title).setMessage(com.heytap.health.device_settings.impl.R$string.device_settings_dialog_doctor_connect_fail_desc).setNegativeButton(com.heytap.health.device_settings.impl.R$string.device_settings_dialog_doctor_go, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.r83
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                y83.d(context, dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_try_again, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.s83
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                y83.e(runnable, dialogInterface, i);
            }
        }).create();
    }

    public static /* synthetic */ Boolean a(uv5 uv5Var) {
        UserDeviceInfo deviceInfo = uv5Var.getDeviceInfo();
        return deviceInfo == null ? Boolean.FALSE : Boolean.valueOf(deviceInfo.isConnectedByWearos());
    }

    public static /* synthetic */ void d(Context context, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        context.startActivity(new Intent(context, (Class<?>) ConnectDoctorActivity.class));
    }

    public static /* synthetic */ void e(Runnable runnable, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (runnable != null) {
            runnable.run();
        }
    }

    public void f(String str, int i) {
        AlertDialog alertDialog;
        AlertDialog alertDialog2;
        if (UserDeviceInfo.isConnected(i)) {
            gp4.a(this.f, "deviceStateChange: connected");
            this.c = 0;
            this.b = false;
            return;
        }
        if (!UserDeviceInfo.isDisconnectedByOppo(i)) {
            AlertDialog alertDialog3 = this.e;
            if (alertDialog3 == null || !alertDialog3.isShowing()) {
                return;
            }
            this.e.dismiss();
            return;
        }
        if (TextUtils.equals(this.a, str) && this.b) {
            ip4 ip4Var = lo4.managerApi;
            boolean zBooleanValue = ((Boolean) ur5.d(ip4Var.getCurrActiveMac()).a(new t83())).booleanValue();
            this.c++;
            this.b = false;
            boolean zBooleanValue2 = ((Boolean) ur5.d(ip4Var.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.u83
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y83.a((uv5) obj);
                }
            })).booleanValue();
            gp4.d(this.f, "deviceStateChange: wearosConnect=" + zBooleanValue2);
            if (System.currentTimeMillis() - this.d >= 300000) {
                if (zBooleanValue2 && zBooleanValue && (alertDialog = this.e) != null && !alertDialog.isShowing()) {
                    this.e.show();
                }
                gp4.a(this.f, "deviceStateChange: over time");
                this.c = 0;
                return;
            }
            gp4.a(this.f, "deviceStateChange: clicked=" + this.c);
            if (this.c == 3) {
                this.c = 0;
                j(str);
            } else {
                if (!zBooleanValue2 || !zBooleanValue || (alertDialog2 = this.e) == null || alertDialog2.isShowing()) {
                    return;
                }
                this.e.show();
            }
        }
    }

    public void g(String str) {
        String str2 = this.a;
        if (str2 != null && !TextUtils.equals(str2, str)) {
            gp4.a(this.f, "userClicked start record: another");
            this.d = System.currentTimeMillis();
            this.c = 0;
        } else if (this.c == 0) {
            gp4.a(this.f, "userClicked start record");
            this.d = System.currentTimeMillis();
        }
        this.b = true;
        this.a = str;
    }

    public void h() {
        i();
        this.h = null;
    }

    public void i() {
        this.h = null;
        this.a = null;
        this.b = false;
        this.c = 0;
        this.d = 0L;
        if (this.e.isShowing()) {
            this.e.dismiss();
        }
    }

    public final void j(String str) {
        gp4.a(this.f, "showResolutionDialog | " + str);
        if (this.g == null) {
            return;
        }
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac == null) {
            gp4.e(this.f, "showResolutionDialog: UserDeviceInfo is null");
            return;
        }
        if (!((Boolean) ur5.e(boundDeviceInfoByMac.getModel()).a(new v83())).booleanValue()) {
            AlertDialog alertDialogCreate = new HealthAlertDialogBuilder(this.g).setTitle(com.heytap.health.device_settings.impl.R$string.device_settings_band_dialog_reconnect_title).setMessage(com.heytap.health.device_settings.impl.R$string.device_settings_device_state_error_dialog_tip).setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.x83
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            return;
        }
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(this.g);
        healthAlertDialogBuilder.setTitle(com.heytap.health.device_settings.impl.R$string.device_settings_band_dialog_reconnect_title);
        healthAlertDialogBuilder.setMessage(com.heytap.health.device_settings.impl.R$string.device_settings_band_dialog_reconnect_msg);
        healthAlertDialogBuilder.setNegativeButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.w83
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        healthAlertDialogBuilder.create().show();
    }
}
