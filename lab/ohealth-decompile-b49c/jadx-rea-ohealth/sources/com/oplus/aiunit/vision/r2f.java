package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.SportHealthApplication;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.international.BuildConfig;
import com.heytap.health.international.R;
import com.heytap.health.main.protocol.ProtocolCheckUpdateHelper;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.r2f;

/* loaded from: classes11.dex */
public final class r2f {
    public static final String e = "r2f";
    public AlertDialog a;
    public AlertDialog b;
    public Context c;
    public ev9 d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bt.j().i();
        }
    }

    public class b extends ClickableSpan {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        }

        public final /* synthetic */ void c(int i, DialogInterface dialogInterface, int i2) {
            hnh.m(LaunchConstant.OOBE_NAME).D("isHaveInternetForDialog", true);
            d(i);
        }

        public final void d(int i) {
            if (i == 2) {
                r2f.this.s();
            } else {
                b6l.b(r2f.this.c.getApplicationContext(), i);
            }
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Resources.NotFoundException {
            if (hnh.m(LaunchConstant.OOBE_NAME).h("isHaveInternetForDialog", false)) {
                d(this.a);
                return;
            }
            AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(view.getContext());
            builder.setTitle(R.string.app_network_statement);
            AlertDialog.Builder cancelable = builder.setCancelable(false);
            final int i = this.a;
            cancelable.setPositiveButton(R.string.app_allow, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.s2f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.i.c(i, dialogInterface, i2);
                }
            }).setNegativeButton(R.string.app_reject, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.t2f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    r2f.b.a(dialogInterface, i2);
                }
            });
            builder.show();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(r2f.this.c.getResources().getColor(R.color.lib_base_action_bar_color));
            textPaint.setUnderlineText(false);
        }
    }

    public r2f() {
    }

    public static /* synthetic */ void a(COUICheckBox cOUICheckBox, int i) {
        int state = cOUICheckBox.getState();
        f2b.o(e, "initCheckBox | state=" + state + " part=1 none=0 all=2");
        hnh.l().z("key_user_experience_plan", state);
        hnh.l().D("key_has_show_user_experience_plan", state == 2);
    }

    public static /* synthetic */ void b(DialogInterface dialogInterface) {
        f2b.o(e, "dialog cancel");
        bt.j().i();
    }

    public static /* synthetic */ void c(Runnable runnable, DialogInterface dialogInterface, int i) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public final ClickableSpan g(int i) {
        return new b(i);
    }

    public void h() {
        if (this.d != null) {
            this.d = null;
        }
        this.c = null;
    }

    public void i() {
        AlertDialog alertDialog = this.a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialog2 = this.b;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
    }

    public final String j(String str) throws Throwable {
        String strA = f8o.a(SportHealthApplication.b().getApplicationContext(), str);
        f2b.c(e, "getCountryByCode code=" + str + " name=" + strA);
        return strA;
    }

    public AlertDialog k() {
        return this.a;
    }

    public final String l(Context context) throws Throwable {
        String strA = nl0.a(SportHealthApplication.b().getApplicationContext());
        String strJ = j(strA);
        f2b.c(e, "getSwitchRegionTip getCurrentRegion countryCode = " + strA + " country=" + strJ);
        return context.getString(R.string.app_switch_region_i, strJ, strJ);
    }

    public final void m(View view) {
        View viewFindViewById = view.findViewById(R.id.check_box_container);
        COUICheckBox cOUICheckBox = (COUICheckBox) view.findViewById(R.id.check_box);
        cOUICheckBox.setOnStateChangeListener(new COUICheckBox.c() { // from class: com.oplus.aiunit.vision.q2f
            @Override // com.coui.appcompat.checkbox.COUICheckBox.c
            public final void a(COUICheckBox cOUICheckBox2, int i) {
                r2f.a(cOUICheckBox2, i);
            }
        });
        cOUICheckBox.setState(hnh.l().p("key_user_experience_plan", 0));
        nl0.b(jf8.a());
        viewFindViewById.setVisibility(8);
    }

    public final /* synthetic */ void n(Context context, DialogInterface dialogInterface, int i) {
        f2b.o(e, "agree statement click");
        dxg.b.a();
        hnh.m(LaunchConstant.OOBE_NAME).D(LaunchConstant.IS_HAVE_INTERNET, true);
        hnh.m(LaunchConstant.OOBE_NAME).D(LaunchConstant.IS_AGREE_PROTOCOL, true);
        zu0.g().j(context, true, true);
        hnh.m(LaunchConstant.OOBE_NAME).z(LaunchConstant.PROTOCOL_VERSION, 5);
        u1.c().a("/sports/step").navigation();
        ProtocolCheckUpdateHelper.B(System.currentTimeMillis() + "");
        Intent intent = new Intent("health.action.isAgreeProtocol");
        intent.setPackage(BuildConfig.APPLICATION_ID);
        context.sendBroadcast(intent);
        i();
        ev9 ev9Var = this.d;
        if (ev9Var != null) {
            ev9Var.x9();
        }
    }

    public final void o(View view) {
        TextView textView = (TextView) view.findViewById(R.id.statement_ua_content_tv);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        f2b.c(e, "ProtocolHelper setStatementSpannable " + this.d.B2());
        String strA = b6l.a();
        String string = v9k.a().getString(R.string.app_ua_user_statement_i);
        String string2 = v9k.a().getString(R.string.app_ua_privacy_statement_i);
        String str = String.format(strA, string, string2);
        spannableStringBuilder.append((CharSequence) str);
        ClickableSpan clickableSpanG = g(0);
        ClickableSpan clickableSpanG2 = g(1);
        int iIndexOf = str.indexOf(string);
        spannableStringBuilder.setSpan(clickableSpanG, iIndexOf, string.length() + iIndexOf, 33);
        int iIndexOf2 = str.indexOf(string2);
        spannableStringBuilder.setSpan(clickableSpanG2, iIndexOf2, string2.length() + iIndexOf2, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_check_box);
        String string3 = v9k.a().getString(R.string.app_user_experience_plan);
        String str2 = String.format(v9k.a().getString(R.string.app_join), string3);
        ClickableSpan clickableSpanG3 = g(2);
        int iIndexOf3 = str2.indexOf(string3);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) str2);
        spannableStringBuilder2.setSpan(clickableSpanG3, iIndexOf3, string3.length() + iIndexOf3, 33);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setText(spannableStringBuilder2);
    }

    public void p(Context context) {
        q(context, context.getString(R.string.app_back), new a());
    }

    public void q(final Context context, String str, final Runnable runnable) {
        if (context == null) {
            f2b.o(e, "the dialog attach mContext is destroy");
            return;
        }
        this.c = context;
        AlertDialog alertDialog = this.a;
        if (alertDialog != null && alertDialog.isShowing()) {
            f2b.o(e, "mStatementDialog is already showing");
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.app_statement_dialog, (ViewGroup) null);
        m(viewInflate);
        o(viewInflate);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context);
        cOUIAlertDialogBuilder.setTitle(R.string.app_ua_title_i).setView(viewInflate).setCancelable(false).setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.n2f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                r2f.c(runnable, dialogInterface, i);
            }
        }).setPositiveButton(R.string.app_ua_agree_btn, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.o2f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.n(context, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.p2f
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                r2f.b(dialogInterface);
            }
        });
        alertDialogCreate.show();
        this.a = alertDialogCreate;
        dxg.f("610105");
    }

    public void r(Activity activity, DialogInterface.OnClickListener onClickListener) {
        if (activity == null) {
            f2b.o(e, "showSwitchRegionDialog | the dialog attach mContext is destroy");
            return;
        }
        AlertDialog alertDialog = this.b;
        if (alertDialog != null && alertDialog.isShowing()) {
            f2b.o(e, "showSwitchRegionDialog mSwitchRegionDialog is already showing");
            return;
        }
        String strL = l(activity);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
        cOUIAlertDialogBuilder.setTitle(strL);
        cOUIAlertDialogBuilder.setCancelable(false);
        cOUIAlertDialogBuilder.setNegativeButton(R.string.app_user_set_region_dialog_pos_button_title, onClickListener);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        this.b = alertDialogCreate;
        alertDialogCreate.setCanceledOnTouchOutside(false);
        this.b.show();
    }

    public final void s() {
        u1.c().a("/app/UserExperiencePlanActivity").navigation();
    }

    public r2f(ev9 ev9Var) {
        this.d = ev9Var;
    }
}
