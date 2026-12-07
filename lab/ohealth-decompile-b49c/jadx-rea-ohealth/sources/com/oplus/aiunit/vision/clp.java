package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class clp {
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        u1.c().a("/watch_face/v1/main/edit/WatchFaceEditWatchPanelActivity").navigation();
        dialogInterface.dismiss();
    }

    public static boolean c(String str) {
        u51 u51VarG = onp.l().g();
        List<BaseWatchFaceBean> listI = onp.l().i();
        if (u51VarG != null && listI != null) {
            Iterator<BaseWatchFaceBean> it = listI.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getWfUnique(), str)) {
                    return true;
                }
            }
            ConfigHolder configHolderE = u51VarG.e();
            if (configHolderE.getMaxCount() > listI.size()) {
                return true;
            }
        }
        return false;
    }

    public static void d(Context context) {
        new COUIAlertDialogBuilder(context).setTitle(context.getResources().getString(com.heytap.health.watch.watchface.R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), context.getString(com.heytap.health.watch.watchface.R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(onp.l().g().e().getMaxCount()))).setPositiveButton(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_remove_form_my), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.alp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                clp.a(dialogInterface, i);
            }
        }).setNegativeButton(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.blp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }
}
