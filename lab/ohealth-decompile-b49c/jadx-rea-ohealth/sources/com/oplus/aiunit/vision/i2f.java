package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.i2f;

/* loaded from: classes10.dex */
public class i2f extends qra {

    public class a extends ClickableSpan {
        public final /* synthetic */ rra a;

        public a(rra rraVar) {
            this.a = rraVar;
        }

        public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        }

        public static /* synthetic */ void b(rra rraVar, DialogInterface dialogInterface, int i) {
            hnh.m(LaunchConstant.OOBE_NAME).D("isHaveInternetForDialog", true);
            b6l.b(rraVar.e.getApplicationContext(), 1);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) throws Resources.NotFoundException {
            boolean zH = hnh.m(LaunchConstant.OOBE_NAME).h("isHaveInternetForDialog", false);
            f2b.c("LaunchActivity", "showProtocolUpdateDialog onClick haveNetworkForDialog is " + zH);
            if (zH) {
                b6l.b(this.a.e.getApplicationContext(), 1);
                return;
            }
            AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(view.getContext());
            builder.setTitle(R.string.app_network_statement);
            AlertDialog.Builder cancelable = builder.setCancelable(false);
            final rra rraVar = this.a;
            cancelable.setPositiveButton(R.string.app_allow, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.g2f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    i2f.a.b(rraVar, dialogInterface, i);
                }
            }).setNegativeButton(R.string.app_reject, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.h2f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    i2f.a.a(dialogInterface, i);
                }
            });
            builder.show();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.a.e.getResources().getColor(R.color.lib_base_action_bar_color));
            textPaint.setUnderlineText(false);
        }
    }

    public static /* synthetic */ void e(rra rraVar, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        rraVar.e.finish();
    }

    public static /* synthetic */ void f(rra rraVar, DialogInterface dialogInterface, int i) {
        rraVar.a(rraVar);
        dialogInterface.dismiss();
    }

    @Override // com.oplus.aiunit.vision.qra
    public qra b() {
        return new rrd();
    }

    @Override // com.oplus.aiunit.vision.qra
    public void c(rra rraVar) {
        f2b.o("LaunchActivity", "ProtocolAgreeHandler isProtocolAndPermissionGrant=" + rraVar.d);
        if (!rraVar.d) {
            a(rraVar);
        } else if (rraVar.g) {
            g(rraVar);
        } else {
            d(rraVar);
        }
    }

    public final void g(final rra rraVar) {
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(rraVar.e);
        builder.setTitle(rraVar.e.getString(R.string.app_user_instructions_v1));
        TextView textView = (TextView) LayoutInflater.from(rraVar.e).inflate(R.layout.app_protocol_update_dialog, (ViewGroup) null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = rraVar.e.getString(R.string.app_health_personal_policy);
        String str = String.format(rraVar.e.getString(R.string.app_user_instructions_content), string);
        spannableStringBuilder.append((CharSequence) str);
        int iIndexOf = str.indexOf(string);
        spannableStringBuilder.setSpan(new a(rraVar), iIndexOf, string.length() + iIndexOf, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
        builder.setView(textView);
        builder.setNegativeButton(rraVar.e.getString(R.string.app_back), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.e2f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                i2f.e(rraVar, dialogInterface, i);
            }
        });
        builder.setPositiveButton(rraVar.e.getString(R.string.app_ua_agree_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.f2f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                i2f.f(rraVar, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }
}
