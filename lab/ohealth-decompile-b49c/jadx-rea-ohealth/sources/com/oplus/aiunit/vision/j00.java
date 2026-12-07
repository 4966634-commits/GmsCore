package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import java.util.Locale;

/* loaded from: classes2.dex */
public class j00 {
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        u1.c().a("/watch_face_oplus/main/edit/EditWatchPanelActivity").navigation();
        dialogInterface.dismiss();
    }

    public static boolean c(Context context) {
        if (context == null) {
            return false;
        }
        ConfigHolder configHolderC = rnp.j().d().c();
        if (configHolderC.checkSelectCount(configHolderC.getAlbumWfUnique())) {
            return true;
        }
        d(context);
        return false;
    }

    public static void d(Context context) {
        new AlertDialog.Builder(context).setTitle(context.getResources().getString(com.heytap.health.watch0.watchface.R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), context.getString(com.heytap.health.watch0.watchface.R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(rnp.j().d().c().getMaxCount()))).setPositiveButton(context.getString(com.heytap.health.watch0.watchface.R$string.watch_face_remove_form_my), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.h00
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                j00.a(dialogInterface, i);
            }
        }).setNegativeButton(context.getString(com.heytap.health.watch0.watchface.R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i00
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }
}
