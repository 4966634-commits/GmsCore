package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.international.R;

/* loaded from: classes10.dex */
public class c66 {
    public static void b(Activity activity) {
        boolean zH = hnh.m("SP_NAME_ACCOUNT").h("SP_KEY_DEVICE_UPDATE", false);
        f2b.c("DeviceUpdateDialog", "showOnce showed = " + zH);
        if (zH) {
            return;
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(activity).create();
        alertDialogCreate.setTitle(R.string.app_device_update_title);
        alertDialogCreate.setMessage(activity.getString(R.string.app_dvice_update_tip) + "\n" + activity.getString(R.string.app_device_update_tip_5));
        alertDialogCreate.setButton(-1, activity.getText(R.string.lib_base_dialog_ok), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.b66
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        alertDialogCreate.show();
        hnh.m("SP_NAME_ACCOUNT").D("SP_KEY_DEVICE_UPDATE", true);
    }
}
