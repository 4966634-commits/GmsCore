package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.permission.b;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.yx1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;

@SuppressLint({"MissingPermission"})
/* loaded from: classes10.dex */
public class kx1 {
    public AppCompatActivity a;
    public final com.heytap.health.base.permission.b b;
    public b c;
    public boolean d = true;
    public boolean e;
    public String[] f;
    public String g;

    public class a implements yx1.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yx1.a
        public void a() {
            kx1.this.j();
        }

        @Override // com.oplus.aiunit.vision.yx1.a
        public void onSuccess() {
            kx1.this.l();
        }
    }

    public interface b {
        void a();

        void b();
    }

    public kx1(AppCompatActivity appCompatActivity, String[] strArr, boolean z) {
        this.a = appCompatActivity;
        this.b = new com.heytap.health.base.permission.b(appCompatActivity.getSupportFragmentManager());
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        if (Build.VERSION.SDK_INT >= 31) {
            i(arrayList, "android.permission.BLUETOOTH_CONNECT");
            i(arrayList, "android.permission.BLUETOOTH_SCAN");
        } else if (fy1.a() && z && !arrayList.contains("android.permission.ACCESS_FINE_LOCATION")) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        f2b.c("BluetoothAuthorizationTool", Arrays.toString(strArr2));
        this.f = strArr2;
    }

    public static kx1 n(AppCompatActivity appCompatActivity) {
        return p(appCompatActivity, new String[0], false);
    }

    public static kx1 o(AppCompatActivity appCompatActivity, boolean z) {
        return p(appCompatActivity, new String[0], z);
    }

    public static kx1 p(AppCompatActivity appCompatActivity, String[] strArr, boolean z) {
        return new vw1(appCompatActivity, strArr, z);
    }

    public void A(b bVar) {
        this.c = bVar;
    }

    public void B(boolean z) {
        this.e = z;
    }

    public void C(String str) {
        this.g = str;
    }

    public final void D(final Runnable runnable) {
        new COUIAlertDialogBuilder(this.a).setTitle(com.heytap.health.devicemanager.api.R$string.lib_core_bpg_error_connect_failed).setMessage(this.a.getString(com.heytap.health.devicemanager.api.R$string.devicemanager_oaf_switch_tip)).setCancelable(false).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.hx1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.r(dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_notify_go_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ix1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.t(runnable, dialogInterface, i);
            }
        }).show();
    }

    public void E(final Context context, final Runnable runnable) {
        new AlertDialog.Builder(context).setTitle(com.heytap.health.base.R$string.oobe_location_service_title).setMessage(com.heytap.health.base.R$string.oobe_location_service_message).setCancelable(false).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ex1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.u(dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_notify_go_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fx1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.w(runnable, context, dialogInterface, i);
            }
        }).show();
    }

    public void F() {
        G(8);
    }

    public void G(int i) {
        if (this instanceof vw1) {
            ((vw1) this).H(i);
        }
    }

    public final void i(List<String> list, String str) {
        if (list.contains(str)) {
            return;
        }
        list.add(str);
    }

    public void j() {
        b bVar = this.c;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void k() {
        z();
        b bVar = this.c;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void l() {
        if (!this.e || f0b.a(this.a)) {
            m();
        } else {
            E(this.a, new Runnable() { // from class: com.oplus.aiunit.vision.bx1
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.m();
                }
            });
        }
    }

    public void m() {
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isOafEnabled() ? TextUtils.isEmpty(this.g) ? ((Boolean) ur5.b(ip4Var.h()).a(new t83())).booleanValue() : ((Boolean) ur5.e(this.g).a(new Function1() { // from class: com.oplus.aiunit.vision.cx1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).J8());
            }
        })).booleanValue() : false) {
            D(new Runnable() { // from class: com.oplus.aiunit.vision.dx1
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.k();
                }
            });
        } else {
            k();
        }
    }

    public final /* synthetic */ void q(z2h z2hVar) {
        boolean zBooleanValue;
        try {
            zBooleanValue = ((Boolean) z2hVar.c()).booleanValue();
        } catch (Exception e) {
            gp4.b("BluetoothAuthorizationTool", "asyncCheckBtEnableState error:" + e.getMessage());
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            l();
        } else {
            yx1.a.r(this.a, new a());
        }
    }

    public final /* synthetic */ void r(DialogInterface dialogInterface, int i) {
        z();
        dialogInterface.dismiss();
        j();
    }

    public final /* synthetic */ void s(DialogInterface dialogInterface, Runnable runnable, int i, int i2, Intent intent) {
        if (lo4.managerApi.isOafEnabled()) {
            dialogInterface.dismiss();
            runnable.run();
        } else {
            z();
            dialogInterface.dismiss();
            j();
        }
    }

    public final /* synthetic */ void t(final Runnable runnable, final DialogInterface dialogInterface, int i) {
        Intent intent = new Intent();
        intent.setAction("wireless.settings.WIRELESS_SETTINGS");
        intent.setPackage("com.oplus.wirelesssettings");
        intent.putExtra(":settings:fragment_args_key", "INNER_DISCOVER_SWITCH");
        this.b.d(intent, 100, new b.InterfaceC0321b() { // from class: com.oplus.aiunit.vision.jx1
            @Override // com.heytap.health.base.permission.b.InterfaceC0321b
            public final void d(int i2, int i3, Intent intent2) {
                this.a.s(dialogInterface, runnable, i2, i3, intent2);
            }
        });
    }

    public final /* synthetic */ void u(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        j();
    }

    public final /* synthetic */ void v(DialogInterface dialogInterface, Runnable runnable, Context context, int i, int i2, Intent intent) {
        dialogInterface.dismiss();
        if (f0b.a(this.a)) {
            runnable.run();
        } else {
            E(context, runnable);
        }
    }

    public final /* synthetic */ void w(final Runnable runnable, final Context context, final DialogInterface dialogInterface, int i) {
        this.b.d(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 100, new b.InterfaceC0321b() { // from class: com.oplus.aiunit.vision.gx1
            @Override // com.heytap.health.base.permission.b.InterfaceC0321b
            public final void d(int i2, int i3, Intent intent) {
                this.a.v(dialogInterface, runnable, context, i2, i3, intent);
            }
        });
    }

    public void x() {
        if (this.d) {
            yx1.a.i().l().observeForever(new Observer() { // from class: com.oplus.aiunit.vision.ax1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.q((z2h) obj);
                }
            });
        } else {
            l();
        }
    }

    public void y() {
        this.c = null;
        this.a = null;
    }

    public final void z() {
        C("");
    }
}
