package com.heytap.health.settings.me.setting;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.view.CustomFullPageStatement;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hv9;
import com.oplus.aiunit.vision.lye;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.panel.R$style;

@Route(path = "/settings/PrivacyDataSettingActivity")
/* loaded from: classes11.dex */
public class PrivacyDataSettingActivity extends BaseActivity implements hv9 {
    public static final String n = "PrivacyDataSettingActivity";
    public COUISwitch i;
    public View j;
    public lye k;
    public AlertDialog l;
    public View.OnClickListener m = new a();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!PrivacyDataSettingActivity.this.i.isChecked()) {
                f2b.o(PrivacyDataSettingActivity.n, "change switch from open to close");
                PrivacyDataSettingActivity.this.Ka();
                return;
            }
            f2b.o(PrivacyDataSettingActivity.n, "change switch from close to open");
            if (PrivacyDataSettingActivity.this.Ba()) {
                PrivacyDataSettingActivity.this.La();
            } else {
                PrivacyDataSettingActivity.this.k.o0(true);
            }
        }
    }

    public class b implements CustomFullPageStatement.d {
        public final /* synthetic */ COUIBottomSheetDialog a;

        public b(COUIBottomSheetDialog cOUIBottomSheetDialog) {
            this.a = cOUIBottomSheetDialog;
        }

        @Override // com.heytap.health.settings.me.view.CustomFullPageStatement.d
        public void a() {
            PrivacyDataSettingActivity.this.i.setChecked(false);
            this.a.dismiss();
        }

        @Override // com.heytap.health.settings.me.view.CustomFullPageStatement.d
        public void b() {
            hnh.m("privacy_sync_data_state").D("privacy_data_sync_opened", false);
            PrivacyDataSettingActivity.this.k.o0(true);
            this.a.dismiss();
        }

        @Override // com.heytap.health.settings.me.view.CustomFullPageStatement.d
        public void c() {
            PrivacyDataSettingActivity.this.i.setChecked(false);
            this.a.dismiss();
        }
    }

    public class c extends ClickableSpan {
        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            String strC = oi.b.c();
            f2b.c(PrivacyDataSettingActivity.n, "CollectPersonalInfoSpan click " + strC);
            u1.c().a("/settings/NetWorkOfficeWebViewActivity").withString("website", strC).withString(DBHealthReviewPlan.TITLE, PrivacyDataSettingActivity.this.getString(R$string.settings_health_cloud_sync)).navigation();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#007AFF"));
            textPaint.setUnderlineText(false);
        }

        public c() {
        }
    }

    private void Da() {
        this.i.setOnClickListener(this.m);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eye
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ea(view);
            }
        });
    }

    private void initView() {
        this.i = (COUISwitch) findViewById(R$id.settings_privacy_data_switch);
        this.j = findViewById(R$id.tv_privacy_data_clear_cloud_data);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_health_cloud_sync);
        initToolbar(this.mToolbar, true);
        lye lyeVar = new lye(this, this);
        this.k = lyeVar;
        lyeVar.start();
        Ca();
    }

    public void Aa(boolean z) {
        this.i.setChecked(z);
    }

    public final boolean Ba() {
        return hnh.m("privacy_sync_data_state").h("privacy_data_sync_opened", true);
    }

    public final void Ca() {
        String string = getString(com.heytap.health.base.R$string.lib_base_cloud_sense_collect1);
        String str = String.format(getString(R$string.settings_health_cloud_sync_tip_v1), string);
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(string);
        f2b.c(n, "innerPosition = " + iIndexOf + ",mCollect.length() = " + string.length());
        spannableString.setSpan(new c(), iIndexOf, string.length() + iIndexOf, 33);
        TextView textView = (TextView) findViewById(R$id.settings_privacy_data_sync_tip);
        textView.setText(spannableString);
        textView.setClickable(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final /* synthetic */ void Ea(View view) {
        f2b.o(n, "clear cloud data");
        Ja();
    }

    public final /* synthetic */ void Fa(DialogInterface dialogInterface, int i) {
        f2b.o(n, "close data sync and clear cloud data");
        this.k.O();
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void Ga(DialogInterface dialogInterface, int i) {
        f2b.o(n, "close data sync switch, switch state is : false");
        this.k.o0(false);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void Ha(DialogInterface dialogInterface, int i) {
        Aa(true);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ boolean Ia(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        f2b.c(n, "setOnKeyListener keyCode = " + i + ",KeyEvent = " + keyEvent.toString());
        Aa(true);
        dialogInterface.dismiss();
        return true;
    }

    public void Ja() {
        TextView textView = new TextView(this.mContext);
        textView.setText(R$string.settings_clear_cloud_personal_data_tip_i);
        textView.setTextSize(12.0f);
        int iA = oth.a(this.mContext, 25.0f);
        textView.setPadding(iA, iA, iA, 0);
        AlertDialog alertDialog = this.l;
        if (alertDialog == null || !alertDialog.isShowing()) {
            AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).f0(80).setView(textView).setNeutralButton(this.mContext.getResources().getString(R$string.settings_clear_and_close), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.iye
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.i.Fa(dialogInterface, i);
                }
            }).setNegativeButton(R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.jye
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).create();
            this.l = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(false);
            this.l.show();
        }
    }

    public final void Ka() {
        TextView textView = new TextView(this.mContext);
        textView.setText(R$string.settings_personal_data_sync_tip);
        textView.setTextSize(12.0f);
        int iA = oth.a(this.mContext, 25.0f);
        textView.setPadding(iA, iA, iA, 0);
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).f0(80).setView(textView).setNeutralButton(this.mContext.getResources().getString(R$string.settings_close), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fye
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ga(dialogInterface, i);
            }
        }).setNegativeButton(R$string.settings_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gye
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ha(dialogInterface, i);
            }
        }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.hye
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.i.Ia(dialogInterface, i, keyEvent);
            }
        }).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public final void La() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
        CustomFullPageStatement customFullPageStatement = new CustomFullPageStatement(this);
        customFullPageStatement.setTitleText(getString(R$string.settings_sync_cloud_switch_title));
        customFullPageStatement.setButtonText(getString(R$string.settings_agree_turn_on));
        customFullPageStatement.setExitButtonVisibility(8);
        customFullPageStatement.setExitButton2Text(getString(R$string.settings_disagree));
        customFullPageStatement.setAppStatementTextColor(getColor(R$color.lib_base_black_55alpha));
        int i = R$attr.couiColorPrimary;
        customFullPageStatement.setExitTextColor(zb2.a(this, i));
        customFullPageStatement.setExitText2Color(zb2.a(this, i));
        String string = getString(com.heytap.health.base.R$string.lib_base_cloud_sense_collect1);
        String str = String.format(getString(R$string.settings_sync_cloud_switch_tip), string);
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(string);
        spannableString.setSpan(new c(), iIndexOf, string.length() + iIndexOf, 33);
        customFullPageStatement.getAppStatementView().setText(spannableString);
        customFullPageStatement.getAppStatementView().setClickable(true);
        customFullPageStatement.getAppStatementView().setMovementMethod(LinkMovementMethod.getInstance());
        customFullPageStatement.setButtonListener(new b(cOUIBottomSheetDialog));
        cOUIBottomSheetDialog.setCancelable(false);
        cOUIBottomSheetDialog.setCanceledOnTouchOutside(false);
        cOUIBottomSheetDialog.getBehavior().setDraggable(false);
        cOUIBottomSheetDialog.setContentView(customFullPageStatement);
        cOUIBottomSheetDialog.getDragableLinearLayout().getDragView().setVisibility(4);
        cOUIBottomSheetDialog.show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.hv9
    public void n8(boolean z) {
        this.i.setChecked(z);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_privacy_data);
        changeStatusBarStyle(this, getColor(com.heytap.health.settings.R$color.settings_page_bg_F3F4F6));
        initView();
        Da();
    }
}
