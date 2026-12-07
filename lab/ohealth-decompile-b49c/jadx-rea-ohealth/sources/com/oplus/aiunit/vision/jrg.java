package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.international.R;

/* loaded from: classes11.dex */
public class jrg {
    public static void a(Activity activity, DialogInterface.OnClickListener onClickListener) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.app_region_tip_dialog, (ViewGroup) null);
        cOUIAlertDialogBuilder.setCancelable(false);
        cOUIAlertDialogBuilder.setView(viewInflate);
        cOUIAlertDialogBuilder.setNegativeButton(R.string.lib_base_dialog_ok, onClickListener);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.show();
    }
}
