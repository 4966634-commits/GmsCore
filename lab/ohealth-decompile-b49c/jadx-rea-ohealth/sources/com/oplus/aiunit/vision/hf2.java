package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.anim.EffectiveAnimationView;

/* loaded from: classes9.dex */
public class hf2 {
    public COUIAlertDialogBuilder a;
    public AlertDialog b;
    public Context c;
    public EffectiveAnimationView d;
    public TextView e;
    public String i;
    public String j;
    public DialogInterface.OnClickListener k;
    public String l;
    public DialogInterface.OnShowListener n;
    public DialogInterface.OnDismissListener o;
    public int q;
    public int f = -1;
    public int g = -1;
    public String h = null;
    public int m = 0;
    public boolean p = false;

    public class a implements DialogInterface.OnShowListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            hf2.this.d.setRepeatCount(hf2.this.f);
            hf2.this.d.u();
            if (hf2.this.n != null) {
                hf2.this.n.onShow(dialogInterface);
            }
        }
    }

    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            hf2.this.d.t();
            if (hf2.this.o != null) {
                hf2.this.o.onDismiss(dialogInterface);
            }
        }
    }

    public hf2(Context context, String str) {
        this.c = context;
        this.i = str;
        this.q = context.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_spinner_loading_height);
    }

    public final void e(AlertDialog alertDialog) {
        View decorView = alertDialog.getWindow().getDecorView();
        this.d = (EffectiveAnimationView) decorView.findViewById(com.support.dialog.R$id.progress);
        TextView textView = (TextView) decorView.findViewById(com.support.dialog.R$id.progress_tips);
        this.e = textView;
        String str = this.i;
        if (str != null) {
            textView.setText(str);
            ua2.c(this.e, 4);
        }
        EffectiveAnimationView effectiveAnimationView = this.d;
        if (effectiveAnimationView != null) {
            int i = this.g;
            if (i != -1 && this.h != null) {
                throw new IllegalArgumentException("mRawResource and mFileName cannot be used at the same time. Please use only one at once.");
            }
            if (i != -1) {
                effectiveAnimationView.setAnimation(i);
                if (g()) {
                    return;
                }
                h(this.d);
                return;
            }
            String str2 = this.h;
            if (str2 != null) {
                effectiveAnimationView.setAnimation(str2);
                if (g()) {
                    return;
                }
                h(this.d);
            }
        }
    }

    public AlertDialog f() {
        if (this.a == null) {
            if (this.m == 0) {
                if (this.j == null) {
                    this.m = com.support.dialog.R$style.COUIAlertDialog_Rotating;
                } else {
                    this.m = com.support.dialog.R$style.COUIAlertDialog_Rotating_Cancelable;
                }
            }
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.c, this.m);
            this.a = cOUIAlertDialogBuilder;
            String str = this.j;
            if (str != null) {
                cOUIAlertDialogBuilder.setNegativeButton(str, this.k);
            }
            String str2 = this.l;
            if (str2 != null) {
                this.a.setTitle(str2);
            }
            this.a.H(this.p);
            AlertDialog alertDialogCreate = this.a.create();
            this.b = alertDialogCreate;
            alertDialogCreate.setOnShowListener(new a());
            this.b.setOnDismissListener(new b());
        }
        return this.b;
    }

    public final boolean g() {
        return this.j != null;
    }

    public hf2 h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = this.q;
        layoutParams.width = i;
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
        return this;
    }

    public AlertDialog i() {
        AlertDialog alertDialogF = f();
        alertDialogF.show();
        this.a.k0();
        e(alertDialogF);
        return alertDialogF;
    }
}
