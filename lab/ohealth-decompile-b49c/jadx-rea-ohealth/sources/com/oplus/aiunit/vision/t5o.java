package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.m2f;

/* loaded from: classes10.dex */
public class t5o {
    public static /* synthetic */ void a(Activity activity, Integer num) {
        if (num.intValue() < 1) {
            j(activity);
        }
    }

    public static /* synthetic */ Integer b(Activity activity, String str) {
        int iL = MultiProgressDataStoreRepository.INSTANCE.a(activity.getApplicationContext(), "name_agreement").l("key_agreement_version", 0);
        f2b.o("UserAgreementUpdate", "showAgreementIfNeed: agreementVersion = [" + iL + "]");
        return Integer.valueOf(iL);
    }

    public static /* synthetic */ void c(DialogInterface dialogInterface, int i) {
        f2b.o("UserAgreementUpdate", "put newPrivacyVersionCode,newUserVersionCode in sp");
        g();
    }

    public static void g() {
        f2b.o("UserAgreementUpdate", "setCurrentVersion() called");
        MultiProgressDataStoreRepository.INSTANCE.a(jf8.a(), "name_agreement").r("key_agreement_version", 1);
    }

    public static View h(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.lib_base_statement_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.statement_ua_title)).setText(R.string.app_agreement_update_title);
        i(context, (TextView) viewInflate.findViewById(R.id.statement_ua_content));
        return viewInflate;
    }

    public static void i(Context context, TextView textView) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        m2f m2fVar = new m2f(new m2f.b() { // from class: com.oplus.aiunit.vision.s5o
            @Override // com.oplus.aiunit.vision.m2f.b
            public final void a() {
                u1.c().a("/settings/AgreementActivity").navigation();
            }
        });
        String string = context.getString(R.string.app_user_agreement);
        String str = String.format(context.getString(R.string.app_agreement_update_tip), string);
        spannableStringBuilder.append((CharSequence) str);
        int iLastIndexOf = str.lastIndexOf(string);
        spannableStringBuilder.setSpan(m2fVar.b(), iLastIndexOf, string.length() + iLastIndexOf, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
    }

    public static void j(Activity activity) {
        new AlertDismissDialog.Builder(activity).setView(h(activity)).setCancelable(false).setPositiveButton(R.string.app_ua_agree, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.q5o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                t5o.c(dialogInterface, i);
            }
        }).setNegativeButton(R.string.app_tourist_protocol_not_agree_now, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.r5o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                bt.j().i();
            }
        }).create().show();
    }

    @SuppressLint({"CheckResult"})
    public static void k(final Activity activity) {
        RegionUtils.AccountRegion accountRegionB = nl0.b(activity);
        f2b.c("UserAgreementUpdate", "showAgreementIfNeed() called with: activity = [" + accountRegionB + "]");
        if (accountRegionB != RegionUtils.AccountRegion.EU) {
            return;
        }
        ocd.d0("Hello, World!").D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.n5o
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return t5o.b(activity, (String) obj);
            }
        }).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.o5o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                t5o.a(activity, (Integer) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.p5o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                Throwable th = (Throwable) obj;
                f2b.h("UserAgreementUpdate", "showAgreementIfNeed: throwable = [" + th.getMessage() + "]", th);
            }
        });
    }
}
