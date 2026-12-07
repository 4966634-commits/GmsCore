package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class tn9 {
    public static final String c = "tn9";
    public io.reactivex.rxjava3.disposables.a a;
    public WeakReference<AlertDialog> b;

    public static class a {
        public static tn9 a = new tn9();
    }

    public static /* synthetic */ void c(Activity activity, DialogInterface dialogInterface, int i) {
        if (activity.getClass().getSimpleName().equalsIgnoreCase("LaunchActivity")) {
            bt.j().i();
        }
        dialogInterface.dismiss();
    }

    public static /* synthetic */ void e(DialogInterface dialogInterface, int i) {
        f2b.o(c, "action setting date");
        Intent intent = new Intent("android.settings.DATE_SETTINGS");
        intent.addFlags(268435456);
        v9k.a().startActivity(intent);
        dialogInterface.dismiss();
    }

    public static tn9 g() {
        return a.a;
    }

    public void f() {
        AlertDialog alertDialog;
        WeakReference<AlertDialog> weakReference = this.b;
        if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
            try {
                try {
                    alertDialog.dismiss();
                } catch (IllegalArgumentException unused) {
                    f2b.g(c, "close dialog occur illegalArgumentException");
                }
            } finally {
                this.b.clear();
                this.b = null;
            }
        }
        io.reactivex.rxjava3.disposables.a aVar = this.a;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.a.dispose();
        this.a = null;
    }

    public void h() {
        this.a = ocd.d0(1).D0(mqh.d()).h0(oc0.b()).d(new a04() { // from class: com.oplus.aiunit.vision.on9
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.i((Integer) obj);
            }
        });
    }

    public final /* synthetic */ void i(Integer num) throws Throwable {
        f2b.o(c, "show dialog");
        l();
    }

    public final /* synthetic */ void j(DialogInterface dialogInterface) {
        f2b.o(c, "dialog dismiss");
        f();
    }

    public final /* synthetic */ boolean k(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4) {
            return true;
        }
        f2b.o(c, "key code back action");
        f();
        return true;
    }

    public final void l() {
        WeakReference<AlertDialog> weakReference = this.b;
        if (weakReference != null) {
            AlertDialog alertDialog = weakReference.get();
            if (alertDialog != null && alertDialog.isShowing()) {
                f2b.o(c, "dialog is showing");
                return;
            }
            this.b.clear();
        }
        final Activity activityL = bt.j().l();
        if (activityL == null || activityL.isFinishing()) {
            f2b.o(c, "activity is finishing");
            f();
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activityL);
        cOUIAlertDialogBuilder.setTitle(com.heytap.health.base.R$string.lib_base_phone_time_error).setMessage(com.heytap.health.base.R$string.lib_base_phone_time_setting_tip).setPositiveButton(com.heytap.health.base.R$string.lib_base_setting, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.pn9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                tn9.e(dialogInterface, i);
            }
        }).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qn9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                tn9.c(activityL, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.show();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.rn9
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.i.j(dialogInterface);
            }
        });
        alertDialogCreate.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.sn9
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.i.k(dialogInterface, i, keyEvent);
            }
        });
        this.b = new WeakReference<>(alertDialogCreate);
    }

    public tn9() {
        this.a = null;
    }
}
