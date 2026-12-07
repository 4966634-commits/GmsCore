package com.heytap.health.sleep.snore;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.pqc;
import com.oplus.anim.EffectiveAnimationView;
import com.support.dialog.R$style;

/* loaded from: classes11.dex */
public class SnoreGuideActTwo extends BaseActivity {
    public COUIButton i;
    public COUIButton j;
    public COUIButton k;
    public p76 l;
    public AlertDialog m;

    public class a implements ViewTreeObserver.OnWindowAttachListener {
        public final /* synthetic */ EffectiveAnimationView a;

        public a(EffectiveAnimationView effectiveAnimationView) {
            this.a = effectiveAnimationView;
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowAttached() {
            this.a.u();
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowDetached() {
            this.a.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Aa(View view) {
        pqc.a().a("moduleid", 2).b();
        hnh.m("health_sleep_share_preference").D("snore_guide_status", true);
        hnh.m("health_sleep_share_preference").z("in_sleep_details_count", -1);
        finish();
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle("");
        initToolbar(this, cOUIToolbar, true);
        COUIButton cOUIButton = (COUIButton) findViewById(com.heytap.health.sleep.R$id.btn_next);
        this.i = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cnj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
        COUIButton cOUIButton2 = (COUIButton) findViewById(com.heytap.health.sleep.R$id.btn_open_switch);
        this.j = cOUIButton2;
        cOUIButton2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dnj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.i.za(view);
            }
        });
        COUIButton cOUIButton3 = (COUIButton) findViewById(com.heytap.health.sleep.R$id.guide_jump_over);
        this.k = cOUIButton3;
        cOUIButton3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.enj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Aa(view);
            }
        });
        ly8.o(new ci3() { // from class: com.oplus.aiunit.vision.fnj
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                this.a.Ba(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        Intent intent = new Intent(this, (Class<?>) SnoreGuideActThree.class);
        intent.setPackage(getPackageName());
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void za(View view) throws Resources.NotFoundException {
        wa();
        pqc.a().a("moduleid", 1).b();
    }

    public final void Ba(boolean z) {
        if (z) {
            this.i.setVisibility(0);
            this.j.setVisibility(8);
            this.k.setVisibility(8);
        } else {
            this.i.setVisibility(8);
            this.j.setVisibility(0);
            this.k.setVisibility(0);
        }
    }

    public final void Ca(String str) {
        AlertDialog alertDialog = this.m;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.m.dismiss();
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setTitle(str).setCancelable(false).create();
        this.m = alertDialogCreate;
        ed0.a(alertDialogCreate);
        View decorView = this.m.getWindow().getDecorView();
        if (decorView != null) {
            decorView.getViewTreeObserver().addOnWindowAttachListener(new a((EffectiveAnimationView) decorView.findViewById(com.support.dialog.R$id.progress)));
        }
    }

    public void Da() throws Resources.NotFoundException {
        new AlertDismissDialog.Builder(this).setTitle(getString(R$string.health_sleep_snore_guide_dialog_title)).f0(17).setMessage("").setPositiveButton(getString(com.heytap.health.health_base.R$string.health_base_got_it), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.hnj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.health_sleep_snore_guide_two);
        initView();
        this.l = new p76();
    }

    public final void va() {
        AlertDialog alertDialog = this.m;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.m.dismiss();
        this.m = null;
    }

    public final void wa() throws Resources.NotFoundException {
        if (this.l.p(DevicesAbilityEnum.SNORE) != 1) {
            Da();
        } else {
            Ca(getString(R$string.health_sleep_loading));
            ly8.f(new ci3() { // from class: com.oplus.aiunit.vision.gnj
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    this.a.ya((Integer) obj);
                }
            });
        }
    }

    public final /* synthetic */ void xa(Integer num) {
        va();
        Ba(num.intValue() == 0);
        if (num.intValue() == 0) {
            iin.d(getString(R$string.health_sleep_activated));
            return;
        }
        if (num.intValue() == -2) {
            iin.d(getString(com.heytap.health.health_base.R$string.health_base_device_toast_disconnect));
            return;
        }
        if (num.intValue() != -3) {
            iin.d(getString(com.heytap.health.base.R$string.lib_base_retry_later));
            return;
        }
        int iC = f46.a(lo4.managerApi.getCurrentConnectId()).C(true);
        if (iC == -1) {
            iC = com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later;
        }
        iin.d(getString(iC));
    }

    public final /* synthetic */ void ya(final Integer num) {
        this.j.post(new Runnable() { // from class: com.oplus.aiunit.vision.inj
            @Override // java.lang.Runnable
            public final void run() {
                this.i.xa(num);
            }
        });
    }
}
