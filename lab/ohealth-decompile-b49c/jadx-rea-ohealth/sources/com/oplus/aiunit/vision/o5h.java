package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.international.R;

/* loaded from: classes10.dex */
public class o5h {
    public static /* synthetic */ void b(final Activity activity, DialogInterface dialogInterface, int i) {
        activity.finish();
        dialogInterface.dismiss();
        ThreadUtils.doInBackground("RootHelper", new Runnable() { // from class: com.oplus.aiunit.vision.n5h
            @Override // java.lang.Runnable
            public final void run() {
                c0f.i(activity, "RootHelper, root dialog");
            }
        }, 300L);
    }

    public static void c(final Activity activity) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
        cOUIAlertDialogBuilder.setMessage("\n" + activity.getString(R.string.lib_base_tip_root));
        cOUIAlertDialogBuilder.setNegativeButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.m5h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                o5h.b(activity, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setCancelable(false);
        cOUIAlertDialogBuilder.create().show();
    }
}
