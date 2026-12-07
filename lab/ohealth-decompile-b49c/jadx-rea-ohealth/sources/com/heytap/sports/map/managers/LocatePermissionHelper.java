package com.heytap.sports.map.managers;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.Uri;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.step.StepService;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.u1;
import java.util.List;

/* loaded from: classes7.dex */
public class LocatePermissionHelper extends BroadcastReceiver implements PermissionsUtil.PermissionCallbacks {
    public static final String[] o = {"android.permission.ACCESS_FINE_LOCATION"};
    public static final String[] p = {"android.permission.ACCESS_BACKGROUND_LOCATION"};
    public AlertDialog i;
    public AlertDialog j;
    public Activity l;
    public LocationManager m;
    public boolean k = false;
    public boolean n = false;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            LocatePermissionHelper.this.d();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            LocatePermissionHelper.this.e();
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class e implements DialogInterface.OnDismissListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (LocatePermissionHelper.this.k) {
                return;
            }
            LocatePermissionHelper.this.l();
        }
    }

    public LocatePermissionHelper(Activity activity) {
        this.l = activity;
        this.m = (LocationManager) activity.getSystemService("location");
    }

    public static boolean f(Context context) {
        return PermissionsUtil.b(context, p);
    }

    public final void d() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.l.getPackageName()));
        this.l.startActivity(intent);
    }

    public final void e() {
        this.l.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    public boolean g() {
        return this.m.isProviderEnabled("gps");
    }

    public void h() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        orf.a(this.l, this, intentFilter, 2);
        this.n = true;
    }

    public void i(boolean z) {
        this.k = z;
    }

    public void j() {
        AlertDialog alertDialog = this.j;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this.l).setTitle(R$string.sports_dialog_title_enable_locate).setMessage(R$string.sports_dialog_message_need_locate).setNegativeButton(R$string.sports_not_yet, new d()).setPositiveButton(R$string.sports_go_setting, new c()).create();
            this.j = alertDialogCreate;
            alertDialogCreate.setOnDismissListener(new e());
            this.j.show();
        }
    }

    public void k() {
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this.l).setTitle(com.heytap.health.base.R$string.lib_base_location_permission_title).setMessage(((StepService) u1.c().a("/sports/step").navigation()).M(this.l)).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new b()).setPositiveButton(com.heytap.health.base.R$string.lib_base_setting, new a()).create();
        this.i = alertDialogCreate;
        alertDialogCreate.show();
    }

    public void l() {
        if (this.n) {
            this.l.unregisterReceiver(this);
            this.n = false;
        }
    }

    @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
    public void l5(int i, List<String> list) {
        k();
    }

    @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
    public void n9(int i, List<String> list) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        f2b.c("LocatePermissionHelper", "onReceive");
        boolean zIsProviderEnabled = this.m.isProviderEnabled("gps");
        boolean zIsProviderEnabled2 = this.m.isProviderEnabled("network");
        if (!zIsProviderEnabled && !zIsProviderEnabled2) {
            if (this.k) {
                j();
            }
        } else {
            f2b.c("LocatePermissionHelper", "true");
            AlertDialog alertDialog = this.j;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.j.dismiss();
        }
    }

    @Override // androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }
}
