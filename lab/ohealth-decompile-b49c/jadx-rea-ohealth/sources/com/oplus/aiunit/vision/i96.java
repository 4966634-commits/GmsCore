package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.oppo.lib.common.R;

/* loaded from: classes10.dex */
public class i96 {

    public class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ chd i;
        public final /* synthetic */ COUIEditText j;

        public a(chd chdVar, COUIEditText cOUIEditText) {
            this.i = chdVar;
            this.j = cOUIEditText;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            chd chdVar = this.i;
            if (chdVar != null) {
                chdVar.a(this.j.getText().toString());
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Activity i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ COUIEditText k;

        public b(Activity activity, boolean z, COUIEditText cOUIEditText) {
            this.i = activity;
            this.j = z;
            this.k = cOUIEditText;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager inputMethodManager = (InputMethodManager) this.i.getSystemService("input_method");
            if (!this.j) {
                inputMethodManager.hideSoftInputFromWindow(this.k.getWindowToken(), 0);
                return;
            }
            this.k.setFocusable(true);
            this.k.setFocusableInTouchMode(true);
            this.k.requestFocus();
            inputMethodManager.showSoftInput(this.k, 0);
        }
    }

    public static void a(COUIEditText cOUIEditText, boolean z, Activity activity) {
        cOUIEditText.postDelayed(new b(activity, z, cOUIEditText), 300L);
    }

    public static void b(Activity activity, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, chd<String> chdVar) {
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(activity).inflate(R.layout.near_edittext_layout, (ViewGroup) null);
        COUIEditText cOUIEditText = (COUIEditText) relativeLayout.findViewById(R.id.commonCOUIEditText);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
        if (!TextUtils.isEmpty(str)) {
            cOUIAlertDialogBuilder.setTitle(str);
        }
        if (!TextUtils.isEmpty(str3)) {
            cOUIAlertDialogBuilder.setNegativeButton(str3, onClickListener);
        }
        if (!TextUtils.isEmpty(str4)) {
            cOUIAlertDialogBuilder.setPositiveButton(str4, new a(chdVar, cOUIEditText));
        }
        if (cOUIEditText != null) {
            cOUIAlertDialogBuilder.setView(relativeLayout);
            cOUIEditText.setFocusable(true);
            cOUIEditText.setFocusableInTouchMode(true);
            cOUIEditText.setText(str2);
            cOUIEditText.selectAll();
            a(cOUIEditText, true, activity);
        }
        cOUIAlertDialogBuilder.show();
    }
}
