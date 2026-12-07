package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.international.R;

/* loaded from: classes11.dex */
public final class nrc {
    public static final String c = "nrc";
    public AlertDialog a;
    public ev9 b;

    public nrc(ev9 ev9Var) {
        this.b = ev9Var;
    }

    public void d() {
        AlertDialog alertDialog = this.a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public final /* synthetic */ void e(Context context, int i, DialogInterface dialogInterface, int i2) {
        hnh.m(LaunchConstant.OOBE_NAME).D(LaunchConstant.IS_HAVE_INTERNET, true);
        d();
        b6l.b(context, i);
    }

    public final /* synthetic */ void f(DialogInterface dialogInterface, int i) {
        h();
    }

    public final /* synthetic */ boolean g(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        String str = c;
        f2b.o(str, "key event");
        if (i != 4) {
            return true;
        }
        f2b.o(str, "key back event");
        h();
        return true;
    }

    public final void h() {
        d();
        this.b.V3();
    }

    public void i(final Context context, final int i) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.app_network_dialog, (ViewGroup) null);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context);
        cOUIAlertDialogBuilder.setView(viewInflate).setPositiveButton(R.string.app_network_agree, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.krc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.i.e(context, i, dialogInterface, i2);
            }
        }).setNegativeButton(R.string.app_network_reject, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lrc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.i.f(dialogInterface, i2);
            }
        });
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
        alertDialogCreate.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.mrc
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                return this.i.g(dialogInterface, i2, keyEvent);
            }
        });
        this.a = alertDialogCreate;
    }
}
