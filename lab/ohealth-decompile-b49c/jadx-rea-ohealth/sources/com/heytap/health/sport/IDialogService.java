package com.heytap.health.sport;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.android.arouter.facade.template.IProvider;

/* loaded from: classes11.dex */
public interface IDialogService extends IProvider {
    boolean L3();

    void g1(Context context, String str);

    AlertDialog m2(int i, Activity activity, DialogInterface.OnClickListener onClickListener);
}
