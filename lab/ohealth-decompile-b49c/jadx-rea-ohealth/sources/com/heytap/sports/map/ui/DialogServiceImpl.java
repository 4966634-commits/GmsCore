package com.heytap.sports.map.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.sport.IDialogService;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.map.ui.DialogServiceImpl;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;

@Route(path = "/sports/IDialogService")
/* loaded from: classes7.dex */
public class DialogServiceImpl implements IDialogService {
    public static /* synthetic */ void R(DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface, int i) {
        onClickListener.onClick(dialogInterface, i);
        iin.e(jf8.a().getString(R$string.home_dialog_continue_to_exercise_save_fail));
    }

    @Override // com.heytap.health.sport.IDialogService
    public boolean L3() {
        return EvaluateHelper.a.d();
    }

    @Override // com.heytap.health.sport.IDialogService
    public void g1(Context context, String str) {
        EvaluateHelper.a.i(context, str);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.sport.IDialogService
    public AlertDialog m2(int i, Activity activity, final DialogInterface.OnClickListener onClickListener) {
        View viewInflate = View.inflate(activity, R$layout.sports_dialog_too_short_textview, null);
        ((TextView) viewInflate.findViewById(R$id.abnormal_exit_tv)).setText(i == 1 ? fwk.L() ? R$string.sports_dialog_less_than_200_walk_british : R$string.sports_dialog_less_than_200_walk : fwk.L() ? R$string.sports_dialog_less_than_200_british : R$string.sports_dialog_less_than_200);
        return new COUIAlertDialogBuilder(activity).setTitle("").setCancelable(false).setView(viewInflate).setNegativeButton(R$string.sports_dialog_finish, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.c96
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                DialogServiceImpl.R(onClickListener, dialogInterface, i2);
            }
        }).setPositiveButton(R$string.sports_dialog_keep_moving, onClickListener).create();
    }
}
