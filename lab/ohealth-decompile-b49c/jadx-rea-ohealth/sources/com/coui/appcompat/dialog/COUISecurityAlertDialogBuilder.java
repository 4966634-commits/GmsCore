package com.coui.appcompat.dialog;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.ub2;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$string;
import com.support.dialog.R$style;

/* loaded from: classes9.dex */
public class COUISecurityAlertDialogBuilder extends COUIAlertDialogBuilder {
    public Context Z;
    public AlertDialog a0;
    public boolean b0;
    public boolean c0;
    public String d0;
    public boolean e0;
    public int f0;
    public int g0;
    public e h0;
    public DialogInterface.OnKeyListener i0;

    public class a implements DialogInterface.OnKeyListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0 || COUISecurityAlertDialogBuilder.this.a0 == null || !COUISecurityAlertDialogBuilder.this.a0.isShowing()) {
                return false;
            }
            COUISecurityAlertDialogBuilder.n0(COUISecurityAlertDialogBuilder.this);
            return false;
        }
    }

    public class b implements ub2.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.ub2.a
        public void a() {
            if (COUISecurityAlertDialogBuilder.this.h0 != null) {
                COUISecurityAlertDialogBuilder.this.h0.a();
            }
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;

        public c(int i, int i2) {
            this.i = i;
            this.j = i2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!(view instanceof TextView)) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            int offsetForPosition = ((TextView) view).getOffsetForPosition(motionEvent.getX(), motionEvent.getY());
            int i = this.i;
            boolean z = offsetForPosition <= i || offsetForPosition >= i + this.j;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    view.setPressed(false);
                    view.postInvalidateDelayed(70L);
                }
            } else {
                if (z) {
                    return true;
                }
                view.setPressed(true);
                view.invalidate();
            }
            return false;
        }
    }

    public class d implements COUICheckBox.c {
        public d() {
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox cOUICheckBox, int i) {
            COUISecurityAlertDialogBuilder.this.c0 = i == 2;
            COUISecurityAlertDialogBuilder.n0(COUISecurityAlertDialogBuilder.this);
        }
    }

    public interface e {
        void a();
    }

    public interface f {
    }

    public COUISecurityAlertDialogBuilder(@NonNull Context context) {
        super(context, R$style.COUIAlertDialog_Security_Bottom);
        this.b0 = true;
        this.i0 = new a();
        this.Z = context;
        s0();
    }

    public static /* synthetic */ f n0(COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder) {
        cOUISecurityAlertDialogBuilder.getClass();
        return null;
    }

    public COUISecurityAlertDialogBuilder A0(e eVar) {
        this.h0 = eVar;
        return this;
    }

    public COUISecurityAlertDialogBuilder B0(boolean z) {
        this.e0 = z;
        return this;
    }

    public COUISecurityAlertDialogBuilder C0(int i, int i2) {
        if (i <= 0) {
            this.f0 = -1;
        } else {
            String string = this.Z.getString(i);
            if (TextUtils.isEmpty(string) || !(string.contains("%1$s") || string.contains("%s"))) {
                this.f0 = -1;
            } else {
                this.f0 = i;
            }
        }
        this.g0 = i2;
        return this;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public AlertDialog create() {
        super.setOnKeyListener(this.i0);
        AlertDialog alertDialogCreate = super.create();
        this.a0 = alertDialogCreate;
        return alertDialogCreate;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder
    public void k0() throws Resources.NotFoundException {
        super.k0();
        w0();
    }

    public final SpannableStringBuilder q0(String str, int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ub2 ub2Var = new ub2(this.Z);
        ub2Var.b(new b());
        spannableStringBuilder.setSpan(ub2Var, i, i2 + i, 33);
        return spannableStringBuilder;
    }

    public final View.OnTouchListener r0(int i, int i2) {
        return new c(i, i2);
    }

    public final void s0() {
        this.d0 = this.Z.getString(R$string.coui_security_alertdialog_checkbox_msg);
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog show() {
        this.a0 = super.show();
        w0();
        return this.a0;
    }

    public final void t0() {
        AlertDialog alertDialog = this.a0;
        if (alertDialog == null) {
            return;
        }
        View viewFindViewById = alertDialog.findViewById(R$id.coui_security_alert_dialog_checkbox);
        if (viewFindViewById instanceof COUICheckBox) {
            if (!this.b0) {
                viewFindViewById.setVisibility(8);
                return;
            }
            viewFindViewById.setVisibility(0);
            COUICheckBox cOUICheckBox = (COUICheckBox) viewFindViewById;
            cOUICheckBox.setChecked(this.c0);
            cOUICheckBox.setText(this.d0);
            cOUICheckBox.setTextSize(0, ua2.g(this.Z.getResources().getDimensionPixelSize(R$dimen.coui_security_alert_dialog_checkbox_text_size), this.Z.getResources().getConfiguration().fontScale, 5));
            cOUICheckBox.setOnStateChangeListener(new d());
        }
    }

    public final void u0() {
        AlertDialog alertDialog = this.a0;
        if (alertDialog == null) {
            return;
        }
        View viewFindViewById = alertDialog.findViewById(R.id.message);
        if (viewFindViewById instanceof TextView) {
            ((TextView) viewFindViewById).setTextSize(0, (int) ua2.g(this.Z.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_message_text_size), this.Z.getResources().getConfiguration().fontScale, 5));
        }
    }

    public final void v0() {
        TextView textView;
        AlertDialog alertDialog = this.a0;
        if (alertDialog == null || (textView = (TextView) alertDialog.findViewById(R$id.coui_security_alertdialog_statement)) == null) {
            return;
        }
        if (!this.e0) {
            textView.setVisibility(8);
            return;
        }
        int i = this.g0;
        String string = i <= 0 ? this.Z.getString(R$string.coui_security_alertdailog_privacy) : this.Z.getString(i);
        int i2 = this.f0;
        String string2 = i2 <= 0 ? this.Z.getString(R$string.coui_security_alertdailog_statement, string) : this.Z.getString(i2, string);
        int iIndexOf = string2.indexOf(string);
        int length = string.length();
        textView.setVisibility(0);
        textView.setHighlightColor(0);
        textView.setText(q0(string2, iIndexOf, length));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setOnTouchListener(r0(iIndexOf, length));
    }

    public final void w0() {
        u0();
        v0();
        t0();
    }

    public COUISecurityAlertDialogBuilder x0(boolean z) {
        this.c0 = z;
        return this;
    }

    public COUISecurityAlertDialogBuilder y0(boolean z) {
        this.b0 = z;
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public COUISecurityAlertDialogBuilder setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.i0 = onKeyListener;
        super.setOnKeyListener(onKeyListener);
        return this;
    }
}
