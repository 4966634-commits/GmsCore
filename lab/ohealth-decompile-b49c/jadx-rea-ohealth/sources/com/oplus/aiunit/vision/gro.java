package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;

/* loaded from: classes8.dex */
public class gro {
    public static AlertDialog a(Context context) {
        return new COUIAlertDialogBuilder(context, com.support.dialog.R$style.COUIAlertDialog_Rotating).setTitle(com.heytap.health.band.R$string.band_network_loading).setCancelable(false).create();
    }

    public static AlertDialog b(Context context) {
        return new COUIAlertDialogBuilder(context, com.support.dialog.R$style.COUIAlertDialog_Rotating).setTitle(com.heytap.health.band.R$string.band_dialog_setting).setCancelable(true).create();
    }
}
