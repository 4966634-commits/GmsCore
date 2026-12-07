package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes11.dex */
public class ko5 implements DialogInterface.OnClickListener {
    public DialogInterface.OnClickListener i;

    public class a implements ViewTreeObserver.OnWindowAttachListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowAttached() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowDetached() {
            ko5.this.i = null;
        }
    }

    private ko5(DialogInterface.OnClickListener onClickListener) {
        this.i = onClickListener;
    }

    public static ko5 c(DialogInterface.OnClickListener onClickListener) {
        return new ko5(onClickListener);
    }

    public void b(Dialog dialog) {
        dialog.getWindow().getDecorView().getViewTreeObserver().addOnWindowAttachListener(new a());
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = this.i;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }
}
