package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;

/* loaded from: classes7.dex */
public class zre {
    public Context a;
    public rfc b;
    public BroadcastReceiver c = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (zre.this.b.b5() && ml0.q()) {
                zre.this.d();
            }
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

    public zre(Context context, rfc rfcVar) {
        this.a = context;
        this.b = rfcVar;
    }

    public void c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        orf.a(this.a, this.c, intentFilter, 2);
    }

    public final void d() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a);
        View viewInflate = View.inflate(this.a, com.heytap.sports.R$layout.sports_abnormal_exit_dialog, null);
        ((TextView) viewInflate.findViewById(com.heytap.sports.R$id.abnormal_exit_tv)).setText(com.heytap.sports.R$string.sports_low_power_mode_in_motion_notice);
        builder.setView(viewInflate).setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new b()).create().show();
    }

    public void e() {
        this.a.unregisterReceiver(this.c);
    }
}
