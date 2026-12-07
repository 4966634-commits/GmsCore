package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;

/* loaded from: classes11.dex */
public class fro {
    public static AlertDialog a(Context context) {
        return new COUIAlertDialogBuilder(context, com.support.dialog.R$style.COUIAlertDialog_Rotating).setTitle(com.heytap.health.settings.R$string.settings_moresettings_wait_setting).setCancelable(false).create();
    }
}
